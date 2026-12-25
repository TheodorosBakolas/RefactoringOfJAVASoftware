package view;

import java.awt.EventQueue;

import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;

import controller.LatexEditorController;
import model.VersionsManager;
import model.strategies.VolatileVersionsStrategy;

/** The first window: start a new document or open one from the disk. */
public class OpeningWindow {

	private final JFrame frame = new JFrame();
	private final LatexEditorController latexEditorController = LatexEditorController.getInstance();
	
	public static void main(String[] args) {
		EventQueue.invokeLater(OpeningWindow::new);
	}

	public OpeningWindow() {
		VersionsManager.getInstance().setStrategy(new VolatileVersionsStrategy());
		initialize();
		frame.setVisible(true);
	}

	private void initialize() {
		frame.setBounds(100, 100, 450, 300);
		frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JButton btnCreateNewDocument = addButton("Create New Document", this::createNewDocument);
		btnCreateNewDocument.setBounds(89, 26, 278, 36);
		
		JButton btnOpenExistingDocument = addButton("Open Existing Document", this::openExistingDocument);
		btnOpenExistingDocument.setBounds(89, 92, 278, 36);
		
		JButton btnExit = addButton("Exit", () -> System.exit(0));
		btnExit.setBounds(99, 169, 268, 25);
	}
	
	
	private JButton addButton(String label, Runnable action) {
		JButton button = new JButton(label);
		button.addActionListener(event -> action.run());
		frame.getContentPane().add(button);
		return button;
	}
	
	
	private void createNewDocument() {
		new ChooseTemplate(latexEditorController, "opening");
		frame.dispose();
	}
	
	
	private void openExistingDocument() {
		latexEditorController.setType("emptyTemplate");
		latexEditorController.enact("create");
		
		JFileChooser chooser = new JFileChooser();
		if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
			MainWindow mainWindow = new MainWindow();
			frame.dispose();
			mainWindow.loadFileFromDisk(chooser);
		}
	}
}
