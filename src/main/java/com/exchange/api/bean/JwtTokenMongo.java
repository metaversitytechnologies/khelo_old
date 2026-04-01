package com.exchange.api.bean;

import java.util.Date;

import org.springframework.data.annotation.Id;

import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;

@Data
@Document(value = "jwt_token")
public class JwtTokenMongo {

	private String userid;
	private String sessionId;
	private String token;

	@Id
	@Indexed(unique=true)
	private String tokenId;

	private String tokenHash;
	private String userAgentHash;
	private Date createdAt;
	private Date expiresAt;
	private boolean revoked;
	private String replacedByTokenId;
}
