package com.exchange.requestmodel;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)

public class RequestVerifyOtp {

	private String userId;
	private String user_name;
	private String password;
	private String otp;
	
	private String appToken;

}
