package com.exchange.api.repositiry;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.exchange.api.bean.JwtTokenMongo;

@Repository
public interface JwtTokenMongoRepository extends MongoRepository<JwtTokenMongo, String>{

	JwtTokenMongo findByTokenId(String tokenId);

	List<JwtTokenMongo> findByUserid(String userid);

	List<JwtTokenMongo> findBySessionId(String sessionId);

	long deleteByUserid(String userid);

	long deleteBySessionId(String sessionId);

}
