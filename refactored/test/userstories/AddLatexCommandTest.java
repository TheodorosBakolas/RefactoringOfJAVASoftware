package userstories;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import controller.LatexEditorController;
import model.VersionsManager;
import view.MainWindow;

class AddLatexCommandTest {

	private final LatexEditorController latexEditorController = LatexEditorController.getInstance();

	@BeforeEach
	void openAnEmptyDocument() {
		Screen.closeAllWindows();
		VersionsManager.getInstance().disable();
		latexEditorController.setType("emptyTemplate");
		latexEditorController.enact("create");
		new MainWindow();
	}

	@Test
	void addsAChapter() {
		assertInserted("\n\\chapter{...}\n", "Add chapter");
	}

	@Test
	void addsASection() {
		assertInserted("\n\\section{...}\n", "Add section");
	}

	@Test
	void addsASubsection() {
		assertInserted("\n\\subsection{...}\n", "Add subsection");
	}

	@Test
	void addsASubsubsection() {
		assertInserted("\n\\subsubsection{...}\n", "Add subsubsection");
	}

	@Test
	void addsANumberedList() {
		assertInserted(
			"\\begin{enumerate}\n" +
			"\\item ...\n" +
			"\\item ...\n" +
			"\\end{enumerate}\n", "Enumerate");
	}

	@Test
	void addsAListWithBullets() {
		assertInserted(
			"\\begin{itemize}\n" +
			"\\item ...\n" +
			"\\item ...\n" +
			"\\end{itemize}\n", "Itemize");
	}

	@Test
	void addsATable() {
		assertInserted(
			"\\begin{table}\n" +
			"\\caption{....}\\label{...}\n" +
			"\\begin{tabular}{|c|c|c|}\n" +
			"\\hline\n" +
			"... &...&...\\\\\n" +
			"... &...&...\\\\\n" +
			"... &...&...\\\\\n" +
			"\\hline\n" +
			"\\end{tabular}\n" +
			"\\end{table}\n", "Add table");
	}

	@Test
	void addsAFigure() {
		assertInserted(
			"\\begin{figure}\n" +
			"\\includegraphics[width=...,height=...]{...}\n" +
			"\\caption{....}\\label{...}\n" +
			"\\end{figure}\n", "Add figure");
	}

	@Test
	void insertsWhereTheCaretIs() {
		Screen.type("first line\nsecond line\n");
		Screen.editor().setCaretPosition("first line\n".length());

		Screen.click("Add section");

		assertEquals("first line\n\n\\section{...}\nsecond line\n", Screen.text());
		assertEquals("first line\n\n\\section{...}\n".length(), Screen.editor().getCaretPosition());
	}

	private void assertInserted(String expected, String menuItem) {
		Screen.click(menuItem);

		assertEquals(expected, latexEditorController.getCurrentDocument().getContents());
		assertEquals(expected, Screen.text());
	}
}
