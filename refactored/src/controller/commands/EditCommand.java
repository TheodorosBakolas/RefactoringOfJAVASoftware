package controller.commands;

import controller.LatexEditorController;
import model.Document;
import model.VersionsManager;

public class EditCommand implements Command {
	

	@Override
	public void execute() {
		VersionsManager versionsManager = VersionsManager.getInstance();
		LatexEditorController latexEditorController = LatexEditorController.getInstance();
		
		Document document = latexEditorController.getCurrentDocument();
		
		boolean isChanged = !document.getContents().equals(latexEditorController.getText());
		if(versionsManager.isEnabled() && isChanged) {
			versionsManager.putVersion(document);
			document.changeVersion();
		}
		document.setContents(latexEditorController.getText());
	}

}
