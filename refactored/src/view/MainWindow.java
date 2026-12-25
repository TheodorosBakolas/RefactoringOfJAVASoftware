package view;

import javax.swing.JFrame;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import controller.LatexEditorController;
import model.Document;
import model.VersionsManager;

import javax.swing.JEditorPane;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JScrollPane;
import javax.swing.JCheckBoxMenuItem;

public class MainWindow {

	private JFrame frame;
	private JEditorPane editorPane = new JEditorPane();
	private LatexEditorController latexEditorController;
	private JMenuItem addChapter;
	private JMenu mnCommands;
	/**
	 * Launch the application.
	 */
	

	/**
	 * Create the application.
	 * @param latexEditorController 
	 */
	public MainWindow() {
		this.latexEditorController = LatexEditorController.getInstance();
		latexEditorController.setJEditorPane(editorPane);
		initialize();
		frame.setVisible(true);
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 823, 566);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JMenuBar menuBar = new JMenuBar();
		menuBar.setBounds(0, 0, 805, 26);
		frame.getContentPane().add(menuBar);
		
		JMenu mnFile = new JMenu("File");
		menuBar.add(mnFile);
		
		JMenuItem mntmNewFile = new JMenuItem("New file");
		mntmNewFile.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				saveEditToMemory();
				ChooseTemplate chooseTemplate = new ChooseTemplate(latexEditorController, "main");
				frame.dispose();
			}
		});
		mnFile.add(mntmNewFile);
		
		JMenuItem mntmLoadFile = new JMenuItem("Open file...");
		mntmLoadFile.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JFileChooser filechooser = new JFileChooser();
				int option = filechooser.showOpenDialog(null);
				if(option == JFileChooser.APPROVE_OPTION) {
					loadFileFromDisk(filechooser);
				}
			}
		});
		mnFile.add(mntmLoadFile);
		
		JMenuItem mntmSave = new JMenuItem("Save");
		mntmSave.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				saveEditToMemory();
				if (latexEditorController.getFilename() == null) {
					saveFileToDisk();
				}
				else {
					latexEditorController.enact("save");
				}
			}
		});
		mnFile.add(mntmSave);
		addChapter = new JMenuItem("Add chapter");
		mnCommands = new JMenu("Commands");
		
		JMenuItem mntmSaveFile = new JMenuItem("Save As...");
		mntmSaveFile.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				saveEditToMemory();
				saveFileToDisk();
			}
		});
		mnFile.add(mntmSaveFile);
		
		JMenuItem mntmSaveFileAsHTML = new JMenuItem("Save as HTML");
		mntmSaveFileAsHTML.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				saveEditToMemory();
				saveHTMLToDisk();
			}
		});
		mnFile.add(mntmSaveFileAsHTML);
		
		JMenuItem mntmExit = new JMenuItem("Exit");
		mntmExit.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
			}
		});
		mnFile.add(mntmExit);
		
		
		menuBar.add(mnCommands);
		if(latexEditorController.getType().equals("letterTemplate")) {
			mnCommands.setEnabled(false);
		}
		
		addChapter.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				latexEditorController.setLastCommandType("chapter");
				latexEditorController.enact("addLatex");
			}
		});
		mnCommands.add(addChapter);
		if(latexEditorController.getType().equals("articleTemplate")) {
			addChapter.setEnabled(false);
		}
		
		JMenu addSection = new JMenu("Add Section");
		mnCommands.add(addSection);
		
		JMenuItem mntmAddSection = new JMenuItem("Add section");
		mntmAddSection.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				latexEditorController.setLastCommandType("section");
				latexEditorController.enact("addLatex");
			}
		});
		addSection.add(mntmAddSection);
		
		JMenuItem mntmAddSubsection = new JMenuItem("Add subsection");
		mntmAddSubsection.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				latexEditorController.setLastCommandType("subsection");
				latexEditorController.enact("addLatex");
			}
		});
		addSection.add(mntmAddSubsection);
		
		JMenuItem mntmAddSubsubsection = new JMenuItem("Add subsubsection");
		mntmAddSubsubsection.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				latexEditorController.setLastCommandType("subsubsection");
				latexEditorController.enact("addLatex");
			}
		});
		addSection.add(mntmAddSubsubsection);
		
		JMenu addEnumerationList = new JMenu("Add enumeration list");
		mnCommands.add(addEnumerationList);
		
		JMenuItem mntmItemize = new JMenuItem("Itemize");
		mntmItemize.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				latexEditorController.setLastCommandType("itemize");
				latexEditorController.enact("addLatex");
			}
		});
		addEnumerationList.add(mntmItemize);
		
		JMenuItem mntmEnumerate = new JMenuItem("Enumerate");
		mntmEnumerate.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				latexEditorController.setLastCommandType("enumerate");
				latexEditorController.enact("addLatex");
			}
		});
		addEnumerationList.add(mntmEnumerate);
		
		JMenuItem addTable = new JMenuItem("Add table");
		addTable.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				latexEditorController.setLastCommandType("table");
				latexEditorController.enact("addLatex");
			}
		});
		mnCommands.add(addTable);
		
		JMenuItem addFigure = new JMenuItem("Add figure");
		addFigure.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				latexEditorController.setLastCommandType("figure");
				latexEditorController.enact("addLatex");
			}
		});
		mnCommands.add(addFigure);
		
		JMenu mnStrategy = new JMenu("Strategy");
		menuBar.add(mnStrategy);
		
		JMenu mnEnable = new JMenu("Enable");
		mnStrategy.add(mnEnable);
		
		JCheckBoxMenuItem menuVolatile = new JCheckBoxMenuItem("Volatile");
		JCheckBoxMenuItem menuStable = new JCheckBoxMenuItem("Stable");
		menuStable.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				latexEditorController.setStrategy("stable");
				if(VersionsManager.getInstance().isEnabled() == false) {
					latexEditorController.enact("enableVersionsManagement");
				}
				else {
					latexEditorController.enact("changeVersionsStrategy");
				}
				showStrategy(menuVolatile, menuStable);
			}
		});

		menuVolatile.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				latexEditorController.setStrategy("volatile");
				if(VersionsManager.getInstance().isEnabled() == false) {
					latexEditorController.enact("enableVersionsManagement");
				}
				else {
					latexEditorController.enact("changeVersionsStrategy");
				}
				showStrategy(menuVolatile, menuStable);
			}
		});
		mnEnable.add(menuVolatile);
		
		mnEnable.add(menuStable);
		showStrategy(menuVolatile, menuStable);
		
		JMenuItem mntmDisable = new JMenuItem("Disable");
		mntmDisable.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				latexEditorController.enact("disableVersionsManagement");
				showStrategy(menuVolatile, menuStable);
			}
		});
		mnStrategy.add(mntmDisable);
		
		JMenuItem mntmRollback = new JMenuItem("Rollback");
		mntmRollback.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				Document before = latexEditorController.getCurrentDocument();
				latexEditorController.enact("rollbackToPreviousVersion");
				Document after = latexEditorController.getCurrentDocument();
				if(after != before) {
					editorPane.setText(after.getContents());
				}
			}
		});
		mnStrategy.add(mntmRollback);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 39, 783, 467);
		frame.getContentPane().add(scrollPane);
		scrollPane.setViewportView(editorPane);
		
		editorPane.setText(latexEditorController.getCurrentDocument().getContents());
	}
	
	
	public void loadFileFromDisk(JFileChooser filechooser) {
		if(!filechooser.getSelectedFile().isFile()) {
			JOptionPane.showMessageDialog(frame, "There is no file "+filechooser.getSelectedFile(), "Error", JOptionPane.ERROR_MESSAGE);
			return;
		}
		String filename = filechooser.getSelectedFile().toString();
		
		latexEditorController.setFilename(filename);
		latexEditorController.enact("load");
		mnCommands.setEnabled(true);
		addChapter.setEnabled(true);
		if(latexEditorController.getType().equals("letterTemplate")) {
			mnCommands.setEnabled(false);
		}
		if(latexEditorController.getType().equals("articleTemplate")) {
			addChapter.setEnabled(false);
		}
		editorPane.setText(latexEditorController.getCurrentDocument().getContents());
	}
	
	
	/** Ticks the way versions are kept now and lets the user choose only the other one. */
	private void showStrategy(JCheckBoxMenuItem menuVolatile, JCheckBoxMenuItem menuStable) {
		boolean isEnabled = VersionsManager.getInstance().isEnabled();
		boolean isVolatile = isEnabled && "volatile".equals(latexEditorController.getStrategy());
		boolean isStable = isEnabled && "stable".equals(latexEditorController.getStrategy());
		
		menuVolatile.setSelected(isVolatile);
		menuVolatile.setEnabled(!isVolatile);
		menuStable.setSelected(isStable);
		menuStable.setEnabled(!isStable);
	}
	
	
	public void saveEditToMemory() {
		latexEditorController.setText(editorPane.getText());
		latexEditorController.enact("edit");
	}
	
	
	public void saveFileToDisk() {
		JFileChooser filechooser = new JFileChooser();
		int option = filechooser.showSaveDialog(null);
		if(option == JFileChooser.APPROVE_OPTION) {
			
			String filename = filechooser.getSelectedFile().toString();
			if(filename.endsWith(".tex") == false) {
				filename = filename+".tex";
			}
			latexEditorController.setFilename(filename);
			latexEditorController.enact("save");
		}
	}
	
	
	public void saveHTMLToDisk() {
		JFileChooser filechooser = new JFileChooser();
		int option = filechooser.showSaveDialog(null);
		if(option == JFileChooser.APPROVE_OPTION) {
			
			String filename = filechooser.getSelectedFile().toString();
			if(filename.endsWith(".html") == false) {
				filename = filename+".html";
			}
			latexEditorController.setFilenameHTML(filename);
			latexEditorController.setIsHTML(true);
			latexEditorController.enact("save");
			latexEditorController.setIsHTML(false);
		}
	}
}
