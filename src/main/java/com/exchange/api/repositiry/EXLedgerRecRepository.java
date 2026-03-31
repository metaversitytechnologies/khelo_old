package com.exchange.api.repositiry;

import java.util.ArrayList;

import org.springframework.data.jpa.repository.JpaRepository;

import com.exchange.api.bean.EXLedgerRec;

public interface EXLedgerRecRepository extends JpaRepository<EXLedgerRec, Integer> {

	public ArrayList<EXLedgerRec>  findByUseridAndMarketidAndByUserId(String userId,String marketId,String byUserId);
	 
	long deleteByMarketid(String marketid);
	
}
