package com.exchange.api.service;

import java.sql.SQLException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.exchange.api.bean.EXMatchAbndAndTie;
import com.exchange.api.bean.MarketIdForRollback;
import com.exchange.api.bean.MarketResult;
import com.exchange.api.repositiry.EXMatchAbndAndTieRepository;
import com.exchange.api.repositiry.MarketIdForRollbackRepository;
import com.exchange.api.repositiry.MarketResultRepository;
import com.exchange.requestmodel.MatchAbandonedOrTieRequestModel;

@Service
public class AdminResultService {

	@Transactional(rollbackFor = {SQLException.class, RuntimeException.class, Exception.class})
	public boolean setMatchAbandoned(MatchAbandonedOrTieRequestModel matchAbandoned) {
		MarketIdForRollback marketForRollback = new MarketIdForRollback();
		marketForRollback.setMarketId(matchAbandoned.getMarketId());
		marketForRollback.setMarketType(matchAbandoned.getMarketType());
		marketForRollback.setStatus(matchAbandoned.getStatus());
		MarketResult marketResult = marketResultRepository.findByMarketid(matchAbandoned.getMarketId());
		if (null != marketResult) {
			marketResult.setStatus(false);
			marketResultRepository.save(marketResult);
		}
		
		if (null != marketForRollbackRepository.save(marketForRollback)) {
			return true;
		} 
		return false;
	}
	
	@Transactional(rollbackFor = {SQLException.class, RuntimeException.class, Exception.class})
	public boolean setMarketAbandonedRollback(String marketId, String marketyType) {
		MarketIdForRollback marketForRollback = new MarketIdForRollback();
		marketForRollback.setMarketId(marketId);
		marketForRollback.setMarketType(marketyType);
		marketForRollback.setStatus("ABANDONED_ROLLBACK");
		EXMatchAbndAndTie matchAbandonded  = matchAbandondendRepository.findByMarketid(marketId);
		if (null != matchAbandonded) {
			matchAbandondendRepository.delete(matchAbandonded);
		}
//		MarketResult marketResult = marketResultRepository.findByMarketid(matchAbandoned.getMarketId());
//		marketResult.setStatus(false);
//		marketResultRepository.save(marketResult);
		if (null != marketForRollbackRepository.save(marketForRollback)) {
			return true;
		} 
		return false;
	}
	
	@Transactional(rollbackFor = {SQLException.class, RuntimeException.class, Exception.class})
	public boolean fancyRollback(String fancyId) {
		MarketIdForRollback marketForRollback = new MarketIdForRollback();
		marketForRollback.setMarketId(fancyId);
		marketForRollback.setMarketType("FANCY");
		marketForRollback.setStatus("ROLLBACK");
//		MarketResult marketResult = marketResultRepository.findByMarketid(matchAbandoned.getMarketId());
//		if (null != marketResult) {
//			marketResult.setStatus(false);
//			marketResultRepository.save(marketResult);
//		}
		
		if (null != marketForRollbackRepository.save(marketForRollback)) {
			return true;
		} 
		return false;
	}
	
	@Transactional(rollbackFor = {SQLException.class, RuntimeException.class, Exception.class})
	public boolean fancyAbandondedRollback(String fancyId) {
		MarketIdForRollback marketForRollback = new MarketIdForRollback();
		marketForRollback.setMarketId(fancyId);
		marketForRollback.setMarketType("FANCY");
		marketForRollback.setStatus("ABANDONED_ROLLBACK");
//		MarketResult marketResult = marketResultRepository.findByMarketid(matchAbandoned.getMarketId());
//		if (null != marketResult) {
//			marketResult.setStatus(false);
//			marketResultRepository.save(marketResult);
//		}
		
		if (null != marketForRollbackRepository.save(marketForRollback)) {
			return true;
		} 
		return false;
	}
	
//	@Autowired
//	EXMatchAbndAndTie matchAbandonedOrTie;
//	@Autowired
//	MarketIdForRollback 
	@Autowired 
	MarketIdForRollbackRepository marketForRollbackRepository;
	@Autowired
	MarketResultRepository marketResultRepository;
	@Autowired
	EXMatchAbndAndTieRepository matchAbandondendRepository;
}
