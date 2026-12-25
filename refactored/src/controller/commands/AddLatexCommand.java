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
		
		// The text can use \r\n, but the caret counts every line break as one character.
		String contents = editorPane.getText().replace("\r\n", "\n");
		String snippet = commandTemplates.getProperty(type);
		int caret = editorPane.getCaretPosition();
			
		contents = contents.substring(0, caret) + snippet + contents.substring(caret);
		
		latexEditorController.setText(contents);
		latexEditorController.enact("edit");
		editorPane.setText(contents);
		editorPane.setCaretPosition(caret + snippet.length());
	}

}
