package model;

public class LatexHTMLTransfrom {
	
	private String HTMLContents = "";

	public void covertLatexToHTML() {
		HTMLContents += "<!DOCTYPE html>";
	}
	
	
	public String addDOCTYPE() {
		return "<!DOCTYPE html>\n"+HTMLContents;
	}
	
	public String addHTML() {
		return "<html>\n"+HTMLContents+"\n</html>\n";
	}
}
