package com.exchange.api.bean;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Index;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;

import lombok.Data;

@Data
@Entity
@Table(name = "fancy_exposure_betplace", uniqueConstraints = @UniqueConstraint(columnNames={"userid", "fancyid"}), 
	indexes = {
	@Index(name = "user_fancy_index", columnList = "userid, fancyid"),
	@Index(name = "dealer_fancy_index", columnList = "dealerid, fancyid"),
	@Index(name = "master_fancy_index", columnList = "masterid, fancyid"),
	@Index(name = "supermas_fancy_index", columnList = "supermasterid, fancyid"),
	@Index(name = "subadmin_fancy_index", columnList = "subadminid, fancyid"),
	@Index(name = "admin_index", columnList = "adminid, fancyid"),
	@Index(name = "fancy_index", columnList = "fancyid")
	} )
public class FancyExposureForBetPlace {

	@Id
	@GeneratedValue
	@Column(name = "id")
	private int id;
	
	@Column(name = "libility", columnDefinition = "varchar(2000)")
	private String libility;
	
	@Column(name = "fancyid")
	private String fancyId;
	
	@Column(name = "userid")
	private String userId;
	
	@Column(name = "adminid")
	private String adminId;
	
	@Column(name = "subadminid")
	private String subAdminId;
	
	@Column(name = "supermasterid")
	private String superMasterId;
	
	@Column(name = "masterid")
	private String masterId;
	
	@Column(name = "dealerid")
	private String dealerId;
	
	@Column(name = "adminp")
	private Double adminP;
	
	@Column(name = "subadminp")
	private Double subAdminP;
	
	@Column(name = "supermasterp")
	private Double superMasterP;
	
	@Column(name = "masterp")
	private Double masterP;
	
	@Column(name = "dealerp")
	private Double dealerP;

	@Column(name = "ismongodbupdated")
	private boolean ismongodbupdated;
}
