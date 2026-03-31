package com.exchange.requestmodel;

import javax.validation.constraints.NotNull;

import lombok.Data;

@Data
public class MatchIdRequestModel {

	@NotNull
	private Integer matchId;
	
	private int userType;
	
	private String userId;
}
