package controller.commands;

import controller.LatexEditorController;
import model.Document;
import model.DocumentManager;
import model.VersionsManager;

public class CreateCommand implements Command {

	@Override
	public void execute() {
		LatexEditorController latexEditorController = LatexEditorController.getInstance();
		
		String type = latexEditorController.getType();
		Document document = new DocumentManager().createDocument(type);
		latexEditorController.setCurrentDocument(document);
		latexEditorController.setFilename(null);
		VersionsManager.getInstance().clearHistory();
	}

}
