package com.exchange.api.bean;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.mapping.Document;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Data;

@Data
@Document(collection = "event_viewer_new")
@CompoundIndex(def = "{'matchId': 1, 'userId': 1}", name = "evv_unique_matchId_userId", unique = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class EXMatchViewer {

	@Id
	public String id;

	private Integer matchId;
	
	private String appName;
	
	private String userId;
	
	private int sportId;
	private String matchName;
	private String deviceName;
	private String subAdminId;
	private Double netpnl;
	
	
	
	
	
}
