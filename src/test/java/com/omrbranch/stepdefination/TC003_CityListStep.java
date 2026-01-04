package com.omrbranch.stepdefination;

import java.util.ArrayList;
import java.util.List;

import com.omrbranch.address.CityList_Input_Pojo;
import com.omrbranch.address.Datum;
import com.omrbranch.address.StateListAndCityList_Output_Pojo;
import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.endpoints.EndPoints1;
import com.omrbranch.payload.address.AddressPayLoad;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

public class TC003_CityListStep extends BaseClass{
  public static AddressPayLoad addressPayload=new AddressPayLoad();

	@Given("User add header  for to get CityList")
	public void userAddHeaderForToGetCityList() {
		List<Header> lstHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Content-Type", "application/json");
		lstHeader.add(h1);
		lstHeader.add(h2);
		Headers headers = new Headers(lstHeader);
		addHeaders(headers);

	    
	}
	@When("User add request body state id for  get city list")
	public void userAddRequestBodyStateIdForGetCityList() {
		//CityList_Input_Pojo cityList = new CityList_Input_Pojo("stateIdText");
    AddressPayLoad cityInputList=new AddressPayLoad();
    CityList_Input_Pojo addCityPayload = cityInputList.addCityPayload(TC001_LoginStep.globalData.getStateIdText());
	addBody(addCityPayload);
	}
	@When("User send {string} request for CityList endpoint")
	public void userSendRequestForCityListEndpoint(String string) {
		Response addReqType = addReqType("POST",EndPoints1.CITYLIST);
		TC001_LoginStep.globalData.setResponse(addReqType);

	   
	}
	
	@Then("User verify the cityList response message matches {string} and saved city id")
	public void userVerifyTheCityListResponseMessageMatchesAndSavedCityId(String string) {
	   StateListAndCityList_Output_Pojo as = TC001_LoginStep.globalData.getResponse().as(StateListAndCityList_Output_Pojo.class);
	   ArrayList<Datum> cityList1 = as.getData();
		for (Datum eachCityList : cityList1) {
			String name = eachCityList.getName();
			// System.out.println("Hello");
			if (name.equals("Adikaratti")) {
				int cityIdNum = eachCityList.getId();
				String cityIdNumber = String.valueOf(cityIdNum);
				TC001_LoginStep.globalData.setCityIdNumber(cityIdNumber);
				//TC001_LoginStep.globalData.getCityIdNum();
				System.out.println(cityIdNumber);
				break;
			}

		}
	}



	

}
