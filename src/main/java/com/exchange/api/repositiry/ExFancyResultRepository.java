package com.exchange.api.repositiry;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.exchange.api.bean.ExFancyResult;


@Repository
public interface ExFancyResultRepository extends JpaRepository<ExFancyResult, Integer> {

	 @Query(value = "SELECT * FROM t_fancyresult WHERE resultstatus = 'COMPLETED' ORDER BY id DESC LIMIT 100", nativeQuery = true)
	    List<ExFancyResult> findLast50CompletedResults();
	 
//	 @Query(value = "SELECT * FROM t_fancyresult WHERE resultstatus = 'COMPLETED' ORDER BY id DESC LIMIT 100", nativeQuery = true)
//	    List<ExFancyResult> findLast100CompletedResults();
	 
	 @Query(value = "SELECT * FROM t_fancyresult WHERE resultstatus = 'COMPLETED' ORDER BY id DESC LIMIT 500", nativeQuery = true)
	    List<ExFancyResult> findLast100CompletedResults();
}