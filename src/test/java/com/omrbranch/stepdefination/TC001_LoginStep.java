package com.omrbranch.stepdefination;

import org.junit.Assert;

import com.omrbrach.pojo.login.Data;
import com.omrbrach.pojo.login.Root;
import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.endpoints.EndPoints1;
import com.omrbranch.globaldata.GlobalData;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;

public class TC001_LoginStep extends BaseClass{
	public static GlobalData globalData=new GlobalData();

	@Given("User add header")
	public void userAddHeader() {
		addHeader("accept","application/json");
	    
	}
	@When("User add basic authentication for login")
	public void userAddBasicAuthenticationForLogin() {
	   addBasicAuth("laasiya.sivanandam@gmail.com","Jithu2022!");
	}
	@When("User send {string} request for login endpoint")
	public void userSendRequestForLoginEndpoint(String string) {
	 Response response=   addReqType("POST",EndPoints1.LOGIN);
	 globalData.setResponse(response);
	}
	
	@Then("User should verify the login response body firstName present as {string} and get the logtoken saved")
	public void userShouldVerifyTheLoginResponseBodyFirstNamePresentAsAndGetTheLogtokenSaved(String string) {
	  Root login_Output_Pojo=globalData.getResponse().as(Root.class);
	  String first_name = login_Output_Pojo.getData().getFirst_name();
	  String logtoken = login_Output_Pojo.getData().getLogtoken();
	  globalData.setLogToken(logtoken);
	  System.out.println(first_name);
	  Assert.assertEquals("verify first name", first_name, "Laasiya");
	  
	}



}
