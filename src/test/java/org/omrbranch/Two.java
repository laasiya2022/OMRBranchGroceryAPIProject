package org.omrbranch;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class Two {
	public static void main(String[] args) throws FileNotFoundException, IOException, ParseException {
		//.create object for JSONParser
		JSONParser jsonParser=new JSONParser();
		//pass the json file to fretch values
		Object  parse=jsonParser.parse(new FileReader(System.getProperty("user.dir")+"\\src\\test\\resources\\Two.json"));
		JSONObject jsonObject=(JSONObject)parse;
		Object object = jsonObject.get("page");
		System.out.println(object);
		Object object1 = jsonObject.get("per_page");
		System.out.println(object1);
		Object object2 = jsonObject.get("total");
		System.out.println(object2);
		Object object3 = jsonObject.get("total_pages");
		System.out.println(object3);
		Object object4 = jsonObject.get("data");
		System.out.println(object4);
		JSONArray array=(JSONArray)object4;
		for (int i = 0; i < array.size(); i++) {
			Object object5 = array.get(i);
			//System.out.println(object5);
			JSONObject json=(JSONObject)object5;
			Object object6 = json.get("id");
			System.out.println(object6);
			Object object7 = json.get("flightName");
			System.out.println(object7);
			Object object8 = json.get("Country");
			System.out.println(object8);
			Object object9 = json.get("Destinations");
			System.out.println(object9);
			Object object10 = json.get("URL");
			System.out.println(object10);
			
		}
		Object j = jsonObject.get("support");
		//System.out.println(j);
		JSONObject js=(JSONObject)j;
		Object object11 = js.get("url");
		System.out.println(object11);
		Object object12 = js.get("text");
		System.out.println(object12);
				
		
		
	}

}
