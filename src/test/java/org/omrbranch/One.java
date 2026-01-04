package org.omrbranch;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class One {
	public static void main(String[] args) throws FileNotFoundException, IOException, ParseException {
		//1.Create the object for JSONparser
		JSONParser json=new JSONParser();
		
		//2.PAss the json file to fetch values
		Object parse = json.parse(new FileReader(System.getProperty("user.dir")+"\\src\\test\\resources\\Employye.json"));
		
		JSONObject jsonObject=(JSONObject) parse;
		Object object = jsonObject.get("data");
		JSONObject jsonObject1=(JSONObject) object;
		//String name=(String) object;
		System.out.println(object);
		
		Object object1 = jsonObject1.get("flightName");
		System.out.println(object1);
		Object object2 = jsonObject1.get("id");
		System.out.println(object2);
		Object object3 = jsonObject1.get("Country");
		System.out.println(object3);
		Object object4 = jsonObject1.get("Destinations");
		System.out.println(object4);
		Object object5 = jsonObject1.get("URL");
		System.out.println(object5);
		Object object6 = jsonObject1.get("Created_Date");
		System.out.println(object6);
		Object object10 = jsonObject1.get("Updated_Date");
		System.out.println(object10);
		Object object7 = jsonObject.get("support");
		JSONObject json1=(JSONObject) object7;
		Object object8 = json1.get("url");
		System.out.println(object8);
		//JSONObject json1=(JSONObject) object7;
		Object object9 = json1.get("text");
		System.out.println(object9);
		
		
		
		
		
	
	}
	

}
