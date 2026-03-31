package com.exchange.responsemodel;

import java.util.HashMap;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Data;
// SID
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)

public class ResponseAuthApp {

	private Boolean success;
	private String message;
	
	private Boolean status;
	private String msg;
	private String otp;
	private String expires_in_sec;
	
	private String token;
	private HashMap<String, Object> data;

}
