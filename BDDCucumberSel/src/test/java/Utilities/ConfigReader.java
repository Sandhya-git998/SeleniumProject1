
package Utilities;

import java.io.File;
import java.io.FileReader;
import java.util.Properties;

public class ConfigReader {
	public static String read_project_configuation(String keyname) {
		try {
		FileReader File = new FileReader( new File("./ConfigFiles/ProjectConfiguration.properties"));
		Properties readproperty = new Properties();
		readproperty.load(File);
		return readproperty.getProperty(keyname).trim();
		}
		catch(Exception exception) {
			exception.getStackTrace();
			throw (new RuntimeException("**ERROR**: - Key With Name" + keyname + "does not exist"));
		}
	}
	
	public static String read_element_locator(String keyname) {
		try {
		FileReader File = new FileReader( new File("./ElementLocators/Locators.properties"));
		Properties readproperty = new Properties();
		readproperty.load(File);
		return readproperty.getProperty(keyname).trim();
		}
		catch(Exception exception) {
			exception.getStackTrace();
			throw (new RuntimeException("**ERROR**: - Locator With Name" + keyname + "does not exist"));
		}
	}

}
