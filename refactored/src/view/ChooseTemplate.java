package view;

import java.util.LinkedHashMap;
import java.util.Map;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JRadioButton;

import controller.LatexEditorController;

/** Asks which template a new document starts from. */
public class ChooseTemplate {

	private final JFrame frame = new JFrame();
	private final LatexEditorController latexEditorController;
	private final String previous;
	
	/** Every radio button with the template it stands for. */
	private final Map<JRadioButton, String> templates = new LinkedHashMap<>();

	/**
	 * @param previous the window that "Back" returns to: "main" or "opening"
	 */
	public ChooseTemplate(LatexEditorController latexEditorController, String previous) {
		this.latexEditorController = latexEditorController;
		this.previous = previous;
		initialize();
		frame.setVisible(true);
	}

	private void initialize() {
		frame.setBounds(100, 100, 450, 300);
		frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JLabel lblChooseTemplate = new JLabel("Choose template. (Leave empty for blank document)");
		lblChooseTemplate.setBounds(42, 13, 332, 16);
		frame.getContentPane().add(lblChooseTemplate);
		
		addTemplate("Book", "bookTemplate", 42, 51);
		addTemplate("Report", "reportTemplate", 213, 51);
		addTemplate("Article", "articleTemplate", 42, 137);
		addTemplate("Letter", "letterTemplate", 213, 137);
		
		addButton("Back", this::goBack, 46);
		addButton("Create", this::createDocument, 213);
	}
	
	
	private void addTemplate(String label, String template, int x, int y) {
		JRadioButton radioButton = new JRadioButton(label);
		radioButton.setBounds(x, y, 127, 25);
		radioButton.addActionListener(event -> deselectOthers(radioButton));
		templates.put(radioButton, template);
		frame.getContentPane().add(radioButton);
	}
	
	
	private void addButton(String label, Runnable action, int x) {
		JButton button = new JButton(label);
		button.setBounds(x, 196, 97, 25);
		button.addActionListener(event -> action.run());
		frame.getContentPane().add(button);
	}
	
	
	/** A ButtonGroup would do this too, but then a choice could not be taken back for a blank document. */
	private void deselectOthers(JRadioButton clicked) {
		for (JRadioButton radioButton : templates.keySet()) {
			if (radioButton != clicked) {
				radioButton.setSelected(false);
			}
		}
	}
	
	
	private String getChosenTemplate() {
		for (JRadioButton radioButton : templates.keySet()) {
			if (radioButton.isSelected()) {
				return templates.get(radioButton);
			}
		}
		return "emptyTemplate";
	}
	
	
	private void createDocument() {
		latexEditorController.setType(getChosenTemplate());
		latexEditorController.enact("create");
		new MainWindow();
		frame.dispose();
	}
	
	
	private void goBack() {
		if (previous.equals("main")) {
			new MainWindow();
		}
		else {
			new OpeningWindow();
		}
		frame.dispose();
	}
}
