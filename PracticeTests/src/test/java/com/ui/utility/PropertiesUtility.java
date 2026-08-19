package com.ui.utility;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

public class PropertiesUtility {
	
	public static String readProperty(String url) throws IOException {
		File f=new File(System.getProperty("user.dir")+ "\\config\\"+ "QA" +".properties");
		FileReader fr=new FileReader(f);		
		Properties p = new Properties();
		p.load(fr);
		String value=p.getProperty(url);
		return value;
	}
    
    
}
