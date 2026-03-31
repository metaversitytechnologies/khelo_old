package com.exchange.api.repositiry;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.exchange.api.bean.MatchFancy;

public interface EXMatchFancyRepository extends JpaRepository<MatchFancy, Integer> {
	
	public List<MatchFancy> findByEventidAndIsActive(int eventid, boolean isActive);
	
	public List<MatchFancy> findByMtypeAndIsActive(String fancyType, boolean isActive);

	
	@Transactional
	@Modifying
	@Query(value = "update t_matchfancy set maxbet = :maxbet where eventid = :eventId and oddstype = :oddstype and isactive = true and mtype = 'player'", nativeQuery = true)
	public int updateFancyMaxBet(@Param("eventId") int eventId, @Param("maxbet") int maxbet, @Param("oddstype") String oddstype);
	
	public List<MatchFancy> findByEventidAndOddstypeAndIsActiveAndMtype(int eventid, String oddstype, boolean isactive, String mtype);
}
