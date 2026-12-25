package input;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FilenameFilter;
import java.io.InputStream;
import java.util.Scanner;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class ResourcesLoader {
	
	public static String RESOURCES_PATH = "resources/";
	private static ResourcesLoader RESOURCESLOADER_INSTANCE;
	
	
	public static ResourcesLoader getInstance() {
        if (RESOURCESLOADER_INSTANCE == null) {
            RESOURCESLOADER_INSTANCE = new ResourcesLoader();
        }
        return RESOURCESLOADER_INSTANCE;
    }
	
	public InputStream loadInputStream(String filePath) {
		
		InputStream input = null;
		
		try {
			input = new FileInputStream(filePath);
			
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		
		return input;
	}

	
	public FilenameFilter createExtensionFilter(String extension) {
		
		FilenameFilter filter = new FilenameFilter() {
	        @Override
	        public boolean accept(File f, String name) {
	            return name.endsWith(extension);
	        }
	    };
	    
	    return filter;
	}

	
	public String getFileInString(String fileName) {
		return readFile(getScanner(fileName));
	}
	
	
	public Scanner getScanner(String fileName) {
		Scanner scanner = null;
		
		try {
			return new Scanner(new FileInputStream(fileName), "UTF-8");
			
		} catch (FileNotFoundException e) {
			String errorMessage = "Missing "+fileName+" which is necessary for the program to be functional.";
			System.err.println(errorMessage);
			JOptionPane.showMessageDialog(new JFrame(), errorMessage, "Fatal Error", JOptionPane.ERROR_MESSAGE);
		}
		return scanner;
	}
	
	
	public String readFile(Scanner scanner) {
		String text = "";
		
		while (scanner.hasNextLine()){
			 text += scanner.nextLine()+"\n";
		}
		scanner.close();
		
		return text;
	}
}
