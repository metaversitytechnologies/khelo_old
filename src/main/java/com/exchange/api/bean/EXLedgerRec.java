package com.exchange.api.bean;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Data;

@Data
@Entity
@Table(name = "t_ledger_rec")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class EXLedgerRec {


	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	Integer id;
	
	@Column(name = "marketid")
	private String marketid;


	@Column(name = "userid")
	private String userid;
	
	@Column(name = "byuserid")
	private String byUserId;
	

}
