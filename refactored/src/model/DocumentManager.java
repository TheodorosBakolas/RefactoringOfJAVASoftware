package model;

import java.util.HashMap;

import input.TemplateReader;

public class DocumentManager {
	private HashMap<String, Document> templates;
	
	public DocumentManager() {
		templates = new HashMap<String, Document>();
		setTemplates();
	}
	
	
	public void setTemplates() {
		TemplateReader templateReader = new TemplateReader();
		
		templateReader.getTemplates().forEach((templateName, templateContents) -> {
			Document document = new Document();
			document.setContents(templateContents);
			templates.put(templateName, document);});
	}
	
	
	public Document createDocument(String type) {
		return templates.get(type).clone();
	}
}
