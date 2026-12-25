package userstories;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import controller.LatexEditorController;
import controller.commands.CommandFactory;

class CreateCommandTest {

	private final LatexEditorController latexEditorController = LatexEditorController.getInstance();

	@Test
	void createsAnArticle() {
		assertEquals(ExpectedTemplates.ARTICLE, create("articleTemplate"));
	}

	@Test
	void createsABook() {
		assertEquals(ExpectedTemplates.BOOK, create("bookTemplate"));
	}

	@Test
	void createsALetter() {
		assertEquals(ExpectedTemplates.LETTER, create("letterTemplate"));
	}

	@Test
	void createsAReport() {
		assertEquals(ExpectedTemplates.REPORT, create("reportTemplate"));
	}

	@Test
	void createsAnEmptyDocument() {
		assertEquals("", create("emptyTemplate"));
	}

	@Test
	void editingADocumentLeavesItsTemplateAlone() {
		create("articleTemplate");
		latexEditorController.getCurrentDocument().setContents("changed");

		assertEquals(ExpectedTemplates.ARTICLE, create("articleTemplate"));
	}

	@Test
	void refusesACommandThatDoesNotExist() {
		assertThrows(IllegalArgumentException.class, () -> new CommandFactory().createCommand("print"));
	}

	private String create(String type) {
		latexEditorController.setType(type);
		latexEditorController.enact("create");
		return latexEditorController.getCurrentDocument().getContents();
	}
}
