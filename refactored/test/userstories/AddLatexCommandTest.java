package userstories;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import controller.LatexEditorController;
import model.Document;
import view.MainWindow;

class AddLatexCommandTest {

	@Test
	void insertsLatexSnippets() {
		LatexEditorController latexEditorController = LatexEditorController.getInstance();
		
		String expected, actual;
		
		latexEditorController.setType("emptyTemplate");
		latexEditorController.enact("create");
		MainWindow mainWindow = new MainWindow();
		
		latexEditorController.setLastCommandType("chapter");
		latexEditorController.enact("addLatex");
		
		Document currentDocument = latexEditorController.getCurrentDocument();
		
		expected = "\n\\chapter{...}"+"\n";
		
		actual = currentDocument.getContents();
		
		assertEquals(expected,actual);
		
		
		latexEditorController.setType("emptyTemplate");
		latexEditorController.enact("create");
		mainWindow = new MainWindow();
		
		latexEditorController.setLastCommandType("section");
		latexEditorController.enact("addLatex");
		
		currentDocument = latexEditorController.getCurrentDocument();
		
		expected = "\n\\section{...}"+"\n";
		
		actual = currentDocument.getContents();
		
		assertEquals(expected,actual);
		
		
		latexEditorController.setType("emptyTemplate");
		latexEditorController.enact("create");
		mainWindow = new MainWindow();
		
		latexEditorController.setLastCommandType("subsection");
		latexEditorController.enact("addLatex");
		
		currentDocument = latexEditorController.getCurrentDocument();
		
		expected = "\n\\subsection{...}"+"\n";
		
		actual = currentDocument.getContents();
		
		assertEquals(expected,actual);
		
		
		latexEditorController.setType("emptyTemplate");
		latexEditorController.enact("create");
		mainWindow = new MainWindow();
		
		latexEditorController.setLastCommandType("subsubsection");
		latexEditorController.enact("addLatex");
		
		currentDocument = latexEditorController.getCurrentDocument();
		
		expected = "\n\\subsubsection{...}"+"\n";
		
		actual = currentDocument.getContents();
		
		assertEquals(expected,actual);
		
		
		latexEditorController.setType("emptyTemplate");
		latexEditorController.enact("create");
		mainWindow = new MainWindow();
		
		latexEditorController.setLastCommandType("enumerate");
		latexEditorController.enact("addLatex");
		
		currentDocument = latexEditorController.getCurrentDocument();
		
		expected = "\\begin{enumerate}\n"+
				"\\item ...\n"+
				"\\item ...\n"+
				"\\end{enumerate}\n";
		
		actual = currentDocument.getContents();
		
		assertEquals(expected,actual);
		
		
		latexEditorController.setType("emptyTemplate");
		latexEditorController.enact("create");
		mainWindow = new MainWindow();
		
		latexEditorController.setLastCommandType("itemize");
		latexEditorController.enact("addLatex");
		
		currentDocument = latexEditorController.getCurrentDocument();
		
		expected = "\\begin{itemize}\n"+
				"\\item ...\n"+
				"\\item ...\n"+
				"\\end{itemize}\n";
		
		actual = currentDocument.getContents();
		
		assertEquals(expected,actual);
		
		
		
		latexEditorController.setType("emptyTemplate");
		latexEditorController.enact("create");
		mainWindow = new MainWindow();
		
		latexEditorController.setLastCommandType("table");
		latexEditorController.enact("addLatex");
		
		currentDocument = latexEditorController.getCurrentDocument();
		
		expected = "\\begin{table}\n"+
				"\\caption{....}\\label{...}\n"+
				"\\begin{tabular}{|c|c|c|}\n"+
				"\\hline\n"+
				"... &...&...\\\\\n"+
				"... &...&...\\\\\n"+
				"... &...&...\\\\\n"+
				"\\hline\n"+
				"\\end{tabular}\n"+
				"\\end{table}\n";
		
		actual = currentDocument.getContents();
		
		assertEquals(expected,actual);
		
		
		latexEditorController.setType("emptyTemplate");
		latexEditorController.enact("create");
		mainWindow = new MainWindow();
		
		latexEditorController.setLastCommandType("figure");
		latexEditorController.enact("addLatex");
		
		currentDocument = latexEditorController.getCurrentDocument();
		
		expected = "\\begin{figure}\n"+
				"\\includegraphics[width=...,height=...]{...}\n"+
				"\\caption{....}\\label{...}\n"+
				"\\end{figure}\n";
		
		actual = currentDocument.getContents();
		
		assertEquals(expected,actual);
	}

}
