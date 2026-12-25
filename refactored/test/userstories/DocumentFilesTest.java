package userstories;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import controller.LatexEditorController;
import model.VersionsManager;

class DocumentFilesTest {

	private final LatexEditorController latexEditorController = LatexEditorController.getInstance();

	@Test
	void accentsAndGreekSurviveSavingAndLoading() {
		String text = "caf\u00e9, \u03ba\u03b1\u03bb\u03b7\u03bc\u03ad\u03c1\u03b1, 5 \u20ac\n";
		createEmptyDocument();
		latexEditorController.setText(text);
		latexEditorController.enact("edit");

		latexEditorController.setFilename("test1.tex");
		latexEditorController.enact("save");
		latexEditorController.enact("load");

		assertEquals(text, latexEditorController.getCurrentDocument().getContents());
	}

	@Test
	void aNewDocumentForgetsTheOldFileName() {
		latexEditorController.setFilename("test1.tex");

		createEmptyDocument();

		assertEquals(null, latexEditorController.getFilename());
	}

	private void createEmptyDocument() {
		VersionsManager.getInstance().disable();
		latexEditorController.setType("emptyTemplate");
		latexEditorController.enact("create");
	}
}
