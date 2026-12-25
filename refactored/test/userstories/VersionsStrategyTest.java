package userstories;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import controller.LatexEditorController;
import model.VersionsManager;
import model.strategies.StableVersionsStrategy;
import model.strategies.VolatileVersionsStrategy;

class VersionsStrategyTest {

	private final LatexEditorController latexEditorController = LatexEditorController.getInstance();
	private final VersionsManager versionsManager = VersionsManager.getInstance();

	@BeforeEach
	void startAnArticleWithVersionsInMemory() {
		versionsManager.setStrategy(new VolatileVersionsStrategy());
		latexEditorController.setStrategy("volatile");
		latexEditorController.enact("enableVersionsManagement");
		latexEditorController.setType("articleTemplate");
		latexEditorController.enact("create");
	}

	@Test
	void anEditKeepsTheTextBeforeIt() {
		edit("test");

		assertEquals(ExpectedTemplates.ARTICLE, versionsManager.getStrategy().getVersion().getContents());
		assertEquals("test", currentText());
	}

	@Test
	void rollbackBringsBackTheTextBeforeTheLastEdit() {
		edit("test");
		edit("test 2");

		latexEditorController.enact("rollbackToPreviousVersion");
		assertEquals("test", currentText());

		latexEditorController.enact("rollbackToPreviousVersion");
		assertEquals(ExpectedTemplates.ARTICLE, currentText());
	}

	@Test
	void switchingMovesTheVersionsToTheDiskAndBack() {
		edit("test");

		switchTo("stable");
		assertTrue(versionsManager.getStrategy() instanceof StableVersionsStrategy);
		edit("test 2");
		assertEquals("test\n", versionsManager.getStrategy().getVersion().getContents());

		switchTo("volatile");
		assertTrue(versionsManager.getStrategy() instanceof VolatileVersionsStrategy);
		assertEquals(2, versionsManager.getStrategy().getEntireHistory().size());

		latexEditorController.enact("rollbackToPreviousVersion");
		assertEquals("test\n", currentText());
	}

	@Test
	void editsAddNoVersionWhileVersionsAreSwitchedOff() {
		latexEditorController.enact("disableVersionsManagement");

		edit("test");

		assertEquals(0, versionsManager.getStrategy().getEntireHistory().size());
	}

	@Test
	void rollbackSaysSoWhenThereIsNoEarlierVersion() {
		String message = Screen.messageFrom(() -> latexEditorController.enact("rollbackToPreviousVersion"));

		assertEquals("No version available", message);
		assertEquals(ExpectedTemplates.ARTICLE, currentText());
	}

	@Test
	void rollbackSaysSoWhenVersionsAreSwitchedOff() {
		edit("test");
		latexEditorController.enact("disableVersionsManagement");

		String message = Screen.messageFrom(() -> latexEditorController.enact("rollbackToPreviousVersion"));

		assertEquals("Strategy is not enabled", message);
		assertEquals("test", currentText());
	}

	private void switchTo(String strategy) {
		latexEditorController.setStrategy(strategy);
		latexEditorController.enact("changeVersionsStrategy");
	}

	private void edit(String text) {
		latexEditorController.setText(text);
		latexEditorController.enact("edit");
	}

	private String currentText() {
		return latexEditorController.getCurrentDocument().getContents();
	}
}
