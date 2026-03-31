package com.exchange.api.repositiry;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.exchange.api.bean.EXMatchAbndAndTie;

@Repository
public interface EXMatchAbndAndTieRepository extends JpaRepository<EXMatchAbndAndTie, Integer> {

	public EXMatchAbndAndTie findByMarketid(String marketid);
	
	public EXMatchAbndAndTie findByMatchid(Integer matchid);
	
	long deleteByMarketid(String deleteid);
	
	@Query(value = "SELECT * FROM t_matchabondendtie WHERE sportid = 4 ORDER BY id DESC LIMIT 20", nativeQuery = true)
    List<EXMatchAbndAndTie> findLast100AbondedResultCricket();
}
