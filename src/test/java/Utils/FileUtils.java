package Utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;


public class FileUtils {
	
	
	public String getRegistrationDataFromPropertiesFile(String key) throws IOException {
		
		FileInputStream fis = new FileInputStream("src\\test\\resources\\RegistrationConfig.properties");
		
		Properties p = new Properties();
		
		p.load(fis);
		
		String value = p.getProperty(key);
		
		return value;
		
		
	}
	
	
	public String getDataFromPreConfigFile(String key) throws IOException {
		
		FileInputStream fis = new FileInputStream("src\\test\\resources\\PreConfig.properties");
		
		Properties p = new Properties();
		
		p.load(fis);
		
		String value = p.getProperty(key);
		
		return value;
		
		
	}
	
	
	

}
