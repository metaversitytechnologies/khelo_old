package com.exchange.api.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.exchange.api.bean.EXUser;
import com.exchange.api.bean.FancyExposureForBetPlace;
import com.exchange.api.repositiry.FancyExposureForBetPlaceRepository;
import com.exchange.constants.RouteConstants;
import com.exchange.requestmodel.WinnerPnlRequestModel;
import com.exchange.responsemodel.WinnerPnlResponseModel;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

@ControllerAdvice
@RestController
@RequestMapping("/api")
public class CommonController {

	
	
	@Autowired
	HttpServletRequest request;
	
	@PostMapping(value = RouteConstants.WINNER_PNL_FOR_ADMINS)
	public ResponseEntity<Object> getActiveDiamondCasinoList(@RequestBody @Valid WinnerPnlRequestModel winnerRequset) {
		
		HttpSession session = request.getSession(true);
		EXUser usersession = (EXUser) session.getAttribute("user");
		Map<String, Double> resultMap = new HashMap<>();
		WinnerPnlResponseModel response = new WinnerPnlResponseModel();
		if(usersession!=null) {
			
			List<FancyExposureForBetPlace> winnerBetList = null;
			if (usersession.getUsertype() == 4) {
				winnerBetList = fancyExposureForBetPlaceRepository.findByAdminIdAndFancyId(usersession.getId() + "", winnerRequset.getMarketId());
			} else if (usersession.getUsertype() == 5) {
				winnerBetList = fancyExposureForBetPlaceRepository.findBySubAdminIdAndFancyId(usersession.getId() + "", winnerRequset.getMarketId());
			} else if (usersession.getUsertype() == 0) {
				winnerBetList = fancyExposureForBetPlaceRepository.findBySuperMasterIdAndFancyId(usersession.getId() + "", winnerRequset.getMarketId());
			} else if (usersession.getUsertype() == 1) {
				winnerBetList = fancyExposureForBetPlaceRepository.findByMasterIdAndFancyId(usersession.getId() + "", winnerRequset.getMarketId());
			} else if (usersession.getUsertype() == 2) {
				winnerBetList = fancyExposureForBetPlaceRepository.findByDealerIdAndFancyId(usersession.getId() + "", winnerRequset.getMarketId());
			} 
			
			if (null != winnerBetList && winnerBetList.size() > 0) {
				for (FancyExposureForBetPlace innerObj : winnerBetList) {
					resultMap = calculatePartnership(usersession.getUsertype(), innerObj, resultMap);
				}
				int counter = 0;
				for (String key : resultMap.keySet()) {
					if (counter == 0) {
						response.setSelection1(Long.parseLong(key));
						response.setPnl1(resultMap.get(key));
					} else if (counter == 1) {
						response.setSelection2(Long.parseLong(key));
						response.setPnl2(resultMap.get(key));
					} else if (counter == 2) {
						response.setSelection3(Long.parseLong(key));
						response.setPnl3(resultMap.get(key));
					} else if (counter == 3) {
						response.setSelection4(Long.parseLong(key));
						response.setPnl4(resultMap.get(key));
					} else if (counter == 4) {
						response.setSelection5(Long.parseLong(key));
						response.setPnl5(resultMap.get(key));
					} else if (counter == 5) {
						response.setSelection6(Long.parseLong(key));
						response.setPnl6(resultMap.get(key));
					} else if (counter == 6) {
						response.setSelection7(Long.parseLong(key));
						response.setPnl7(resultMap.get(key));
					} else if (counter == 7) {
						response.setSelection8(Long.parseLong(key));
						response.setPnl8(resultMap.get(key));
					} else if (counter == 8) {
						response.setSelection9(Long.parseLong(key));
						response.setPnl9(resultMap.get(key));
					} else if (counter == 9) {
						response.setSelection10(Long.parseLong(key));
						response.setPnl10(resultMap.get(key));
					} else if (counter == 10) {
						response.setSelection11(Long.parseLong(key));
						response.setPnl11(resultMap.get(key));
					} else if (counter == 11) {
						response.setSelection12(Long.parseLong(key));
						response.setPnl12(resultMap.get(key));
					} else if (counter == 12) {
						response.setSelection13(Long.parseLong(key));
						response.setPnl13(resultMap.get(key));
					} else if (counter == 13) {
						response.setSelection14(Long.parseLong(key));
						response.setPnl14(resultMap.get(key));
					} else if (counter == 14) {
						response.setSelection15(Long.parseLong(key));
						response.setPnl15(resultMap.get(key));
					} else if (counter == 15) {
						response.setSelection16(Long.parseLong(key));
						response.setPnl16(resultMap.get(key));
					} 
					counter++;
				}
				
			}
			
			
		}
		
		
		response.setMarketid(winnerRequset.getMarketId());
		return new ResponseEntity<Object>(new ArrayList<WinnerPnlResponseModel>() {{add(response);}}, HttpStatus.OK);
		
	}
	
	private Map<String, Double> calculatePartnership(int usertype, FancyExposureForBetPlace exposure, Map<String, Double> resultMap) {
		
		Map<String, Double> hashMap = gson.fromJson(exposure.getLibility(), new TypeToken<HashMap<String, Double>>(){}.getType());
		for (String key : hashMap.keySet()) {
			if (4 == usertype) {
				resultMap.put(key, resultMap.getOrDefault(key, 0d) + exposure.getAdminP() * hashMap.get(key) * 0.01);
			} else if (5 == usertype) {
				resultMap.put(key, resultMap.getOrDefault(key, 0d) + exposure.getSubAdminP() * hashMap.get(key) * 0.01);
			} else if (0 == usertype) {
				resultMap.put(key, resultMap.getOrDefault(key, 0d) + exposure.getSuperMasterP() * hashMap.get(key) * 0.01);
			} else if (1 == usertype) {
				resultMap.put(key, resultMap.getOrDefault(key, 0d) + exposure.getMasterP() * hashMap.get(key) * 0.01);
			} else if (2 == usertype) {
				resultMap.put(key, resultMap.getOrDefault(key, 0d) + exposure.getDealerP() * hashMap.get(key) * 0.01);
			} 
		}
		return resultMap;
	}
	
	@Autowired
	FancyExposureForBetPlaceRepository fancyExposureForBetPlaceRepository;
	Gson gson = new Gson();
	

}
