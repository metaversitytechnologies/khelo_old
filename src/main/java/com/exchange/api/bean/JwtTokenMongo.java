package com.exchange.api.bean;

import java.util.Date;

import javax.persistence.Id;

import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;

@Data
@Document(value = "jwt_token")
public class JwtTokenMongo {

	private String userid;
	
	@Id
	@Indexed(unique=true)
	private String token;
	
	private Date loginDate;
}
