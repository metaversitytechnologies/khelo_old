package com.exchange.api.repositiry;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.exchange.api.bean.EXMatchViewer;

public interface EXMatchViewerRepository extends MongoRepository<EXMatchViewer, String> {

	
	public List<EXMatchViewer> findByMatchId(int matchId);
}
