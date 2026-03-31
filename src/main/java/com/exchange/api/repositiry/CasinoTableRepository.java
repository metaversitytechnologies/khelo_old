package com.exchange.api.repositiry;

import java.util.ArrayList;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.exchange.api.bean.CasinoTable;

@Repository
public interface CasinoTableRepository  extends JpaRepository<CasinoTable,Integer>  {

	 
	ArrayList<CasinoTable> findByIsActiveAndIsLive(Boolean b, Boolean isLive);
}
