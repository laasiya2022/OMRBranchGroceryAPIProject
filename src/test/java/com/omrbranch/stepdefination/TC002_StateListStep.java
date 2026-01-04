package com.omrbranch.stepdefination;

import java.util.ArrayList;

import com.omrbranch.address.Datum;
import com.omrbranch.address.StateListAndCityList_Output_Pojo;
import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.endpoints.EndPoints1;
import com.omrbranch.globaldata.GlobalData;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;

public class TC002_StateListStep extends BaseClass {

	@Given("User add headers for to StateList")
	public void userAddHeadersForToStateList() {
		addHeader("accept", "appliction/json");

	}

	@When("User send {string} request for StateList endpoint")
	public void userSendRequestForStateListEndpoint(String string) {
		Response response = addReqType("GET", EndPoints1.STATELIST);
		TC001_LoginStep.globalData.setResponse(response);

	}

	@Then("User should verify the stateList response message matches {string} and saved state id")
	public void userShouldVerifyTheStateListResponseMessageMatchesAndSavedStateId(String string) {
//		TC001_LoginStep.globalData.getResponse.as(StateListASndCityList_Output_Pojo.class);

		StateListAndCityList_Output_Pojo stateListAndCityList_Output_Pojo = TC001_LoginStep.globalData.getResponse()
				.as(StateListAndCityList_Output_Pojo.class);
		ArrayList<Datum> stateList = stateListAndCityList_Output_Pojo.getData();
		for (Datum datum : stateList) {
			String name = datum.getName();
			//System.out.println("Hello");
			if (name.equals("Tamil Nadu")) {
				int stateId = datum.getId();
				String stateIdText = String.valueOf(stateId);
				TC001_LoginStep.globalData.setStateIdText(stateIdText);
				TC001_LoginStep.globalData.setStateId(stateId);
				System.out.println(stateId);
				break;
			}

		}
		
	}

}
