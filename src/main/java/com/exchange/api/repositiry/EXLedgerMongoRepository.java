package com.exchange.api.repositiry;

import java.util.ArrayList;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.exchange.api.bean.EXChipDetailMongo;
import com.exchange.api.bean.EXLedgerMongo;


public interface EXLedgerMongoRepository extends MongoRepository<EXLedgerMongo, String> {

	ArrayList<EXLedgerMongo>  findByparentid(Integer parent);
}
