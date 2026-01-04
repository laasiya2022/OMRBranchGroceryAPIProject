package org.omrbranch;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class A {
	public static void main(String[] args) throws StreamReadException, DatabindException, IOException {
		ObjectMapper mapper = new ObjectMapper();
		
		Emplo emp = mapper.readValue(new File(System.getProperty("user.dir")+"\\src\\test\\resources\\Two.json"), Emplo.class);

		int page = emp.getPage();
		System.out.println(page);
		int per_page = emp.getPer_page();
		System.out.println(per_page);
		int total = emp.getTotal();
		System.out.println(total);
		int total_pages = emp.getTotal_pages();
		System.out.println(total_pages);
		
		ArrayList<Emplo2> data = emp.getData();
		for (Emplo2 emplo2 : data) {
			int id = emplo2.getId();
			System.out.println(id);
		System.out.println(emplo2.getFlightName());
		System.out.println(emplo2.getCountry());
		System.out.println(emplo2.getDestinations());
		System.out.println(emplo2.getURL());	
			
		}
		Emplo1 support = emp.getSupport();
		System.out.println(support.getText());
		System.out.println(support.getUrl());
		
		
		

	}

}
