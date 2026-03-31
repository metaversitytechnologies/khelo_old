package com.exchange.responsemodel;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UserVisitAndBetCountResponseModel {

	private String subAdmin;
	private int userVisit;
	private int userPlacedBet;
//	private Integer totalBet;
//	private Double pnl;
}
