package com.ui.utility;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class JsonUtility {
   
	public List<HashMap<String,String>> getJsonData() throws IOException {
		File f=new File(System.getProperty("user.dir")+"\\testData\\PurchaseOrder.json");
		String jsonContent=FileUtils.readFileToString(f);
		ObjectMapper mapper=new ObjectMapper();
		List<HashMap<String,String>> data=mapper.readValue(jsonContent, new TypeReference<List<HashMap<String,String>>>(){
			
		});
		return data;
		
	}
	
}
