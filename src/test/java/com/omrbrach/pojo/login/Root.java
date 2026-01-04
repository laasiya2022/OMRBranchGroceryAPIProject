package com.omrbrach.pojo.login;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@lombok.Data
@AllArgsConstructor
@NoArgsConstructor
public class Root {
	private int status;
	private String message;
	private com.omrbrach.pojo.login.Data data;
	private String refer_msg;
	private int cart_count;
	private String role;
}
