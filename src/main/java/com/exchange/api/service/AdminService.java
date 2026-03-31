package com.exchange.api.service;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.exchange.api.bean.ClientLoginBanner;
import com.exchange.api.bean.EXMatchViewer;
import com.exchange.api.bean.EXUser;
import com.exchange.api.bean.MatchFancy;
import com.exchange.api.bean.UserLiability;
import com.exchange.api.repositiry.ClientLoginBannerRepository;
import com.exchange.api.repositiry.EXMatchFancyRepository;
import com.exchange.api.repositiry.EXMatchViewerRepository;
import com.exchange.api.repositiry.EXUserRepository;
import com.exchange.api.repositiry.LiabilityRepository;
import com.exchange.api.repositiry.UserLiabilityMongoRepository;
import com.exchange.constants.Constants;
import com.exchange.requestmodel.MatchIdRequestModel;
import com.exchange.requestmodel.SetAllFancyMaxBetRequestModel;
import com.exchange.responsemodel.DesktopMobileImageResponseModel;
import com.exchange.responsemodel.ObjectCommonResponseModel;
import com.exchange.responsemodel.UserVisitAndBetCountResponseModel;

@Service
public class AdminService {

	public ResponseEntity<Object> getUserVisitAndBetCountMatchWise(MatchIdRequestModel matchIdRequestModel) {
		ObjectCommonResponseModel responseModel = new ObjectCommonResponseModel();
		responseModel.setStatus(false);
		List<EXMatchViewer> matchViewerList = matchViewerRepository.findByMatchId(matchIdRequestModel.getMatchId());
		
		Map<String, UserVisitAndBetCountResponseModel> userDetailMap = new HashMap<>();
		for (EXMatchViewer matchViewer : matchViewerList) {
			if (userDetailMap.containsKey(matchViewer.getSubAdminId())) {
				userDetailMap.get(matchViewer.getSubAdminId()).setUserVisit(
						userDetailMap.get(matchViewer.getSubAdminId()).getUserVisit() + 1);
			} else {
				userDetailMap.put(matchViewer.getSubAdminId(), new UserVisitAndBetCountResponseModel("", 1, 0));
				
			}
		}
		
//		List<UserLiabilityMongo> libilityList = liabilityRepositoryMongo.findByMatchidAndIsactive(matchIdRequestModel.getMatchId(), true);
//		for (UserLiabilityMongo libMongo : libilityList) {
//			if (userDetailMap.containsKey(libMongo.getSubadminid())) {
//				userDetailMap.get(libMongo.getSubadminid()).setUserPlacedBet(
//						userDetailMap.get(libMongo.getSubadminid()).getUserPlacedBet() + 1);;
//			} else {
//				userDetailMap.put(libMongo.getSubadminid(), new UserVisitAndBetCountResponseModel("", 1, 1));
//			}
//		}
		
		
//		List<UserLiability> libilityList = libilityRespository.findByMatchidAndIsactive(matchIdRequestModel.getMatchId(), true);
		List<UserLiability> libilityList = libilityRespository.findByMatchidGroupByUserid(matchIdRequestModel.getMatchId());
		
		for (UserLiability libMongo : libilityList) {
			if (userDetailMap.containsKey(libMongo.getSubadminid())) {
				userDetailMap.get(libMongo.getSubadminid()).setUserPlacedBet(
						userDetailMap.get(libMongo.getSubadminid()).getUserPlacedBet() + 1);;
			} else {
				userDetailMap.put(libMongo.getSubadminid(), new UserVisitAndBetCountResponseModel("", 1, 1));
			}
		}
		
		
		List<String> subAdminIds = new ArrayList<>(userDetailMap.keySet());
		List<EXUser> userList = useRepository.findAllByUsertypeAndSubadminidIn(5, subAdminIds);
		for (EXUser user : userList) {
			if (userDetailMap.containsKey(user.getId() + "")) {
				userDetailMap.get(user.getId() + "").setSubAdmin(user.getUserid());
			}
		}
		responseModel.setStatus(true);
		responseModel.setData(userDetailMap.values());
		return ResponseEntity.ok(responseModel);
	}
	
	public String uploadUserBanner(MultipartFile logo, String logoType) {
		ObjectCommonResponseModel responseModel = new ObjectCommonResponseModel();
		try {
			//TODO this code might not in use, delete in future
//			String fileSavePath = Constants.LOGO_IMAGE_PATH;
//			File file = new File(fileSavePath);
//			if (!file.exists()) file.mkdir(); 
			
//			String uploadFileName = UUID.randomUUID().toString().replace("-", "") + 
//					StringUtils.cleanPath(logo.getOriginalFilename()).substring(StringUtils.cleanPath(logo.getOriginalFilename()).lastIndexOf("."));
			String uploadFileName = fileStorageS3.saveFileToS3Bucket(logo, logoType);
			if (null == uploadFileName || uploadFileName.length() == 0) {
				responseModel.setMessage("Unable To Save Image");
				return "";
			} else return "";
			//FileUploadUtil.saveFile(fileSavePath, uploadFileName, logo);
			
			
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "";
	}
	
	public DesktopMobileImageResponseModel getClinetBanner() {
		DesktopMobileImageResponseModel model = new DesktopMobileImageResponseModel();
		List<ClientLoginBanner> clientBanner = clientLoginBannerRepository.findAll();
		if (null == clientBanner) return model;
		for (ClientLoginBanner clientBan : clientBanner) {
			if ("CLIENT_BANNER_DESKTOP".equals(clientBan.getImagetype())) {
				model.setDesktop(clientBan.getImagepath());
			} else if ("CLIENT_BANNER_MOBILE".equals(clientBan.getImagetype())) {
				model.setMobile(clientBan.getImagepath());
			} 
		}
		
		return model;
	}
	
	public ResponseEntity<Object> setAllFancyMaxBetAmount(SetAllFancyMaxBetRequestModel setFancyBetAmount) {
		ObjectCommonResponseModel responseModel = new ObjectCommonResponseModel();
		responseModel.setStatus(false);
		if (matchFancyRepository.updateFancyMaxBet(setFancyBetAmount.getMatchId(), setFancyBetAmount.getBetAmount(), "F2") > 0) {
			List<MatchFancy> fancyList = matchFancyRepository.findByEventidAndOddstypeAndIsActiveAndMtype(setFancyBetAmount.getMatchId(), "F2", true, "player");
			List<String> keysToDelete = new ArrayList<>();
			for (MatchFancy singleFancy : fancyList) {
				keysToDelete.add(Constants.KALYAN_REDIS_PREFIX + setFancyBetAmount.getMatchId()+"_"+singleFancy.getFancyid()+"_bp");
			}
			redisService.removeDataFromRedisInBulk(keysToDelete);
			responseModel.setStatus(true);
			responseModel.setMessage("Max Bet Updated");
			return ResponseEntity.ok(responseModel);
		}
		responseModel.setMessage("Max Bet Not Updated");
		return new ResponseEntity<Object>(responseModel, HttpStatus.BAD_REQUEST);
	}
	
	@Autowired
	RedisService redisService;
	@Autowired
	ClientLoginBannerRepository clientLoginBannerRepository;
	@Autowired
	FileStorageService fileStorageS3;
	@Autowired
	UserLiabilityMongoRepository liabilityRepositoryMongo;
	@Autowired
	EXMatchViewerRepository matchViewerRepository;
	@Autowired
	EXUserRepository useRepository;
	@Autowired
	LiabilityRepository libilityRespository;
	@Autowired
	EXMatchFancyRepository matchFancyRepository;
}
