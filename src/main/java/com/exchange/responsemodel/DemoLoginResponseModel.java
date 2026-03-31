package com.exchange.responsemodel;

import lombok.Data;

@Data
public class DemoLoginResponseModel {

	private boolean status;
	private String message;
	LoginSuccessREsponseModel data;
}
