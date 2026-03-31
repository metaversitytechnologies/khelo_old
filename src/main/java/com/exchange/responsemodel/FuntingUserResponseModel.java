package com.exchange.responsemodel;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class FuntingUserResponseModel {

	private String userid;
	private int amount;
	private int betCount;
	private String fancyName;
	private String matchName;
}
