package userstories;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import controller.LatexEditorController;
import model.Document;
import model.VersionsManager;
import model.strategies.VersionsStrategy;
import model.strategies.VolatileVersionsStrategy;
import view.MainWindow;

class LoadCommandTest {

	@Test
	void loadsADocument() {
		VersionsStrategy versionsStrategy = new VolatileVersionsStrategy();
		LatexEditorController latexEditorController = LatexEditorController.getInstance();
		VersionsManager versionsManager = VersionsManager.getInstance();
		versionsManager.setStrategy(versionsStrategy);
		latexEditorController.setStrategy("volatile");
		latexEditorController.enact("enableVersionsManagement");
		
		
		String expected, actual;
		
		latexEditorController.setType("emptyTemplate");
		latexEditorController.enact("create");
		MainWindow mainWindow = new MainWindow();
		latexEditorController.setFilename("test.tex");
		latexEditorController.enact("load");
		
		Document currentDocument = latexEditorController.getCurrentDocument();
		
		expected = "\\documentclass[11pt,twocolumn,a4paper]{article}\n\n"+

					"\\begin{document}\n"+
					"\\title{Article: How to Structure a LaTeX Document}\n"+
					"\\author{Author1 \\and Author2 \\and ...}\n"+
					"\\date{\\today}\n\n"+

					"\\maketitle\n\n"+

					"\\section{Section Title 1}\n\n"+

					"\\section{Section Title 2}\n\n"+

					"\\section{Section Title.....}\n\n"+

					"\\section{Conclusion}\n\n"+

					"\\section*{References}\n\n"+

					"\\end{document}\n";
		
		actual = currentDocument.getContents();
		
		assertEquals(expected,actual);
	}

}
