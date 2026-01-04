package com.omrbranch.payload.address;

import com.omrbranch.address.AddUserAddress_Input_Pojo;
import com.omrbranch.address.CityList_Input_Pojo;
import com.omrbranch.address.Delete_Input_Pojo;
import com.omrbranch.address.Update_Input_Pojo;

public class AddressPayLoad {
	public CityList_Input_Pojo addCityPayload(String stateIdText) {
		CityList_Input_Pojo cityList = new CityList_Input_Pojo(stateIdText);
		return cityList;

	}

	public AddUserAddress_Input_Pojo addAddressPayload(String firstName, String lastName, String mobileNo,
			String apptName, String stateId, String cityId, String countryId, String zipCode, String address,
			String addressType) {
		AddUserAddress_Input_Pojo adduserAddress_Input_Pojo = new AddUserAddress_Input_Pojo(firstName, lastName,
				mobileNo, apptName, Integer.parseInt(stateId), Integer.parseInt(cityId), Integer.parseInt(countryId), zipCode, address, addressType);
		return adduserAddress_Input_Pojo;
	}

	public Update_Input_Pojo updateAddressPayload(String addressId, String firstName, String lastName,
			String mobileNo, String apptName, String stateId, String cityId, String countryId, String zipCode, String address,
			String addressType) {
		Update_Input_Pojo updateuserAddress_Input_Pojo = new Update_Input_Pojo(addressId, firstName, lastName,
				mobileNo, apptName, Integer.parseInt(stateId) , Integer.parseInt(cityId), Integer.parseInt(countryId), zipCode, address, addressType);
		return updateuserAddress_Input_Pojo;

	}

	public Delete_Input_Pojo deleteAddress(String addressId) {
		Delete_Input_Pojo del=new Delete_Input_Pojo(addressId);
		return del;

	}


}
