package userstories;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import controller.LatexEditorController;

class SaveCommandTest {

	private final LatexEditorController latexEditorController = LatexEditorController.getInstance();

	@Test
	void savesADocument() {
		create("letterTemplate");
		latexEditorController.setFilename("test1.tex");
		latexEditorController.enact("save");

		create("emptyTemplate");
		latexEditorController.setFilename("test1.tex");
		latexEditorController.enact("load");

		assertEquals(ExpectedTemplates.LETTER, latexEditorController.getCurrentDocument().getContents());
	}

	@Test
	void saysSoWhenAFileCannotBeSaved() {
		create("letterTemplate");
		latexEditorController.setFilename("no such folder/test1.tex");

		String message = Screen.messageFrom(() -> latexEditorController.enact("save"));

		assertTrue(message.startsWith("Could not save no such folder/test1.tex"));
	}

	private void create(String type) {
		latexEditorController.setType(type);
		latexEditorController.enact("create");
	}
}
