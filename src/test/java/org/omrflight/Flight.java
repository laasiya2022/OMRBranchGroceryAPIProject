package org.omrflight;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Flight {
public static void main(String[] args) {
Flight flight=new Flight();

flight.createFlight();
flight.getFlight();
flight.updateFlight();
flight.patchFlight();
//flight.deleteFlight();
flight.listFlighs();



}
public void createFlight() {
	RequestSpecification reqSpec;
	//1.Intialize the Rest Assured 
	reqSpec=RestAssured.given();
	
	//2.Pass the header name,Body(req body,payload),Auth
	reqSpec=reqSpec.header("Content-Type","application/json");
	
	//3.Payload reqBody
	reqSpec=reqSpec.body("{\r\n"
			+ "    \"flightName\": \"AirIndia\",\r\n"
			+ "    \"Country\": \"India\",\r\n"
			+ "    \"Destinations\": \"87\",\r\n"
			+ "    \"URL\": \"https:\\/\\/en.wikipedia.org\\/wiki\\/Air_India\"\r\n"
			+ "}");
	
	//4Req type,EndPoint
	Response response=reqSpec.post("https://omrbranch.com/api/flights");
	
	//5.Status Code
	int statusCode = response.getStatusCode();
	System.out.println(statusCode);
	
	//Res Body----->AsString
String asString = response.asString();
System.out.println(asString);

	//Res Body ---->AsPrettyString
String asPrettyString = response.asPrettyString();
System.out.println(asPrettyString);
	
}
public void getFlight() {
	RequestSpecification reqSpec;
	//1.Intialize the Rest Assured 
	reqSpec=RestAssured.given();
	
	//2.Pass the header name,Body(req body,payload),Auth
	reqSpec=reqSpec.header("Content-Type","application/json");
	
	
	
	//4Req type,EndPoint
	Response response=reqSpec.get("https://omrbranch.com/api/flight/34543");
	
	//5.Status Code
	int statusCode = response.getStatusCode();
	System.out.println(statusCode);
	
	//Res Body----->AsString
String asString = response.asString();
System.out.println(asString);

	//Res Body ---->AsPrettyString
String asPrettyString = response.asPrettyString();
System.out.println(asPrettyString);
}
public void updateFlight() {
	RequestSpecification reqSpec;
	//1.Intialize the Rest Assured 
	reqSpec=RestAssured.given();
	
	//2.Pass the header name,Body(req body,payload),Auth
	reqSpec=reqSpec.header("Content-Type","application/json");
	
	//3.Payload reqBody
	reqSpec=reqSpec.body("{\r\n"
			+ "    \"flightName\": \"AirIndia\",\r\n"
			+ "    \"Country\": \"India\",\r\n"
			+ "    \"Destinations\": 92,\r\n"
			+ "    \"URL\": \"https:\\/\\/en.wikipedia.org\\/wiki\\/Air_India\"\r\n"
			+ "}");
	
	//4Req type,EndPoint
	Response response=reqSpec.put("https://omrbranch.com/api/flight/34543");
	
	//5.Status Code
	int statusCode = response.getStatusCode();
	System.out.println(statusCode);
	
	//Res Body----->AsString
String asString = response.asString();
System.out.println(asString);

	//Res Body ---->AsPrettyString
String asPrettyString = response.asPrettyString();
System.out.println(asPrettyString);

}

public void patchFlight() {
	RequestSpecification reqSpec;
	//1.Intialize the Rest Assured 
	reqSpec=RestAssured.given();
	
	//2.Pass the header name,Body(req body,payload),Auth
	reqSpec=reqSpec.header("Content-Type","application/json");
	
	//3.Payload reqBody
	reqSpec=reqSpec.body("{\r\n"
			+ "    \"Destinations\": 35\r\n"
			+ "}");
	
	//4Req type,EndPoint
	Response response=reqSpec.patch("https://omrbranch.com/api/flight/34543");
	
	//5.Status Code
	int statusCode = response.getStatusCode();
	System.out.println(statusCode);
	
	//Res Body----->AsString
String asString = response.asString();
System.out.println(asString);

	//Res Body ---->AsPrettyString
String asPrettyString = response.asPrettyString();
System.out.println(asPrettyString);

}
public void deleteFlight() {
	RequestSpecification reqSpec;
	//1.Intialize the Rest Assured 
	reqSpec=RestAssured.given();
	
	//2.Pass the header name,Body(req body,payload),Auth
	reqSpec=reqSpec.header("Content-Type","application/json");
	
	
	//4Req type,EndPoint
	Response response=reqSpec.delete("https://omrbranch.com/api/flight/34543");
	
	//5.Status Code
	int statusCode = response.getStatusCode();
	System.out.println(statusCode);
	
	//Res Body----->AsString
String asString = response.asString();
System.out.println(asString);

	//Res Body ---->AsPrettyString
String asPrettyString = response.asPrettyString();
System.out.println(asPrettyString);
	

}
public void listFlighs() {
	RequestSpecification reqSpec;
	//1.Intialize the Rest Assured 
	reqSpec=RestAssured.given();
	
	//2.Pass the header name,Body(req body,payload),Auth
	reqSpec=reqSpec.header("Content-Type","application/json");
	
	
	//4Req type,EndPoint
	Response response=reqSpec.get("https://omrbranch.com/api/flights?page=1");
	
	//5.Status Code
	int statusCode = response.getStatusCode();
	System.out.println(statusCode);
	
	//Res Body----->AsString
String asString = response.asString();
System.out.println(asString);

	//Res Body ---->AsPrettyString
String asPrettyString = response.asPrettyString();
System.out.println(asPrettyString);
	

}
}

