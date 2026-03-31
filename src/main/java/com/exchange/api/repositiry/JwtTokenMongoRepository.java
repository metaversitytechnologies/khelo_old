package com.exchange.api.repositiry;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.exchange.api.bean.JwtTokenMongo;

@Repository
public interface JwtTokenMongoRepository extends MongoRepository<JwtTokenMongo, String>{

//	JwtTokenMongo
	
	public int removeByToken(String token);
	
	public int removeByUserid(String userid);
	
	public List<JwtTokenMongo> findByToken(String token);

}
