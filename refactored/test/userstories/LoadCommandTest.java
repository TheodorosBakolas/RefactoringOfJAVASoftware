package userstories;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import controller.LatexEditorController;
import controller.commands.LoadCommand;

class LoadCommandTest {

	@Test
	void loadsADocument() {
		LatexEditorController latexEditorController = LatexEditorController.getInstance();
		latexEditorController.setFilename("test.tex");

		latexEditorController.enact("load");

		assertEquals(ExpectedTemplates.ARTICLE, latexEditorController.getCurrentDocument().getContents());
		assertEquals("articleTemplate", latexEditorController.getType());
	}

	@Test
	void recognizesTheTypeOfADocument() {
		LoadCommand loadCommand = new LoadCommand();

		assertEquals("articleTemplate", loadCommand.findType(ExpectedTemplates.ARTICLE));
		assertEquals("bookTemplate", loadCommand.findType(ExpectedTemplates.BOOK));
		assertEquals("letterTemplate", loadCommand.findType(ExpectedTemplates.LETTER));
		assertEquals("reportTemplate", loadCommand.findType(ExpectedTemplates.REPORT));
		assertEquals("emptyTemplate", loadCommand.findType("Some other text"));
	}
}
