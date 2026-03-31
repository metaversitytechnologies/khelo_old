package com.exchange.api.bean;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;

@Entity
@Table(name = "t_marketid_for_rollback")
@Data
public class MarketIdForRollback {

	@Id
	@GeneratedValue
	@Column(name = "id")
	private int id;
	
	@Column(name = "marketid", unique = true)
	private String marketId;
	
	@Column(name = "markettype")
	private String marketType;
	
	@Column(name = "status")
	private String status;
}