package controller.commands;

import java.util.Properties;
import javax.swing.JEditorPane;
import controller.LatexEditorController;
import input.PropertiesReader;

public class AddLatexCommand implements Command  {
	
	private static String COMMAND_TEMPLATES_FILE = "commandTemplates";
	private Properties commandTemplates;
	
	public AddLatexCommand() {
		commandTemplates = new PropertiesReader().getProperties(COMMAND_TEMPLATES_FILE);
	}
	
	@Override
	public void execute() {
		LatexEditorController latexEditorController = LatexEditorController.getInstance();
		JEditorPane editorPane = latexEditorController.getJEditorPane();
		String type = latexEditorController.getLastCommandType();
		
		String contents = editorPane.getText();
		String suffix = contents.substring(editorPane.getCaretPosition());
		contents = contents.substring(0, editorPane.getCaretPosition());
			
		contents += commandTemplates.get(type) + suffix;
		
		latexEditorController.setText(contents);
		latexEditorController.enact("edit");
		editorPane.setText(contents);
	}

}
