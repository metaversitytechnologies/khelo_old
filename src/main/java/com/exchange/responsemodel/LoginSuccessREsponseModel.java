package com.exchange.responsemodel;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LoginSuccessREsponseModel {

	private String userId;
	private String userName;
	private String passwordType;
	private String token;
	private Boolean demoUser;
	private String scoreUrl;
	private String liveTvUrl;
}