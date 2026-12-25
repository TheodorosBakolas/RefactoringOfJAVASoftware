package userstories;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import controller.LatexEditorController;
import model.VersionsManager;
import model.strategies.VolatileVersionsStrategy;

class VersionHistoryTest {

	private final LatexEditorController latexEditorController = LatexEditorController.getInstance();

	@Test
	void diskKeepsOlderVersionsAfterARollbackAndANewEdit() {
		startEmptyDocument("stable");
		edit("one");
		edit("two");
		edit("three");
		edit("four");

		rollback();
		edit("five");

		assertEquals("three", rollback());
		assertEquals("two", rollback());
		assertEquals("one", rollback());
	}

	@Test
	void versionsSurviveSwitchingBetweenDiskAndMemory() {
		startEmptyDocument("stable");
		edit("one");
		edit("two");
		edit("three");

		switchTo("volatile");
		switchTo("stable");

		assertEquals("two", rollback());
		assertEquals("one", rollback());
	}

	@Test
	void aNewDocumentStartsWithoutVersions() {
		startEmptyDocument("volatile");
		edit("text of the first document");
		edit("more text");

		latexEditorController.enact("create");

		assertEquals(0, VersionsManager.getInstance().getStrategy().getEntireHistory().size());
	}

	@Test
	void savingWithoutChangesAddsNoVersion() {
		startEmptyDocument("volatile");
		edit("one");
		edit("two");
		edit("two");

		assertEquals("one", rollback());
	}

	private void startEmptyDocument(String strategy) {
		VersionsManager.getInstance().setStrategy(new VolatileVersionsStrategy());
		latexEditorController.setType("emptyTemplate");
		latexEditorController.enact("create");
		latexEditorController.setStrategy(strategy);
		latexEditorController.enact("enableVersionsManagement");
	}

	private void switchTo(String strategy) {
		latexEditorController.setStrategy(strategy);
		latexEditorController.enact("changeVersionsStrategy");
	}

	private void edit(String text) {
		latexEditorController.setText(text);
		latexEditorController.enact("edit");
	}

	private String rollback() {
		latexEditorController.enact("rollbackToPreviousVersion");
		return latexEditorController.getCurrentDocument().getContents().trim();
	}
}
