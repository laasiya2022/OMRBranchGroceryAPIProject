package com.omrbranch.stepdefination;

import java.util.ArrayList;
import java.util.List;

import org.junit.Assert;

import com.omrbranch.address.AddUserAddress_Input_Pojo;
import com.omrbranch.address.AddUserAddress_Output_Pojo;
import com.omrbranch.address.Update_Input_Pojo;
import com.omrbranch.address.Update_Output_Pojo;
import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.endpoints.EndPoints1;
import com.omrbranch.payload.address.AddressPayLoad;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

public class TC004_AddressStep extends BaseClass {
	


	@Given("User add header and bearer authorization for accessing address endpoints")
	public void userAddHeaderAndBearerAuthorizationForAccessingAddressEndpoints() {
		List<Header> lstHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Authorization", "Bearer " + TC001_LoginStep.globalData);
		Header h3 = new Header("Content-Type", "application/json");
		lstHeader.add(h1);
		lstHeader.add(h2);
		lstHeader.add(h3);

		Headers headers = new Headers(lstHeader);
		addHeaders(headers);   
	}
	@When("User add request body for add new address {string},{string},{string},{string},{string},{string},{string},{string},{string},and {string}")
	public void userAddRequestBodyForAddNewAddressAnd(String firstName, String lastName, String mobileNo,
			String apptName, String stateId, String cityId, String countryId, String zipCode, String address,
			String addressType) {

	 AddUserAddress_Input_Pojo addAddressPayload = TC003_CityListStep.addressPayload.addAddressPayload(firstName, lastName, mobileNo, apptName, stateId, cityId, countryId, zipCode, address, addressType);
		addBody(addAddressPayload);
	}
	@When("User send {string} request for addUserAddress endpoint")
	public void userSendRequestForAddUserAddressEndpoint(String string) {
		Response response = addReqType("POST",EndPoints1.ADDADDRESS); 
		TC001_LoginStep.globalData.setResponse(response);
	}

	@Then("User should verify the addUserAddress response message matches {string} and get the address id saved")
	public void userShouldVerifyTheAddUserAddressResponseMessageMatchesAndGetTheAddressIdSaved(String string) {
		AddUserAddress_Output_Pojo addUserAddress_Output =TC001_LoginStep.globalData.getResponse().as(AddUserAddress_Output_Pojo.class);
		String message = addUserAddress_Output.getMessage();
		int address_id = addUserAddress_Output.getAddress_id();
		String address = String.valueOf(address_id);
		TC001_LoginStep.globalData.setAddress(address);
		
		
		System.out.println(address);
	
		Assert.assertEquals(message, "Address added successfully","verify message");
	}

	@When("User add request body to update new address {string},{string},{string},{string},{string},{string},{string},{string},{string} and {string}")
	public void userAddRequestBodyToUpdateNewAddressAnd(String addressId, String firstName, String lastName,
			String mobileNo, String apptName, String stateId, String cityId, String countryId, String zipCode, String address,
			String addressType) {
		Update_Input_Pojo updateAddressPayload = addressPayload.updateAddressPayload(addressId, firstName, lastName, mobileNo, apptName, stateId, cityId, countryId, zipCode, address, addressType);	
		addBody(updateAddressPayload);
	}
	@When("User send {string} request for update addUserAddress endpoint")
	public void userSendRequestForUpdateAddUserAddressEndpoint(String string) {
		Response response = addReqType("PUT",EndPoints1.UPDATEADDRESS);
		TC001_LoginStep.globalData.setResponse(response);
	}

	@Then("User verify the update address response message matches {string}")
	public void userVerifyTheUpdateAddressResponseMessageMatches(String string) {
		Update_Output_Pojo as = TC001_LoginStep.globalData.getResponse().as(Update_Output_Pojo.class);
		String actMessage = as.getMessage();
		

	}

	@Given("User add Headers and Bearer authorization for accessing Get address endpoints")
	public void userAddHeadersAndBearerAuthorizationForAccessingGetAddressEndpoints() {
		List<Header> lstHeader = new ArrayList<>();
		Header h1 = new Header("accept", "application/json");
		Header h2 = new Header("Authorization", "Bearer " + TC001_LoginStep.globalData);
		lstHeader.add(h1);
		lstHeader.add(h2);
		Headers headers = new Headers(lstHeader);
		addHeaders(headers);
	}
	@When("User Send {string} request for GetUserAddress endpoint")
	public void userSendRequestForGetUserAddressEndpoint(String string) {
		Response response = addReqType("GET",EndPoints1.GETUSERADDRESS);
		TC001_LoginStep.globalData.setResponse(response);

	}

	@Then("User verify the GetUserAddress response message matches {string}")
	public void userVerifyTheGetUserAddressResponseMessageMatches(String string) {
		

	}


	@When("User add request body for address id")
	public void userAddRequestBodyForAddressId() {
		
	}
	@When("User Send {string} request for DeleteAddress endpoint")
	public void userSendRequestForDeleteAddressEndpoint(String string) {

	}

	@Then("User verify the DeleteAddress response message matches {string}")
	public void userVerifyTheDeleteAddressResponseMessageMatches(String string) {

	}













}
