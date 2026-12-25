package view;

import javax.swing.JCheckBoxMenuItem;
import javax.swing.JEditorPane;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;

import controller.LatexEditorController;
import model.Document;
import model.VersionsManager;

/** The editor: the text of the document, with the File, Commands and Strategy menus above it. */
public class MainWindow {

	private final LatexEditorController latexEditorController = LatexEditorController.getInstance();
	private final JFrame frame = new JFrame();
	private final JEditorPane editorPane = new JEditorPane();
	
	private final JMenu commandsMenu = new JMenu("Commands");
	private final JMenuItem addChapter = latexItem("Add chapter", "chapter");
	private final JCheckBoxMenuItem volatileStrategy = new JCheckBoxMenuItem("Volatile");
	private final JCheckBoxMenuItem stableStrategy = new JCheckBoxMenuItem("Stable");

	public MainWindow() {
		latexEditorController.setJEditorPane(editorPane);
		initialize();
		showStrategy();
		showDocument();
		frame.setVisible(true);
	}

	private void initialize() {
		frame.setBounds(100, 100, 823, 566);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JMenuBar menuBar = new JMenuBar();
		menuBar.setBounds(0, 0, 805, 26);
		menuBar.add(createFileMenu());
		menuBar.add(createCommandsMenu());
		menuBar.add(createStrategyMenu());
		frame.getContentPane().add(menuBar);
		
		JScrollPane scrollPane = new JScrollPane(editorPane);
		scrollPane.setBounds(10, 39, 783, 467);
		frame.getContentPane().add(scrollPane);
	}
	
	
	private JMenu createFileMenu() {
		return fill(new JMenu("File"),
			item("New file", this::chooseTemplate),
			item("Open file...", this::openFile),
			item("Save", this::save),
			item("Save As...", this::saveAs),
			item("Save as HTML", this::saveAsHTML),
			item("Exit", () -> System.exit(0)));
	}
	
	
	private JMenu createCommandsMenu() {
		return fill(commandsMenu,
			addChapter,
			fill(new JMenu("Add Section"),
				latexItem("Add section", "section"),
				latexItem("Add subsection", "subsection"),
				latexItem("Add subsubsection", "subsubsection")),
			fill(new JMenu("Add enumeration list"),
				latexItem("Itemize", "itemize"),
				latexItem("Enumerate", "enumerate")),
			latexItem("Add table", "table"),
			latexItem("Add figure", "figure"));
	}
	
	
	private JMenu createStrategyMenu() {
		volatileStrategy.addActionListener(event -> useStrategy("volatile"));
		stableStrategy.addActionListener(event -> useStrategy("stable"));
		
		return fill(new JMenu("Strategy"),
			fill(new JMenu("Enable"), volatileStrategy, stableStrategy),
			item("Disable", this::disableStrategy),
			item("Rollback", this::rollback));
	}
	
	
	private static JMenu fill(JMenu menu, JMenuItem... items) {
		for (JMenuItem item : items) {
			menu.add(item);
		}
		return menu;
	}
	
	
	private static JMenuItem item(String label, Runnable action) {
		JMenuItem item = new JMenuItem(label);
		item.addActionListener(event -> action.run());
		return item;
	}
	
	
	/** A menu item that inserts a piece of LaTeX. The types are in commandTemplates.properties. */
	private JMenuItem latexItem(String label, String type) {
		return item(label, () -> {
			latexEditorController.setLastCommandType(type);
			latexEditorController.enact("addLatex");
		});
	}
	
	
	private void chooseTemplate() {
		saveEditToMemory();
		new ChooseTemplate(latexEditorController, "main");
		frame.dispose();
	}
	
	
	private void openFile() {
		JFileChooser filechooser = new JFileChooser();
		if (filechooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
			loadFileFromDisk(filechooser);
		}
	}
	
	
	public void loadFileFromDisk(JFileChooser filechooser) {
		if(!filechooser.getSelectedFile().isFile()) {
			JOptionPane.showMessageDialog(frame, "There is no file "+filechooser.getSelectedFile(), "Error", JOptionPane.ERROR_MESSAGE);
			return;
		}
		
		latexEditorController.setFilename(filechooser.getSelectedFile().toString());
		latexEditorController.enact("load");
		showDocument();
	}
	
	
	/** Shows the text of the document. A letter takes no commands, and an article has no chapters. */
	private void showDocument() {
		String type = latexEditorController.getType();
		commandsMenu.setEnabled(!type.equals("letterTemplate"));
		addChapter.setEnabled(!type.equals("articleTemplate"));
		editorPane.setText(latexEditorController.getCurrentDocument().getContents());
	}
	
	
	private void save() {
		saveEditToMemory();
		if (latexEditorController.getFilename() == null) {
			saveFileToDisk();
		}
		else {
			latexEditorController.enact("save");
		}
	}
	
	
	private void saveAs() {
		saveEditToMemory();
		saveFileToDisk();
	}
	
	
	private void saveAsHTML() {
		saveEditToMemory();
		saveHTMLToDisk();
	}
	
	
	public void saveEditToMemory() {
		latexEditorController.setText(editorPane.getText());
		latexEditorController.enact("edit");
	}
	
	
	public void saveFileToDisk() {
		String filename = askWhereToSave(".tex");
		if (filename != null) {
			latexEditorController.setFilename(filename);
			latexEditorController.enact("save");
		}
	}
	
	
	public void saveHTMLToDisk() {
		String filename = askWhereToSave(".html");
		if (filename != null) {
			latexEditorController.setFilenameHTML(filename);
			latexEditorController.setIsHTML(true);
			latexEditorController.enact("save");
			latexEditorController.setIsHTML(false);
		}
	}
	
	
	/** Returns the chosen file name, always with this extension, or null if the user cancels. */
	private static String askWhereToSave(String extension) {
		JFileChooser filechooser = new JFileChooser();
		if (filechooser.showSaveDialog(null) != JFileChooser.APPROVE_OPTION) {
			return null;
		}
		String filename = filechooser.getSelectedFile().toString();
		return filename.endsWith(extension) ? filename : filename+extension;
	}
	
	
	private void useStrategy(String strategy) {
		boolean isEnabled = VersionsManager.getInstance().isEnabled();
		latexEditorController.setStrategy(strategy);
		latexEditorController.enact(isEnabled ? "changeVersionsStrategy" : "enableVersionsManagement");
		showStrategy();
	}
	
	
	private void disableStrategy() {
		latexEditorController.enact("disableVersionsManagement");
		showStrategy();
	}
	
	
	/** Ticks the way versions are kept now and lets the user choose only the other one. */
	private void showStrategy() {
		boolean isEnabled = VersionsManager.getInstance().isEnabled();
		boolean isVolatile = isEnabled && "volatile".equals(latexEditorController.getStrategy());
		boolean isStable = isEnabled && "stable".equals(latexEditorController.getStrategy());
		
		volatileStrategy.setSelected(isVolatile);
		volatileStrategy.setEnabled(!isVolatile);
		stableStrategy.setSelected(isStable);
		stableStrategy.setEnabled(!isStable);
	}
	
	
	private void rollback() {
		Document before = latexEditorController.getCurrentDocument();
		latexEditorController.enact("rollbackToPreviousVersion");
		Document after = latexEditorController.getCurrentDocument();
		if (after != before) {
			editorPane.setText(after.getContents());
		}
	}
}
