package com.exchange.requestmodel;

import javax.validation.constraints.NotNull;

import lombok.Data;

@Data
public class FirstLoginChangePassReqBody {

	@NotNull
	private String currentpassword;
	
	@NotNull
	private String confirmpasswrod;
}
