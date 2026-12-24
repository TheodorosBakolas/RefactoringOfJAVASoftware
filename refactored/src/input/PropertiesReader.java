package input;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class PropertiesReader {
	
	
	public static String PROPERTIES_PATH = "properties/";
	public static String PROPERTIES_TYPES_FILE = "propertiesTypes.properties";
	
	private ResourcesLoader resourcesLoader;
	private Properties propertiesTypes = new Properties();
	
	public PropertiesReader() {
		
		resourcesLoader = ResourcesLoader.getInstance();
		
		InputStream input = getInputStream(getPropertiesFolderPath()+PROPERTIES_TYPES_FILE);
		propertiesTypes = loadProperties(input);
	}
	
	public String getPropertiesFolderPath() {
		return ResourcesLoader.RESOURCES_PATH+PROPERTIES_PATH;
	}
	
	public InputStream getInputStream(String filePath) {
		return resourcesLoader.loadInputStream(filePath);
	}
	
	
	public Properties getProperties(String propertiesType) {
			
		if (!propertiesTypes.containsKey(propertiesType)) {
			String errorMessage = getErrorMessage(propertiesType);
			System.err.println(errorMessage);
			JOptionPane.showMessageDialog(new JFrame(), errorMessage, "Fatal Error", JOptionPane.ERROR_MESSAGE);
		}
		
		InputStream input = getInputStream(getResourceFilePath(propertiesType));
		return loadProperties(input);
	}
		
	
	public String getErrorMessage(String propertiesType) {
		String filePath = getPropertiesFolderPath()+propertiesType+".properties";
		
		return "Missing "+filePath+" which is necessary for the program to be functional.";
	}
	
	
	public String getResourceFilePath(String propertiesType) {
		return getPropertiesFolderPath()+propertiesTypes.get(propertiesType);
	}
	

	public Properties loadProperties(InputStream inputStream) {
		
		Properties properties  = new Properties();
		
		try {
			properties.load(inputStream);
			return properties;
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		return properties;
	}
}
