package org.wipro.automation.sd.utilitiesPkg;


import java.io.FileReader;
import java.util.Properties;

public class ReadDataProp 
{

	public static String read_config_data(String key) throws Exception
	{
		FileReader fr = new FileReader("./testdata/config.properties");
		
		Properties prop = new Properties();
		
		prop.load(fr);
		
		return prop.get(key).toString();
		
		
	}
	
	public static String read_element_data(String key) throws Exception
	{
		FileReader fr = new FileReader("./testdata/element.properties");
		
		Properties prop = new Properties();
		
		prop.load(fr);
		
		return prop.get(key).toString();
		
	}
	
	
	
}
