package com.company.response;

import java.util.ArrayList;
import java.util.HashMap;

public class ResponseRest { // body de la respuesta

	private ArrayList<HashMap<String, String>> metadata = new ArrayList<>(); // envoltorio o forma con la que se respondera con los datos

	// setters and gueters
	public ArrayList<HashMap<String, String>> getMetadata() {
		return metadata;
	}

	public void setMetadata(String type, String code, String description) { // type error, code 500, description not found 
		HashMap<String, String> map = new HashMap<String, String>();
		
		map.put("type", type);
		map.put("code", code);
		map.put("description", description);
		
		metadata.add(map);
	}
	
	
}
