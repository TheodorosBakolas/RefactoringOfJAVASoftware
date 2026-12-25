package userstories;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import controller.LatexEditorController;
import model.Document;

class CreateCommandTest {

	@Test
	void createsDocumentsFromTemplates() {
		LatexEditorController latexEditorController = LatexEditorController.getInstance();
		String expected, actual;
		
		latexEditorController.setType("articleTemplate");
		latexEditorController.enact("create");
		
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
		
		latexEditorController.setType("bookTemplate");
		latexEditorController.enact("create");
		
		currentDocument = latexEditorController.getCurrentDocument();
		
		expected = "\\documentclass[11pt,a4paper]{book}\n\n"+

					"\\begin{document}\n"+
					"\\title{Book: How to Structure a LaTeX Document}\n"+
					"\\author{Author1 \\and Author2 \\and ...}\n"+
					"\\date{\\today}\n\n"+

					"\\maketitle\n\n"+

					"\\frontmatter\n\n"+

					"\\chapter{Preface}\n"+
					"% ...\n\n"+

					"\\mainmatter\n"+
					"\\chapter{First chapter}\n"+
					"\\section{Section Title 1}\n"+
					"\\section{Section Title 2}\n\n"+

					"\\section{Section Title.....}\n\n"+

					"\\chapter{....}\n\n"+

					"\\chapter{Conclusion}\n\n"+

					"\\chapter*{References}\n\n\n"+


					"\\backmatter\n"+
					"\\chapter{Last note}\n\n"+

					"\\end{document}\n";
		
		actual = currentDocument.getContents();
		
		assertEquals(expected,actual);
		
		
		latexEditorController.setType("letterTemplate");
		latexEditorController.enact("create");
		
		currentDocument = latexEditorController.getCurrentDocument();
		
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
		
		
		latexEditorController.setType("reportTemplate");
		latexEditorController.enact("create");
		
		currentDocument = latexEditorController.getCurrentDocument();
		
		expected = "\\documentclass[11pt,a4paper]{report}\n\n"+

					"\\begin{document}\n"+
					"\\title{Report Template: How to Structure a LaTeX Document}\n"+
					"\\author{Author1 \\and Author2 \\and ...}\n"+
					"\\date{\\today}\n"+
					"\\maketitle\n\n"+

					"\\begin{abstract}\n"+
					"Your abstract goes here...\n"+
					"...\n"+
					"\\end{abstract}\n\n"+

					"\\chapter{Introduction}\n"+
					"\\section{Section Title 1}\n"+
					"\\section{Section Title 2}\n"+
					"\\section{Section Title.....}\n\n"+

					"\\chapter{....}\n\n"+

					"\\chapter{Conclusion}\n\n\n"+


					"\\chapter*{References}\n\n"+

					"\\end{document}\n";
		
		actual = currentDocument.getContents();
		
		assertEquals(expected,actual);
		
		
		latexEditorController.setType("emptyTemplate");
		latexEditorController.enact("create");
		
		currentDocument = latexEditorController.getCurrentDocument();
		
		expected = "";
		
		actual = currentDocument.getContents();
		
		assertEquals(expected,actual);
	}

}
