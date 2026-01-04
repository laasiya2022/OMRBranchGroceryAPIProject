package com.omrbranch.product;

import com.omrbrach.search.Search_Input_Pojo;

public class ProductPayLoad {
	public Search_Input_Pojo searchPayLoad(String text) {
		Search_Input_Pojo search_Input=new Search_Input_Pojo(text);
		return search_Input;
	}
	
}
