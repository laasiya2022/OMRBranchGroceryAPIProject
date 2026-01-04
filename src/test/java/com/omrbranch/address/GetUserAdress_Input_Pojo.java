package com.omrbranch.address;

import java.util.ArrayList;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class GetUserAdress_Input_Pojo {
	 public int status;
	    private String message;
	    private ArrayList<GetUser_Output_Pojo> data;

}
