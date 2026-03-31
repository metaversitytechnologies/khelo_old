package com.exchange.api.repositiry;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.exchange.api.bean.ClientLoginBanner;

@Repository
public interface ClientLoginBannerRepository extends MongoRepository<ClientLoginBanner, String> {

	public ClientLoginBanner findByImagetype(String imageType);
	
	public List<ClientLoginBanner> findAll();
}
