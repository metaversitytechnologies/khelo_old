package com.exchange.api.bean;

import java.util.Date;

import lombok.Data;

@Data
public class EventProjection {

	
	private Integer eventid;

	private String eventname;
	
	private Date matchstartdate;
	
	private String openDate;
}
