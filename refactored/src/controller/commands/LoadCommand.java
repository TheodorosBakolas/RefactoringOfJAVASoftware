package controller.commands;


import controller.LatexEditorController;
import input.ResourcesLoader;
import model.Document;
import model.VersionsManager;

public class LoadCommand implements Command {
	
	@Override
	public void execute() {
		LatexEditorController latexEditorController = LatexEditorController.getInstance();
		ResourcesLoader resourcesLoader = ResourcesLoader.getInstance();
		Document document = new Document();
		
		String fileContents = resourcesLoader.getFileInString(latexEditorController.getFilename());

		
		document.setContents(fileContents);
		latexEditorController.setCurrentDocument(document);
		latexEditorController.setType(findType(fileContents.trim()));
		VersionsManager.getInstance().clearHistory();
	}

	public String findType(String fileContents) {
		
		if(fileContents.startsWith("\\documentclass[11pt,twocolumn,a4paper]{article}")) {
			return "articleTemplate";
		}
		
		if(fileContents.startsWith("\\documentclass[11pt,a4paper]{book}")) {
			return "bookTemplate";
		}
		
		if(fileContents.startsWith("\\documentclass[11pt,a4paper]{report}")) {
			return "reportTemplate";
		}
		
		if(fileContents.startsWith("\\documentclass{letter}")) {
			return "letterTemplate";
		}
		
		return "emptyTemplate";
	}
}
