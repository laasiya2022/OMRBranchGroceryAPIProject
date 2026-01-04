package com.omrbranch.globaldata;

import io.restassured.response.Response;
import lombok.Data;
import lombok.Getter;

@Data
public class GlobalData {
	private Response response;
	private String logToken;
	private String stateIdText;
	private String cityIdNumber;
	private String address;
	private int  address_id;
	private int stateId ;
	private int statuscode;
	
	private int  cityIdNum;

}
