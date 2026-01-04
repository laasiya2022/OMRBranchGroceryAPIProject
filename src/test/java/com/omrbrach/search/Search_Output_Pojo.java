package com.omrbrach.search;

import java.util.ArrayList;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Search_Output_Pojo {
	private int status;
	private String message;
	private ArrayList<Search> data;
	private String currency;
}

