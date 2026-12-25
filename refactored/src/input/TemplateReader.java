package input;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FilenameFilter;
import java.util.HashMap;
import java.util.Scanner;

import javax.swing.JFrame;
import javax.swing.JOptionPane;


public class TemplateReader {
	
	public static String TEMPLATES_PATH = "latexTemplates/";
	private static String FILE_EXTENSION = ".txt";
	private ResourcesLoader resourcesLoader;
	private File[] templateFiles;
	private HashMap<String, String> templates;
	
	
	public TemplateReader() {
		resourcesLoader = ResourcesLoader.getInstance();
		setTemplateFiles();
		setTemplates();
	}
	
	
	public void setTemplateFiles() {
		File file = new File(getTemplateFolderPath());
		FilenameFilter filter = resourcesLoader.createExtensionFilter(FILE_EXTENSION);
		
		templateFiles = file.listFiles(filter);
	}
	
	
	public String getTemplateFolderPath() {
		return ResourcesLoader.RESOURCES_PATH+TEMPLATES_PATH;
	}
	
	
	public void setTemplates() {
		templates = new HashMap<String, String>();
		
		for (File templateFile : templateFiles) {
			templates.put(getfileName(templateFile), resourcesLoader.readFile(getScanner(templateFile)));
		}
	}
	
	
	public Scanner getScanner(File file) {
		Scanner scanner = null;
		
		try {
			return new Scanner(file, "UTF-8");
			
		} catch (FileNotFoundException e) {
			String errorMessage = getErrorMessage(file.getName());
			System.err.println(errorMessage);
			JOptionPane.showMessageDialog(new JFrame(), errorMessage, "Fatal Error", JOptionPane.ERROR_MESSAGE);
		}
		return scanner;
	}
	
	
	public String getErrorMessage(String fileName) {
		String filePath = getTemplateFolderPath()+fileName;
		
		return "Missing "+filePath+" which is necessary for the program to be functional.";
	}
	
	
	public String getfileName(File file) {
		return file.getName().split(FILE_EXTENSION)[0];
	}
	
	public HashMap<String, String> getTemplates(){
		return templates;
	}
	
}
