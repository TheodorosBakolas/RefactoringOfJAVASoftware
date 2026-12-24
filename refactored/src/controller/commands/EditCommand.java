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
		
		if(versionsManager.isEnabled()) {
			versionsManager.putVersion(document);
			document.changeVersion();
		}
		document.setContents(latexEditorController.getText());
	}

}
