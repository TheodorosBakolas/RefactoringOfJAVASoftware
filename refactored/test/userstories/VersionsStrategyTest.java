package userstories;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import controller.LatexEditorController;
import model.Document;
import model.VersionsManager;
import model.strategies.VersionsStrategy;
import model.strategies.VolatileVersionsStrategy;
import view.MainWindow;

class VersionsStrategyTest {

	@Test
	void switchesStrategyAndRollsBack() {
		VersionsStrategy versionsStrategy = new VolatileVersionsStrategy();
		LatexEditorController latexEditorController = LatexEditorController.getInstance();
		VersionsManager versionsManager = VersionsManager.getInstance();
		versionsManager.setStrategy(versionsStrategy);
		latexEditorController.setStrategy("volatile");
		latexEditorController.enact("enableVersionsManagement");
		
		
		String expected, actual;
		
		latexEditorController.setType("articleTemplate");
		latexEditorController.enact("create");
		MainWindow mainWindow = new MainWindow();
		
		latexEditorController.setText(latexEditorController.getCurrentDocument().getContents());
		latexEditorController.enact("edit");
		
		latexEditorController.setText("test");
		latexEditorController.enact("edit");
		
		Document oldDocument = versionsStrategy.getVersion();
		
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
		
		actual = oldDocument.getContents();
		
		assertEquals(expected,actual);
		
		Document currentDocument = latexEditorController.getCurrentDocument();
		
		expected = "test";
		
		
		actual = currentDocument.getContents();
		
		assertEquals(expected,actual);
		
		latexEditorController.setStrategy("stable");
		
		latexEditorController.enact("changeVersionsStrategy");
		
		latexEditorController.setText("test 2");
		latexEditorController.enact("edit");
		
		versionsStrategy =  versionsManager.getStrategy();
		
		oldDocument = versionsStrategy.getVersion();
		
		expected = "test\n";
		
		actual = oldDocument.getContents();
		
		assertEquals(expected,actual);
		
		
		currentDocument = latexEditorController.getCurrentDocument();
		 
		expected = "test 2";
		 
		 
		actual = currentDocument.getContents();
		 
		assertEquals(expected,actual);
		
		latexEditorController.enact("rollbackToPreviousVersion");
		
		currentDocument = latexEditorController.getCurrentDocument();
		
		expected = "test\n";
		
		actual = currentDocument.getContents();
		
		assertEquals(expected,actual);
		
		latexEditorController.enact("disableVersionsManagement");
		
		latexEditorController.enact("rollbackToPreviousVersion");	
		 
	}

}
