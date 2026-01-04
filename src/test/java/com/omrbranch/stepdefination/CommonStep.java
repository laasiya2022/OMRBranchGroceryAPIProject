package com.omrbranch.stepdefination;



import org.junit.Assert;

import com.omrbranch.baseclass.BaseClass;

import io.cucumber.java.en.Then;


public class CommonStep extends BaseClass{
	//add3d for testing
	@Then("User should verify the status code is {int}")
	public void userShouldVerifyTheStatusCodeIs(Integer int1) {
		int statusCode = getStatusCode(TC001_LoginStep.globalData.getResponse());
		System.out.println(statusCode);
		Assert.assertEquals("verify status code", statusCode, 200);
    
	}
}
