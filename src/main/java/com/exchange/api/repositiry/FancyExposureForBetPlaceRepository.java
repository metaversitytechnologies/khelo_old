package com.exchange.api.repositiry;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.exchange.api.bean.FancyExposureForBetPlace;

@Repository
public interface FancyExposureForBetPlaceRepository extends JpaRepository<FancyExposureForBetPlace, Integer> {

	public List<FancyExposureForBetPlace> findByAdminIdAndFancyId(String id, String marketId);
	
	public List<FancyExposureForBetPlace> findBySubAdminIdAndFancyId(String id, String marketId);
	
	public List<FancyExposureForBetPlace> findBySuperMasterIdAndFancyId(String id, String marketId);
	
	public List<FancyExposureForBetPlace> findByMasterIdAndFancyId(String id, String marketId);
	
	public List<FancyExposureForBetPlace> findByDealerIdAndFancyId(String id, String marketId);
}
