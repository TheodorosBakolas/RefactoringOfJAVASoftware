package userstories;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import controller.LatexEditorController;
import model.Document;
import model.VersionsManager;
import model.strategies.VersionsStrategy;
import model.strategies.VolatileVersionsStrategy;
import view.MainWindow;

class SaveCommandTest {

	@Test
	void savesADocument() {
		VersionsStrategy versionsStrategy = new VolatileVersionsStrategy();
		LatexEditorController latexEditorController = LatexEditorController.getInstance();
		VersionsManager versionsManager = VersionsManager.getInstance();
		versionsManager.setStrategy(versionsStrategy);
		latexEditorController.setStrategy("volatile");
		latexEditorController.enact("enableVersionsManagement");
		
		
		String expected, actual;
		
		latexEditorController.setType("letterTemplate");
		latexEditorController.enact("create");
		MainWindow mainWindow = new MainWindow();
		
		mainWindow.saveEditToMemory();
		
		String filename = "test1";
		if(filename.endsWith(".tex") == false) {
			filename = filename+".tex";
		}
		
		latexEditorController.setFilename(filename);
		latexEditorController.enact("save");
		
		latexEditorController.setType("emptyTemplate");
		latexEditorController.enact("create");
		
		latexEditorController.setFilename(filename);
		latexEditorController.enact("load");
		
		Document currentDocument = latexEditorController.getCurrentDocument();
		
		expected = "\\documentclass{letter}\n"+
				"\\usepackage{hyperref}\n"+
				"\\signature{Sender's Name}\n"+
				"\\address{Sender's address...}\n"+
				"\\begin{document}\n\n"+

				"\\begin{letter}{Destination address....}\n"+
				"\\opening{Dear Sir or Madam:}\n\n"+

				"I am writing to you .......\n\n\n"+


				"\\closing{Yours Faithfully,}\n"+

				"\\ps\n\n"+

				"P.S. text .....\n\n"+

				"\\encl{Copyright permission form}\n\n"+

				"\\end{letter}\n"+
				"\\end{document}\n";
		
		actual = currentDocument.getContents();
		
		assertEquals(expected,actual);
		
	}

}
