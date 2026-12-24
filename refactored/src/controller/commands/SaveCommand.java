package controller.commands;

import controller.LatexEditorController;
import model.Document;

public class SaveCommand implements Command {
	
	
	@Override
	public void execute() {
		LatexEditorController latexEditorController = LatexEditorController.getInstance();
		Document document = latexEditorController.getCurrentDocument();
		
		if (!latexEditorController.getIsHTML()) {
			document.save(latexEditorController.getFilename());
		}
		else {
			document.setContentsHTML(latexEditorController.getText());
			document.save(latexEditorController.getFilenameHTML());
		}
		
	}
}
