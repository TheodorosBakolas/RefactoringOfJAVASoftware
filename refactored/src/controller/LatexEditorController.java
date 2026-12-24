package controller;


import java.util.HashMap;
import java.util.Properties;
import javax.swing.JEditorPane;
import controller.commands.Command;
import controller.commands.CommandFactory;
import input.PropertiesReader;
import model.Document;

public class LatexEditorController{
	
	private static LatexEditorController LATEXEDITORCONTROLLER_INSTANCE;
	private static String COMMANDS_FILE = "commands";
	private HashMap<String, Command> commands;
	private Document currentDocument;
	private String type;
	private String text;
	private String filename;
	private String strategy;
	private JEditorPane editorPane;
	private String lastCommandType;
	private String filenameHTML;
	private boolean isHTML;
	
	
	private LatexEditorController() {
		commands = new HashMap<String, Command>();
		
		CommandFactory commandFactory = new CommandFactory();		
		Properties properties = new PropertiesReader().getProperties(COMMANDS_FILE);
		properties.forEach((key, value) -> commands.put(key.toString(), commandFactory.createCommand(value.toString())));
	}
	
	
	public static LatexEditorController getInstance() {
        if (LATEXEDITORCONTROLLER_INSTANCE == null) {
            LATEXEDITORCONTROLLER_INSTANCE = new LatexEditorController();
        }
        return LATEXEDITORCONTROLLER_INSTANCE;
    }
	
	
	public void enact(String command) {
		commands.get(command).execute();
	}
	
	
	public String getStrategy() {
		return strategy;
	}
	
	
	public void setStrategy(String strategy) {
		this.strategy = strategy;
	}
	

	public String getText() {
		return text;
	}
	
	
	public void setText(String text) {
		this.text = text;
	}
	
	
	public Document getCurrentDocument() {
		return currentDocument;
	}
	
	
	public void setCurrentDocument(Document currentDocument) {
		this.currentDocument = currentDocument;
	}
	
	
	public String getType() {
		return type;
	}
	
	
	public void setType(String type) {
		this.type = type;
	}
	
	
	public String getFilename() {
		return filename;
	}
	
	
	public void setFilename(String filename) {
		this.filename = filename;
	}
	
	public String getFilenameHTML() {
		return filenameHTML;
	}
	
	
	public void setFilenameHTML(String filenameHTML) {
		this.filenameHTML = filenameHTML;
	}
	
	public JEditorPane getJEditorPane() {
		return editorPane;
	}
	
	
	public void setJEditorPane(JEditorPane editorPane) {
		this.editorPane = editorPane;
	}
	
	
	public void setLastCommandType(String lastCommandType) {
		this.lastCommandType = lastCommandType;
	}
	
	public String getLastCommandType() {
		return lastCommandType;
	}
	
	
	public boolean getIsHTML() {
		return isHTML;
	}
	
	
	public void setIsHTML(boolean isHTML) {
		this.isHTML = isHTML;
	}
	
}
