package com.exchange.api.bean;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Index;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name = "casino_table", 
		indexes = {
		@Index(name = "isactive_index", columnList = "isactive"),
		@Index(name = "tableid_sportid_index", columnList = "tableid, sportid")
		})
public class CasinoTable {

	@Id
	@GeneratedValue
	@Column(name = "id")
	private int id;
	
	@Column(name = "name", unique = true)
	private String name;
	
	@Column(name = "image")
	private String image;
	
	@Column(name = "islive")
	private boolean isLive;
	
	@Column(name = "isactive")
	private boolean isActive;
	
	@Column(name = "tableid")
	private String tableId;
	
	@Column(name = "sportid")
	private Integer sportId = 0;
	
	@Column(name = "isbetlock")
	private boolean isBetLock;
	
	@Column(name = "marketid")
	private String marketId;
	
	@Column(name = "tablename")
	private String tablename;
}
