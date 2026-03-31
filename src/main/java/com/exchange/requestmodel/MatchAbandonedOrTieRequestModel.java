package com.exchange.requestmodel;

import javax.validation.constraints.NotNull;

import lombok.Data;

@Data
public class MatchAbandonedOrTieRequestModel {

	@NotNull
	private String marketId;
	private String marketType;
	private String status;
}
