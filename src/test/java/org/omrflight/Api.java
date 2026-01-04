package org.omrflight;

import org.junit.Test;

import io.restassured.response.Response;

public class Api extends BaseClass {
	@Test
	public void login() {
	addHeader("accept", "application/json");
	addBasicAuth("laasiya.sivanandam@gmail.com", "Jithu2022!");
	Response addReqType = addReqType("POST", "https://omrbranch.com/api/postmanBasicAuthLogin");
	System.out.println(addReqType);
	String resBodyAsPrettyString = getResBodyAsPrettyString(addReqType);
	System.out.println(resBodyAsPrettyString);
	}

}
