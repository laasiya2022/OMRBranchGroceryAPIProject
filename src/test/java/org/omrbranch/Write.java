package org.omrbranch;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import com.fasterxml.jackson.core.exc.StreamWriteException;
import com.fasterxml.jackson.databind.DatabindException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Write {
	public static void main(String[] args) throws StreamWriteException, DatabindException, IOException {
		
	
ObjectMapper mapper=new ObjectMapper();
ArrayList<Emplo2> c=new ArrayList<>();
Emplo2 e1=new Emplo2(3,"AirIndia","India","28","https:\\/\\/en.wikipedia.org\\/wiki\\/Air_India");
Emplo2 e2=new Emplo2(33,"AirIndia","India","20","https:\\/\\/en.wikipedia.org\\/wiki\\/Air_India");
Emplo2 e3=new Emplo2(36,"AirIndia","India","71","https:\\/\\/en.wikipedia.org\\/wiki\\/Air_India");
Emplo2 e4=new Emplo2(42,"AirIndia","India","98","https:\\/\\/en.wikipedia.org\\/wiki\\/Air_India");
Emplo2 e5=new Emplo2(49,"AirIndia","India","88","https:\\/\\/en.wikipedia.org\\/wiki\\/Air_India");
Emplo2 e6=new Emplo2(59,"AirIndia","India","87","https:\\/\\/en.wikipedia.org\\/wiki\\/Air_India");
c.add(e1);
c.add(e2);
c.add(e3);
c.add(e4);
c.add(e5);
c.add(e6);
Emplo1 emplo1=new Emplo1("https:\\/\\/omrbranch.com","For Joining Automation Course, Please Contact-Velmurugan 9944152058");




Emplo emp=new Emplo(1,6,9118,1520,c,emplo1);
mapper.writeValue(new File(System.getProperty("user.dir")+"\\src\\test\\resources\\Emplo.json"),emp);
}
}
