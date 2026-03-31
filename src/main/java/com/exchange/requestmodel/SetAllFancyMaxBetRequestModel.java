package com.exchange.requestmodel;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;

import lombok.Data;

@Data
public class SetAllFancyMaxBetRequestModel {

	@NotNull
	private String fancyType;
	@NotNull
	@Min(10000)
	private Integer betAmount;
	@NotNull
	private Integer matchId;
}
