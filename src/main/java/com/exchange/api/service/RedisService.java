package com.exchange.api.service;

import java.util.List;

import javax.annotation.PostConstruct;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.StringRedisSerializer;
import org.springframework.stereotype.Service;

import com.exchange.constants.Constants;

@Service
public class RedisService {

	@PostConstruct
	public void initRedisTemplate() {
		redisTemplate.setKeySerializer(new StringRedisSerializer());
		redisTemplate.setValueSerializer(new StringRedisSerializer());
	}
	
	public void removeEventDeailFromRedis(int eventId, String marketId) {
		redisTemplate.delete(Constants.KALYAN_REDIS_PREFIX + eventId + "_" + marketId+"_bp");
	}
	
	public void removeDataFromRedisInBulk(List<String> keysToDelete) {
		redisTemplate.delete(keysToDelete);
	}
	
	@Autowired
	private RedisTemplate<String, Object> redisTemplate;
}
