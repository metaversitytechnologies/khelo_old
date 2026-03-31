package com.exchange.api.bean;

import java.io.Serializable;

import javax.persistence.*;

@Entity
@Table(name = "casino_table")
public class EXCasino implements Serializable {

    /**
	 * 
	 */
	private static final long serialVersionUID = 722193937583990256L;

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String image;

    @Column(name = "isactive")
    private Boolean isActive;

    @Column(name = "islive")
    private Boolean isLive;

    private String name;

    @Column(name = "sportid")
    private Integer sportId;

    @Column(name = "tableid")
    private String tableId;

    // Getters and Setters

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }

    public Boolean getIsLive() {
        return isLive;
    }

    public void setIsLive(Boolean isLive) {
        this.isLive = isLive;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getSportId() {
        return sportId;
    }

    public void setSportId(Integer sportId) {
        this.sportId = sportId;
    }

    public String getTableId() {
        return tableId;
    }

    public void setTableId(String tableId) {
        this.tableId = tableId;
    }
}
