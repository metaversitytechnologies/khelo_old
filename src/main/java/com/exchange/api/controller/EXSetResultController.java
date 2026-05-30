package com.exchange.api.controller;

import java.text.DecimalFormat;
import java.util.HashMap;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;
import java.util.concurrent.ExecutionException;

import javax.servlet.http.HttpServletRequest;
import javax.transaction.Transactional;
import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.exchange.api.bean.EXRsFancyResult;
import com.exchange.api.bean.EXUser;
import com.exchange.api.bean.Event;
import com.exchange.api.bean.ExFancyResult;
import com.exchange.api.bean.ExMatchOddsBet;
import com.exchange.api.bean.Market;
import com.exchange.api.bean.MarketResult;
import com.exchange.api.bean.MatchFancy;
import com.exchange.api.bean.ResponseBean;
import com.exchange.api.bean.UserLiability;
import com.exchange.api.dao.EXNativeQueryDao;
import com.exchange.api.dao.ExMatchOddsBetDao;
import com.exchange.api.repositiry.AppChargeRepo;
import com.exchange.api.repositiry.BetRepository;
import com.exchange.api.repositiry.EXFancyResultCronRepository;
import com.exchange.api.repositiry.EXFancyRollBackDetailRepository;
import com.exchange.api.repositiry.EXMatchAbndAndTieRepository;
import com.exchange.api.repositiry.EXRsFancyResultRepository;
import com.exchange.api.repositiry.EXUserRepository;
import com.exchange.api.repositiry.EventRepository;
import com.exchange.api.repositiry.FancyRepository;
import com.exchange.api.repositiry.FancyResultRepository;
import com.exchange.api.repositiry.LiabilityRepository;
import com.exchange.api.repositiry.MarketRepository;
import com.exchange.api.repositiry.MarketResultRepository;
import com.exchange.api.repositiry.SelectionIdRepository;
import com.exchange.api.service.AdminResultService;
import com.exchange.config.EXSetResultService;
import com.exchange.util.EXConstants;
import com.exchange.util.EXDateUtil;

@RestController
@RequestMapping("/api")
public class EXSetResultController {

	@Autowired
    private EXSetResultService matchresultservice;
	
	
	
	
	
	@Autowired EXbetController btcont;
	
	@Autowired FancyResultRepository fancyResultRepository;
	
	@Autowired MarketResultRepository marketResultRepository;
	
	@Autowired BetRepository betRepository;
	
	@Autowired
	LiabilityRepository liabilityRepository;
	
	@Autowired
	HttpServletRequest request;
	
	@Autowired
	ExMatchOddsBetDao betlistDao;
	
	@Autowired
	EXUserRepository userRepo;
	
	@Autowired
	AppChargeRepo appchargeRepo;
	
	@Autowired
	FancyRepository matchfancyRepo;
	
	@Autowired
	LiabilityRepository userLibRepo;
	
	@Autowired
	EXMatchAbndAndTieRepository matchabndtieRepo;

	@Autowired
	EXFancyResultCronRepository fancyResultCron;
	 
	
	@Autowired
	FancyResultRepository fancyresultRepository;
	
	@Autowired
	FancyRepository fancyRepository;

	@Autowired
	MarketRepository eventMarketRepository;
	
	@Autowired
	EventRepository seriesEventRepository;

	@Autowired
	SelectionIdRepository selectionIdRepository;
	

	@Autowired
	EXRsFancyResultRepository rsFancyResultRepo;
	
	@Autowired
	EXFancyRollBackDetailRepository fanncyRollbackDetailRepo;
	
	
	@Autowired
	EXNativeQueryDao nativeQueryDao;

	EXDateUtil dtUtil = new EXDateUtil();
	Calendar calendar = new GregorianCalendar();
	TimeZone timeZone = calendar.getTimeZone();
	    
	    @RequestMapping(value = "/setMarketResult", method = RequestMethod.POST ,consumes="application/json")
	    public  ResponseEntity<Object> setMarketResult(@Valid @RequestBody MarketResult result) throws Exception
	    {
	    	ResponseBean responseBean = new ResponseBean();

			EXUser usersession = com.exchange.security.AuthContext.getCurrentUser();
				
			Market mkt1 = eventMarketRepository.findBymarketid(result.getMarketid());
			if(mkt1.getMarketname().equalsIgnoreCase(EXConstants.Bookmaker) || mkt1.getMarketname().equalsIgnoreCase(EXConstants.MatchOdds)) {
			/*	ArrayList<MatchFancy>  list = matchfancyRepo.findByEventidAndIsActiveAndStatusAndIssuspendedByAdmin(result.getMatchid(), true, "OPEN",false);
		    	if(list.size()>0){
		    		responseBean.setType("error");
		    		responseBean.setMessage("Please set All Fancy Result Before Match Result");
		    		responseBean.setTitle("Oops...");
		    		return new ResponseEntity<Object>(responseBean,HttpStatus.BAD_REQUEST);
		    	}else{
		    		
		    		responseBean =	setResult(result);
		    	}*/
				
				responseBean =	setResult(result);
			}else {
				responseBean =  setResult(result);
			}
	    
	    	return new ResponseEntity<Object>(responseBean,HttpStatus.OK);
			

	    }
	    
	    public ResponseBean setResult( MarketResult result) {

	    	Integer sportId =0;
	    	ResponseBean responseBean = new ResponseBean();
    		
			MarketResult resultbean =null;
	    	Market market = null;
	    	Event event =null;
	    	
	    	resultbean =marketResultRepository.findByMarketid(result.getMarketid());
	    	if(resultbean == null) {


	    		market = eventMarketRepository.findBymarketid(result.getMarketid());
	    		sportId = market.getSportid();
	    		SimpleDateFormat dateFormater = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	    		result.setDate(new Date());
	    		result.setStatus(true);
	    		result.setIsResult(true);
	    		result.setType("Result");
	    		result.setResultStatusCron(false);
	    		result.setMarkettype(result.getMarketname());
	    		
	    		market.setStatus(false);
	    		market.setIsactive(false);
	    		market.setIsResult(true);
	    		market.setUpdatedon(dtUtil.convTimeZone2(dateFormater.format(new Date()), timeZone.getID(), "GMT"));
	    			
	    		
	    		ArrayList<Market> mkt = eventMarketRepository.findByEventidAndStatus(result.getMatchid(),true);
	    		
	    		if(mkt.size() == 1) {
	    			
		    			event = seriesEventRepository.findByeventid(result.getMatchid());
		    			event.setStatus(false);
	    				seriesEventRepository.save(event);
		    			marketResultRepository.save(result);
			    		eventMarketRepository.save(market);	
		    			
	    		}
	    	else {
    		
	    		marketResultRepository.save(result);
	    		eventMarketRepository.save(market);	
	    		
    		}
	    		
	   }


	    	responseBean.setType("success");
	    	responseBean.setMessage("Result set successfully");
	    	responseBean.setTitle("success");
	    	return responseBean;


	    }
	    
	   
	    
	    @RequestMapping(value = "/setFancyResult", method = RequestMethod.POST ,consumes="application/json")
	    public  ResponseEntity<Object> setFancyResult(@RequestBody String rawBody) throws Exception 
	    {
			ResponseBean responseBean = new ResponseBean();
			SimpleDateFormat dateFormater = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
			HttpHeaders headers = new HttpHeaders();

			com.fasterxml.jackson.databind.ObjectMapper mapper = new com.fasterxml.jackson.databind.ObjectMapper();
			ExFancyResult result;
			try {
				HashMap<String, Object> body = parseAndDecryptPayload(rawBody);
				result = mapper.convertValue(body, ExFancyResult.class);
			} catch (Exception e) {
				result = mapper.readValue(rawBody, ExFancyResult.class);
			}
		 
			
			EXUser usersession =com.exchange.security.AuthContext.getCurrentUser();
			
	    
	  if(usersession!=null) {
		  if(result.getResult()!= -1) {
	    		
		    	
	    		 MatchFancy fancy = fancyRepository.findByFancyidAndEventid(result.getFancyid(), result.getMatchid());
					if(fancy!=null) {
						
						 fancy.setStatus("CLOSE");
						 fancy.setIsActive(false);
						 fancyRepository.save(fancy);
						
						 ExFancyResult fresult	  = fancyresultRepository.findByfancyid(result.getFancyid());
						if(fresult ==null) {
							 result.setCreatedon(dtUtil.convTimeZone2(dateFormater.format(new Date()), timeZone.getID(), "GMT"));
							 result.setResultStatusCron(false);
							 result.setResultdeclareby(usersession.getUserid());
							 result.setIsprofitlossclear(false);
							 result.setFancytype(fancy.getOddstype());
							 fancyresultRepository.save(result);
						}
								responseBean.setType("success");
					    		responseBean.setMessage("Result set successfully");
					    		responseBean.setTitle("success");
					}
				 
	    		   
	    	}else {
	    		responseBean.setType("error");
	    		responseBean.setMessage("please enter Correct result");
	    		responseBean.setTitle("Oops...");
	    		return new ResponseEntity<Object>(responseBean,HttpStatus.BAD_REQUEST);
	    	}
	  }else {
  		responseBean.setType("error");
  		responseBean.setMessage("please login again");
  		responseBean.setTitle("Oops...");
  		return new ResponseEntity<Object>(responseBean,HttpStatus.BAD_REQUEST);
  	}
	    	
	    	
	    	return new ResponseEntity<Object>(responseBean,HttpStatus.OK);
	    	
	    	
	    } 
	    
	    
	    @Transactional
	    @PostMapping(value = "/setFancyReslultByApi", consumes = "application/json")
	    public ResponseEntity<ResponseBean> setFancyResultByApi(@RequestBody ExFancyResult result) {
	        ResponseBean responseBean = new ResponseBean();
	        SimpleDateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
	        
	        try {
	            EXUser userSession = com.exchange.security.AuthContext.getCurrentUser();
	            if (userSession == null) {
	                return buildErrorResponse("Please login to continue..");
	            }
	            
//	            EXRsFancyResult resultData = rsFancyResultRepo.findByFancyIdAndMatchidAndIsresultset(
//	                    result.getFancyid(), result.getMatchid(), false);
//	            if (resultData == null) {
//	                return buildErrorResponse("Invalid fancy result data.");
//	            }
	            
	            MatchFancy fancy = fancyRepository.findByFancyidAndEventid(result.getFancyid(), result.getMatchid());
	            if (fancy == null) {
	                return buildErrorResponse("Invalid match fancy data.");
	            }
	            
	            populateResultDetails(result, userSession, fancy, dateFormatter);
	            
	            fancyRepository.save(fancy);
	            fancyResultRepository.save(result);
//	            rsFancyResultRepo.save(resultData);
	            
	            if (fancy.getStatus().equalsIgnoreCase(EXConstants.fancySuspend)) {
	                return buildErrorResponse("Result cannot be set for this fancy.");
	            }
	            
	            return buildSuccessResponse("Result set successfully");
	        } catch (Exception e) {
	           // logger.error("Error setting fancy result: ", e);
	        	e.printStackTrace();
	            return buildErrorResponse("An error occurred while setting the result. Please try again.");
	        }
	    }
	    
	    private void populateResultDetails(ExFancyResult result, EXUser userSession, MatchFancy fancy, 
	                                       SimpleDateFormat dateFormatter) {
	        result.setCreatedon(dtUtil.convTimeZone2(dateFormatter.format(new Date()), timeZone.getID(), "GMT"));
	        result.setResultStatusCron(false);
	        result.setResultdeclareby(userSession.getUserid());
	        result.setGroupid(String.valueOf(result.getMatchid()));
	        result.setSportid(4);
	        result.setSportname("Cricket");
	        result.setSeriesid(0);
	        result.setMatchname(fancy.getMatchname());
	        result.setFancyname(fancy.getName());
	        result.setIsprofitlossclear(false);
	        result.setResult(Integer.parseInt(fancy.getResult()));
	        result.setFancytype("F2");
	        
//	        result.setFancyid(fancy.getFancyid());
	        
//	        if (fancy.getOddstype().equalsIgnoreCase(EXConstants.Fancy3Market)) {
//	            updateFancyStatus(result, fancy, resultData, 1, 0);
//	        } else if (fancy.getOddstype().equalsIgnoreCase(EXConstants.OddEvenMarket)) {
//	            updateFancyStatus(result, fancy, resultData, 1, 2);
//	        } else if (fancy.getOddstype().equalsIgnoreCase(EXConstants.Fancy2Market)) {
//	            updateFancyStatus(result, fancy, resultData, Integer.parseInt(resultData.getResult()), 2);
//	        } else {
//	            fancy.setStatus("CLOSE");
//	            fancy.setIsActive(false);
//	        }
	        fancy.setStatus("CLOSE");
	        fancy.setIsActive(false);
	    }
	    
	    private void updateFancyStatus(ExFancyResult result, MatchFancy fancy, EXRsFancyResult resultData, 
	                                   int backValue, int layValue) {
	        if (resultData.getResult().equalsIgnoreCase(EXConstants.Back)) {
	            result.setResult(backValue);
	        } else if (resultData.getResult().equalsIgnoreCase(EXConstants.Lay)) {
	            result.setResult(layValue);
	        } else {
	            fancy.setStatus(EXConstants.fancySuspend);
	        }
	        fancy.setStatus("CLOSE");
	        fancy.setIsActive(false);
	    }
	    
	    private ResponseEntity<ResponseBean> buildErrorResponse(String message) {
	        ResponseBean responseBean = new ResponseBean();
	        responseBean.setType("error");
	        responseBean.setMessage(message);
	        responseBean.setTitle("Oops...");
	        return new ResponseEntity<>(responseBean, HttpStatus.BAD_REQUEST);
	    }
	    
	    private ResponseEntity<ResponseBean> buildSuccessResponse(String message) {
	        ResponseBean responseBean = new ResponseBean();
	        responseBean.setType("success");
	        responseBean.setMessage(message);
	        responseBean.setTitle("Success");
	        return new ResponseEntity<>(responseBean, HttpStatus.OK);}
			
			
	    	
	    	
	    	
	    	
	   
	    

@RequestMapping(value = "/rollbackFancy", method = RequestMethod.POST, consumes = "application/json")
	    public ResponseEntity<Object> rollbackFancy(@RequestBody String rawBody) throws Exception
	    {
			ResponseBean responseBean = new ResponseBean();
			responseBean.setType("error");
			responseBean.setMessage("Something went wrong");
			responseBean.setTitle("Oops...");
			try {
				HashMap<String, Object> body = parseAndDecryptPayload(rawBody);
				if (body == null) return new ResponseEntity<Object>(responseBean, HttpStatus.BAD_REQUEST);
				String fancyid = String.valueOf(body.get("fancyid"));
				EXUser usersession = com.exchange.security.AuthContext.getCurrentUser();
				if (usersession != null) {
					MatchFancy mf = fancyRepository.findByFancyid(fancyid);
					if (null != mf) {
						if (adminResultService.fancyRollback(fancyid)) {
							responseBean.setType("success");
							responseBean.setMessage("Fancy rollback Created");
							responseBean.setTitle("success");
						}
					}
				}
			} catch (Exception e) {
				return new ResponseEntity<Object>(HttpStatus.UNAUTHORIZED);
			}
	    	    return new ResponseEntity<Object>(responseBean, HttpStatus.OK);
	    } 
	    
	    
	   
	    
	    
	    @RequestMapping(value = "/rollbackMarketNew", method = RequestMethod.DELETE ,consumes="application/json")
	    public  ResponseEntity<Object> rollbackMarketNew(@Valid @RequestBody MarketResult result) throws InterruptedException, ExecutionException
	    {
			EXUser usersession = com.exchange.security.AuthContext.getCurrentUser();

	    	ResponseBean responseBean = new ResponseBean();
	    	
	    	Market mbean = eventMarketRepository.findBymarketid(result.getMarketid());
	    	if(mbean.getIsresultFinished()) {
	    		ArrayList<UserLiability> userlib = new ArrayList<UserLiability>();
		    	userlib = userLibRepo.findByMarketidAndIsactiveAndIsresultset(result.getMarketid(), false, true);
	    		//userlib = nativeQueryDao.useLibRollBack(mbean.getMarketid());
		    	String betResult = matchresultservice.rollBackBetResultsNewWithoutCommssionMobCommssion(userlib, result);
	    		//System.out.println(userlib);
	    		//String betResult="OK";
		    	if(betResult.equalsIgnoreCase("OK")){

		    		responseBean.setType("success");
		    		responseBean.setMessage("Market rollback successfully");
		    		responseBean.setTitle("success");
		    		return new ResponseEntity<Object>(responseBean,HttpStatus.OK);
		    	}else {
		    		responseBean.setType("error");
		    		responseBean.setMessage("Something went wrong");
		    		responseBean.setTitle("Oops...");
		    		return new ResponseEntity<Object>(responseBean,HttpStatus.BAD_REQUEST);
		    	}
	    	}else {
	    		responseBean.setType("error");
	    		responseBean.setMessage("Please wait while result is being set");
	    		responseBean.setTitle("Oops...");
	    		return new ResponseEntity<Object>(responseBean,HttpStatus.OK);
	    	}
	    	
	    	

	    } 
	    
		
		@RequestMapping(value = "/abandendTieMarket", method = RequestMethod.POST)
		public ResponseEntity<Object> abandendTieMarket(@RequestParam String marketid,@RequestParam String matchstatus,Integer matchid) {

			ResponseBean responseBean = null;
			DecimalFormat df = new DecimalFormat("#0.00");

			EXUser usersession = com.exchange.security.AuthContext.getCurrentUser();

			try{
				if (usersession != null) {
					responseBean = matchresultservice.abandendTieMarket(marketid, matchstatus, matchid, usersession);
					if(responseBean==null){
						 responseBean = new ResponseBean();
						responseBean.setMessage("Something went wrong");
						responseBean.setType("error");
						responseBean.setTitle("Oops...");
					}
				}else{
					 responseBean = new ResponseBean();
					responseBean.setMessage("Something went wrong");
					responseBean.setType("error");
					responseBean.setTitle("Oops...");
				}


			}
			catch(Exception e){
				e.printStackTrace();
			}
			
			return new ResponseEntity<Object>(responseBean,HttpStatus.OK);	

		}
		
		@RequestMapping(value = "/abandendTieMarketRollBack", method = RequestMethod.POST)
		public ResponseEntity<Object> abandendTieMarketRollBack(@RequestParam String marketid,@RequestParam String matchstatus) {

			ResponseBean responseBean =null;
			DecimalFormat df = new DecimalFormat("#0.00");

			EXUser usersession = com.exchange.security.AuthContext.getCurrentUser();
			responseBean = new ResponseBean();
			responseBean.setMessage("Something went wrong");
			responseBean.setType("error");
			responseBean.setTitle("Oops...");
			try{
				if (usersession != null) {
					if (adminResultService.setMarketAbandonedRollback(marketid, "MARKET")) {
						responseBean = new ResponseBean();
						responseBean.setMessage("Abandoned Request Completed");
						responseBean.setType("success");
						responseBean.setTitle("Success");
					}
				}
//					responseBean = matchresultservice.abandendTieMarketRollBack(marketid,matchstatus,usersession);
//					if(responseBean==null){
//						responseBean = new ResponseBean();
//						responseBean.setMessage("Something went wrong");
//						responseBean.setType("error");
//						responseBean.setTitle("Oops...");
//						
//					}
//				}else{
//					responseBean = new ResponseBean();
//					responseBean.setMessage("Something went wrong");
//					responseBean.setType("error");
//					responseBean.setTitle("Oops...");
//					
//				}

				
			}
			catch(Exception e){
				e.printStackTrace();
			}
		
			return new ResponseEntity<Object>(responseBean,HttpStatus.OK);	

		}
		
		@Autowired
		AdminResultService adminResultService;

	@Autowired
	com.exchange.security.JwtTokenUtil jwtTokenUtil;

	@Autowired
	com.exchange.security.TransportEncryptionService transportEncryptionService;

	private HashMap<String, Object> parseAndDecryptPayload(String rawBody) throws Exception {
		String authorization = request.getHeader("Authorization");
		String token = null;
		if (authorization != null && authorization.startsWith("Bearer ")) {
			token = authorization.substring(7).trim();
		}
		if (token == null || token.isBlank()) {
			String xAuth = request.getHeader("X-Auth-Token");
			if (xAuth != null && !xAuth.isBlank()) token = xAuth.trim();
		}
		if (token == null || token.isBlank()) {
			javax.servlet.http.Cookie[] cookies = request.getCookies();
			if (cookies != null) {
				for (javax.servlet.http.Cookie c : cookies) {
					if ("jwtToken".equals(c.getName()) && c.getValue() != null && !c.getValue().isBlank()) {
						token = c.getValue().trim();
						break;
					}
				}
			}
		}
		if (token == null || token.isBlank()) throw new Exception("Missing or invalid JWT token");
		if (!jwtTokenUtil.validateToken(token)) throw new Exception("Invalid JWT token");
		com.fasterxml.jackson.databind.ObjectMapper mapper = new com.fasterxml.jackson.databind.ObjectMapper();
		if ("1".equals(request.getHeader("X-Encrypted-Request"))) {
			HashMap<String, String> encryptedBody = mapper.readValue(rawBody, HashMap.class);
			String decryptedJson = transportEncryptionService.decryptForToken(token, encryptedBody.get("payload"));
			return mapper.readValue(decryptedJson, HashMap.class);
		} else {
			return mapper.readValue(rawBody, HashMap.class);
		}
	}
}
