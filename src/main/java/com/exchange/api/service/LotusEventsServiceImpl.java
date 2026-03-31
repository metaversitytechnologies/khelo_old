package com.exchange.api.service;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.TimeZone;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.TransactionSystemException;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import com.exchange.api.bean.Event;
import com.exchange.api.bean.Market;
import com.exchange.api.bean.MatchFancy;
import com.exchange.api.bean.OddSuspensionOnBm;
import com.exchange.api.bean.SelectionIds;
import com.exchange.api.repositiry.EXDimondSkyFancyMatchRepository;
import com.exchange.api.repositiry.EXMatchFancyRepository;
import com.exchange.api.repositiry.EventRepository;
import com.exchange.api.repositiry.FancyRepository;
import com.exchange.api.repositiry.MarketRepository;
import com.exchange.api.repositiry.SelectionIdRepository;
import com.exchange.util.EXConstants;
import com.exchange.util.EXDateUtil;
import com.exchange.util.EXGlobalConstantProperties;

@Service("LotuseventService")
public class LotusEventsServiceImpl implements LotusEventsService {

	
	@Autowired
	FancyRepository fancyRepository;
	
	@Autowired
	MarketRepository marketRepository;
	


	@Autowired
	EventRepository eventRepo;
	
	@Autowired
	SelectionIdRepository selectionIdRepository;
	
	
	@Autowired
	EXGlobalConstantProperties exglobalConst;

	@Autowired
	MarketRepository eventMarketRepository;
	
	
	@Autowired
	EXDimondSkyFancyMatchRepository exdaimonskymatchfancyRepo;


	
/*	@Override
	public ArrayList<MatchFancy> getMatchEventList(String eventId,String fancyprovider) throws JSONException {
		Market bean  = eventMarketRepository.findByStatusAndEventidAndMarketname(true,Integer.parseInt(eventId),"Match Odds");
	
		ArrayList<MatchFancy> eventList = new ArrayList<>();
			try{
			
					RestTemplate restTemplate = new RestTemplate();
					String url =null;
					JSONArray fancarray = new JSONArray();
					if(fancyprovider.equalsIgnoreCase(EXConstants.Daimond)){
						fancyprovider ="daimond";
						HttpHeaders headers = new HttpHeaders();
						headers.add("user-agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/54.0.2840.99 Safari/537.36");
			            HttpEntity<String> entity = new HttpEntity<String>("parameters", headers);
						//ResponseEntity<String> result1 = restTemplate.exchange(EXConstants.fancyUrl2, HttpMethod.GET,entity,String.class);
						ResponseEntity<String> result1 = restTemplate.exchange(EXConstants.fancyUrl1+eventId, HttpMethod.GET,entity,String.class);
						fancarray  = new JSONArray(result1.getBody().toString());
							
					}else{
						fancyprovider ="skyexhange";
						 url  =exglobalConst.getDeveloperbetfair()+"//getSession/"+bean.getEventid()+"/skyexhange";
						 
							 
					}	
					
					
					if(fancarray.length()>0){
						
							
							
						for(int i=0;i<fancarray.length();i++){
								 MatchFancy list = new MatchFancy();
	                        	 list.setName(fancarray.getJSONObject(i).getString("RunnerName"));
	                        	 list.setIds(fancarray.getJSONObject(i).getString("SelectionId"));
	                        	 list.setFancyid(fancarray.getJSONObject(i).getString("SelectionId"));
	                        	 list.setEventid(Integer.parseInt(eventId));
	                        	 MatchFancy mfancy = fancyRepository.findByFancyidAndEventid(fancarray.getJSONObject(i).getString("SelectionId"), Integer.parseInt(eventId));
	                        	 if(mfancy!=null){
	                        		 list.setIsActive(true); 
	                        	 }else{
	                        		 list.setIsActive(false);
	                        	 }
	                        	 
	                        	 if(fancarray.getJSONObject(i).has("statusLabel")){
	                        		 list.setStatus(fancarray.getJSONObject(i).getString("statusLabel"));
	                        	 }
	                        	
	                        	 eventList.add(list);
							
							
						}
							
						
					}
					
		               
			
			
	            
			}catch (Exception e) {
				e.printStackTrace();
			}
		
		
		return eventList;
		
	}*/
	
	
	@Override
	public ArrayList<MatchFancy> getMatchEventList(String eventId,String fancyprovider) throws JSONException {
		Market bean  = eventMarketRepository.findByStatusAndEventidAndMarketname(true,Integer.parseInt(eventId),"Match Odds");
	
		ArrayList<MatchFancy> eventList = new ArrayList<>();
			try{
			
					RestTemplate restTemplate = new RestTemplate();
					String url =null;
					JSONArray fancarray = new JSONArray();
					if(fancyprovider.equalsIgnoreCase(EXConstants.Diamond)){
						fancyprovider ="daimond";
						HttpHeaders headers = new HttpHeaders();
						headers.add("user-agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/54.0.2840.99 Safari/537.36");
			            HttpEntity<String> entity = new HttpEntity<String>("parameters", headers);
						//ResponseEntity<String> result1 = restTemplate.exchange(EXConstants.fancyUrl2, HttpMethod.GET,entity,String.class);
						//ResponseEntity<String> result1 = restTemplate.exchange(EXConstants.fancyUrl1+eventId, HttpMethod.GET,entity,String.class);
			            ResponseEntity<String> result1 = restTemplate.exchange(EXConstants.fancyUrl3+eventId+"/cards.json", HttpMethod.GET,entity,String.class);
						if(!result1.getBody().toString().equalsIgnoreCase("0")) {
							fancarray  = new JSONArray(result1.getBody().toString());
							if(fancarray.length()>0){
								
								
								
								for(int i=0;i<fancarray.length();i++){
										 MatchFancy list = new MatchFancy();
			                        	 list.setName(fancarray.getJSONObject(i).getString("nat"));
			                        	 list.setIds(eventId+fancarray.getJSONObject(i).getString("sid"));
			                        	 list.setFancyid(eventId+fancarray.getJSONObject(i).getString("sid"));
			                        	 list.setEventid(Integer.parseInt(eventId));
			                        	 MatchFancy mfancy = fancyRepository.findByFancyidAndEventid(eventId+fancarray.getJSONObject(i).getString("sid"), Integer.parseInt(eventId));
			                        	 if(mfancy!=null){
			                        		 list.setIsActive(true); 
			                        		 list.setMtype(mfancy.getMtype());
			                        	 }else{
			                        		 list.setIsActive(false);
			                        	 }
			                        	
			                        	 if(fancarray.getJSONObject(i).has("s")){
			                        		 list.setStatus(fancarray.getJSONObject(i).getString("s"));
			                        	 }
			                        	
			                        	 eventList.add(list);
									
									
								}
									
								
							}
							
						}
			            
							
					}
					
					
		               
			
			
	            
			}catch (Exception e) {
				e.printStackTrace();
			}
		
		
		return eventList;
		
	}

/*	@Override
	public Boolean SaveFancy(String id, Integer eventId,Integer appid,String fancyid,String marketid,String skyfancyid) {
		// TODO Auto-generated method stub
		RestTemplate restTemplate = new RestTemplate();
		
		ArrayList<MatchFancy> eventList = new ArrayList<>();
		try{
			
			String IsBettable = "";
			     MatchFancy mfancy = fancyRepository.findByFancyidAndEventid(fancyid, eventId);
			     Event event = eventRepo.findByEventidAndStatus(eventId, true);
			     JSONArray fancarray = new JSONArray();
			     if(mfancy == null){
			    	 String fancyprovider = event.getFancyprovider();
			    		String url =null;
						if(fancyprovider.equalsIgnoreCase(EXConstants.Daimond)){
							fancyprovider ="daimond";
							HttpHeaders headers = new HttpHeaders();
							headers.add("user-agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/54.0.2840.99 Safari/537.36");
				            HttpEntity<String> entity = new HttpEntity<String>("parameters", headers);
							ResponseEntity<String> result1 = restTemplate.exchange(EXConstants.fancyUrl1+eventId, HttpMethod.GET,entity,String.class);
								fancarray  = new JSONArray(result1.getBody().toString());
								
						}else{
							fancyprovider ="skyexhange";
							 url  =exglobalConst.getDeveloperbetfair()+"//getSession/"+eventId+"/skyexhange";
							 
								 
						}	
						
						if(fancarray.length()>0){

							
							for(int i=0;i<fancarray.length();i++){
								if(fancyid.equalsIgnoreCase(fancarray.getJSONObject(i).getString("SelectionId"))){

									MatchFancy list = new MatchFancy();

									list.setRunnerid(id);
									list.setName(fancarray.getJSONObject(i).getString("RunnerName"));
									list.setSportId(4);
									list.setEventid(eventId);
									list.setIsplay(true);
									list.setMaxLiabilityPerBet(0);
									list.setBetDelay(0);
									list.setIsBettable(1);
									list.setFancyid(fancarray.getJSONObject(i).getString("SelectionId"));
									list.setStatus("OPEN");
									list.setMatchname(eventRepo.findByeventid(eventId).getEventname());
									list.setMaxLiabilityPerMarket(0);
									list.setIssuspendedByAdmin(false);
									list.setSkyfancyid(skyfancyid);
									list.setIsActive(true);
									eventList.add(list); 

									fancyRepository.save(list);
									return false;  
								}
							}
							   
						}
				
			   }else{
				   return true;
			   }
	             
		}catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	
	}*/

	@Override
	public Boolean SaveFancy(String id, Integer eventId,Integer appid,String fancyid,String skyfancyid,String mytype,String provider) {
		// TODO Auto-generated method stub
		RestTemplate restTemplate = new RestTemplate();
		 
		ArrayList<MatchFancy> eventList = new ArrayList<>();
		try{
			
			String IsBettable = "";
			     MatchFancy mfancy = fancyRepository.findByFancyidAndEventid(fancyid, eventId);
			     Event event = eventRepo.findByEventidAndStatus(eventId, true);
			     JSONArray fancarray = new JSONArray();
			     if(mfancy == null){
			    	 String fancyprovider = event.getFancyprovider();
			    	 String url =null;
			    	
			    	 String oddstype =null;
			    		
			    	    Event ev =eventRepo.findByeventid(eventId);
			    	    
			    	if(provider.equalsIgnoreCase(EXConstants.RS)) {
			    		String res = restTemplate.getForObject(EXConstants.RSApi2+"v1/virtual-event-odds/"+eventId, String.class);
						JSONObject obj = new JSONObject(res);
						if(obj.getString("status").equalsIgnoreCase("1")) {
							

							JSONArray fancyMarket = null;
							
							if(fancyid.contains("F2")) {
								fancyMarket =	new JSONArray(new JSONObject(new JSONObject(res).getString("data")).getString("fancy2Market"));
								oddstype ="F2";
							}else if(fancyid.contains("F3")) { 
								fancyMarket =  new JSONArray(new JSONObject(new JSONObject(res).getString("data")).getString("fancy3Market"));
								oddstype ="F3";
							}else if(fancyid.contains("OE")) { 
								
								fancyMarket =  new JSONArray(new JSONObject(new JSONObject(res).getString("data")).getString("oddEvenMarket"));
								oddstype ="OE";
							}else if(fancyid.contains("BB")) { 
								
								fancyMarket =  new JSONArray(new JSONObject(new JSONObject(res).getString("data")).getString("oddEvenMarket"));
								oddstype ="BB";
							}
							
							for(int i=0; i<fancyMarket.length();i++) {
								if(fancyid.equalsIgnoreCase(new JSONObject(fancyMarket.get(i).toString()).getString("marketId"))){


									MatchFancy list = new MatchFancy();

									list.setRunnerid(id);
									list.setName(new JSONObject(fancyMarket.get(i).toString()).getString("title"));
									list.setSportId(4);
									list.setEventid(eventId);
									list.setIsplay(true);
									list.setMaxLiabilityPerBet(0);
									list.setBetDelay(0);
									list.setIsBettable(1);
									list.setFancyid(new JSONObject(fancyMarket.get(i).toString()).getString("marketId"));
									list.setStatus("OPEN");
									list.setMatchname(eventRepo.findByeventid(eventId).getEventname());
									list.setIssuspendedByAdmin(false);
									list.setSkyfancyid(skyfancyid);
									list.setIsActive(true);
									list.setiSfsmarkedInactive(false);
									list.setIsresultFinished(false);
									
									if(mytype.equalsIgnoreCase("session")) {
										list.setMaxLiabilityPerMarket(ev.getMaxbetfancy()*10);
										
									}else {
										list.setMaxLiabilityPerMarket(ev.getPlayermaxbetfancy()*10);
										
									}
									list.setMtype(mytype);
									list.setIsshow(true);
									list.setOddstype(oddstype);
									list.setAddby("no api");
									list.setProvider(provider);
									list.setCreatedon(new Date());
									eventList.add(list); 

									fancyRepository.save(list);
									return false;  
								
								}
							}
						}
			    		
			    		
			    	}
						
						
				
			   }else{
				   return true;
			   }
	             
		}catch (Exception e) {
			e.printStackTrace();
		}
		return true;
	
	}
	
	
	@Override
	public LinkedHashMap<String,Object> getMatchFancy(String eventId,String fancyprovider) throws JSONException {
		Market bean  = eventMarketRepository.findByStatusAndEventidAndMarketname(true,Integer.parseInt(eventId),"Match Odds");
	
		Event event = eventRepo.findByeventid(Integer.parseInt(eventId));
				
		LinkedHashMap<String,Object> hm = new LinkedHashMap<String,Object>();
		ArrayList<MatchFancy> fancyMarket2List = new ArrayList<>();
		ArrayList<MatchFancy> fancyMarket3List = new ArrayList<>();
		ArrayList<MatchFancy> oddEvenMarketList = new ArrayList<>();
		ArrayList<MatchFancy> ballByBallMarketList= new ArrayList<>();
		ArrayList<MatchFancy> DaimonfancyList= new ArrayList<>();
			try{
				RestTemplate restTemplate = new RestTemplate();
				
				if(event.getFancyprovider().equalsIgnoreCase(EXConstants.RS) || event.getFancyprovider().equalsIgnoreCase(EXConstants.Both)) {
					
				  
					String res = restTemplate.getForObject("http://api.sportid247.com:7050/data/event-wise-markets/"+eventId, String.class);
					//String res = restTemplate.getForObject(EXConstants.RSApi+"sessionApi/virtualEventOdds/"+eventId, String.class);
					
					JSONObject obj = new JSONObject(res);
					if(obj.getString("status").equalsIgnoreCase("1")) {
						
						//System.out.println(new JSONObject(new JSONObject(res).getString("data")).getString("session"));
						
						JSONArray fancy2Market = new JSONArray(new JSONObject(new JSONObject(res).getString("data")).getString("session"));
						JSONArray fancy3Market = new JSONArray(new JSONObject(new JSONObject(res).getString("data")).getString("other_market"));
						JSONArray oddEvenMarket = new JSONArray(new JSONObject(new JSONObject(res).getString("data")).getString("odd_even"));
						//JSONArray ballSession = new JSONArray(new JSONObject(new JSONObject(res).getString("data")).getString("ballSession"));
						
						
						for(int i=0; i<fancy2Market.length();i++) {
						
							

					     MatchFancy list = new MatchFancy();
					     list.setOddstype("Session");
	                   	 list.setName(new JSONObject(fancy2Market.get(i).toString()).getString("title"));
	                   	 list.setIds(new JSONObject(fancy2Market.get(i).toString()).getString("market_id"));
	                   	 list.setFancyid(new JSONObject(fancy2Market.get(i).toString()).getString("market_id"));
	                   	 list.setEventid(Integer.parseInt(new JSONObject(fancy2Market.get(i).toString()).getString("event_id")));
	                   	 MatchFancy mfancy = fancyRepository.findByFancyidAndEventid(new JSONObject(fancy2Market.get(i).toString()).getString("market_id"), Integer.parseInt(eventId));
	                   	 if(mfancy!=null){
	                   		 list.setIsActive(true); 
	                   		 list.setMtype(mfancy.getMtype());
	                   		 list.setMaxLiabilityPerMarket(mfancy.getMaxLiabilityPerMarket());
	                   	 }else{
	                   		 list.setIsActive(false);
	                   		list.setMaxLiabilityPerMarket(0);
	                   	 }
	                   	  list.setId(i+1);
	                   	 Integer status =new JSONObject(fancy2Market.get(i).toString()).getInt("suspended");
	                   		 
	                   		 list.setStatus(status.toString());
	                   		fancyMarket2List.add(list);
					}
						
						for(int i=0; i<fancy3Market.length();i++) {
							
							

						     MatchFancy list = new MatchFancy();
						     list.setOddstype("Other -*/+.3Market");
		                   	 list.setName(new JSONObject(fancy3Market.get(i).toString()).getString("title"));
		                   	 list.setIds(new JSONObject(fancy3Market.get(i).toString()).getString("market_id"));
		                   	 list.setFancyid(new JSONObject(fancy3Market.get(i).toString()).getString("market_id"));
		                   	 list.setEventid(Integer.parseInt(new JSONObject(fancy3Market.get(i).toString()).getString("event_id")));
		                   	 MatchFancy mfancy = fancyRepository.findByFancyidAndEventid(new JSONObject(fancy3Market.get(i).toString()).getString("market_id"), Integer.parseInt(eventId));
		                   	 if(mfancy!=null){
		                   		 list.setIsActive(true); 
		                   		 list.setMtype(mfancy.getMtype());
		                   		 list.setMaxLiabilityPerMarket(mfancy.getMaxLiabilityPerMarket());
		                   	 }else{
		                   		 list.setIsActive(false);
		                   		list.setMaxLiabilityPerMarket(0);
		                   	 }
		                   	
		                   	 Integer status =new JSONObject(fancy3Market.get(i).toString()).getInt("suspended");
		                   		 
		                   	 list.setStatus(status.toString());
		                   	 list.setId(i+1);
		                   	fancyMarket3List.add(list);
						}
						

						for(int i=0; i<oddEvenMarket.length();i++) {
							
							

						     MatchFancy list = new MatchFancy();
						     list.setOddstype("oddEvenMarket");
		                   	 list.setName(new JSONObject(oddEvenMarket.get(i).toString()).getString("title"));
		                   	 list.setIds(new JSONObject(oddEvenMarket.get(i).toString()).getString("market_id"));
		                   	 list.setFancyid(new JSONObject(oddEvenMarket.get(i).toString()).getString("market_id"));
		                   	 list.setEventid(Integer.parseInt(new JSONObject(oddEvenMarket.get(i).toString()).getString("event_id")));
		                   	 MatchFancy mfancy = fancyRepository.findByFancyidAndEventid(new JSONObject(oddEvenMarket.get(i).toString()).getString("market_id"), Integer.parseInt(eventId));
		                   	 if(mfancy!=null){
		                   		 list.setIsActive(true); 
		                   		 list.setMtype(mfancy.getMtype());
		                   		 list.setMaxLiabilityPerMarket(mfancy.getMaxLiabilityPerMarket());
		                   	 }else{
		                   		 list.setIsActive(false);
		                   		list.setMaxLiabilityPerMarket(0);
		                   	 }
		                   	
		                   	 Integer status =new JSONObject(oddEvenMarket.get(i).toString()).getInt("suspended");
		                   		 
		                   	 list.setStatus(status.toString());
		                   	 list.setId(i+1);
		                   	 oddEvenMarketList.add(list);
						}
						
					/*	for(int i=0; i<ballSession.length();i++) {
							
							
							
						     MatchFancy list = new MatchFancy();
						     list.setOddstype("ballSession");
		                   	 list.setName(new JSONObject(ballSession.get(i).toString()).getString("title"));
		                   	 list.setIds(new JSONObject(ballSession.get(i).toString()).getString("marketId"));
		                   	 list.setFancyid(new JSONObject(ballSession.get(i).toString()).getString("marketId"));
		                   	 list.setEventid(Integer.parseInt(new JSONObject(ballSession.get(i).toString()).getString("eventId")));
		                   	 MatchFancy mfancy = fancyRepository.findByFancyidAndEventid(new JSONObject(ballSession.get(i).toString()).getString("marketId"), Integer.parseInt(eventId));
		                  	 if(mfancy!=null){
		                   		 list.setIsActive(true); 
		                   		 list.setMtype(mfancy.getMtype());
		                   		 list.setMaxLiabilityPerMarket(mfancy.getMaxLiabilityPerMarket());
		                   	 }else{
		                   		 list.setIsActive(false);
		                   		list.setMaxLiabilityPerMarket(0);
		                   	 }
		                   	
		                   	 Integer status =new JSONObject(ballSession.get(i).toString()).getInt("suspended");
		                   		 
		                   	 list.setStatus(status.toString());
		                   	 list.setId(i+1);
		                   	 ballByBallMarketList.add(list);
						}*/
						
					}
				}
				
					
					
					
			LinkedHashMap<String,Object> hm1= new LinkedHashMap<String,Object>();			
		               
			
			hm.put("fancyMarket2", fancyMarket2List);
			hm.put("fancyMarket3", fancyMarket3List);
			hm.put("oddEvenMarket", oddEvenMarketList);
			hm.put("ballByBallMarket", ballByBallMarketList);
			hm.put("Daimonfancy", DaimonfancyList);
	            
			}catch (Exception e) {
				e.printStackTrace();
			}
		
		
		return hm;
		
	}
	
	
	
	/*@Override
	public LinkedHashMap<String,Object> getMatchFancyDiamond(String eventId,String fancyprovider) throws JSONException {
		Market bean  = eventMarketRepository.findByStatusAndEventidAndMarketname(true,Integer.parseInt(eventId),"Match Odds");
	
		Event event = eventRepo.findByeventid(Integer.parseInt(eventId));
				
		LinkedHashMap<String,Object> hm = new LinkedHashMap<String,Object>();
		ArrayList<MatchFancy> fancyMarket2List = new ArrayList<>();
		ArrayList<MatchFancy> fancyMarket3List = new ArrayList<>();
		ArrayList<MatchFancy> oddEvenMarketList = new ArrayList<>();
		ArrayList<MatchFancy> ballByBallMarketList= new ArrayList<>();
		ArrayList<MatchFancy> DaimonfancyList= new ArrayList<>();
			try{
				RestTemplate restTemplate = new RestTemplate();
				
				if(event.getFancyprovider().equalsIgnoreCase(EXConstants.RS) || event.getFancyprovider().equalsIgnoreCase(EXConstants.Both)) {
					
				  
					String res = restTemplate.getForObject("http://bm.casinobacklay.com/getbm2?eventId="+eventId, String.class);
					//String res = restTemplate.getForObject(EXConstants.RSApi+"sessionApi/virtualEventOdds/"+eventId, String.class);
					
					JSONObject obj = new JSONObject(res);
				//	if(obj.getString("status").equalsIgnoreCase("1")) {
						
						//System.out.println(new JSONObject(new JSONObject(res).getString("data")).getString("session"));
						JSONArray fancy2Market = new JSONArray(obj.getString("t3"));
						//JSONArray fancy3Market = new JSONArray(new JSONObject(new JSONObject(res).getString("data")).getString("other_market"));
						
						//JSONArray fancy2Market = new JSONArray(new JSONObject(new JSONObject(res).getString("data")).getString("session"));
					//	JSONArray fancy3Market = new JSONArray(new JSONObject(new JSONObject(res).getString("data")).getString("other_market"));
						//JSONArray oddEvenMarket = new JSONArray(new JSONObject(new JSONObject(res).getString("data")).getString("odd_even"));
						//JSONArray ballSession = new JSONArray(new JSONObject(new JSONObject(res).getString("data")).getString("ballSession"));
						
						
						for(int i=0; i<fancy2Market.length();i++) {
						
							MatchFancy list = new MatchFancy();
						     list.setOddstype("Session");
		                   	 list.setName(new JSONObject(fancy2Market.get(i).toString()).getString("nat"));
		                   	 list.setIds(bean.getMarketid()+"-"+new JSONObject(fancy2Market.get(i).toString()).getString("sid")+"-F2");
		                   	 list.setFancyid(bean.getMarketid()+"-"+new JSONObject(fancy2Market.get(i).toString()).getString("sid")+"-F2");
		                   	 list.setEventid(Integer.parseInt(eventId));
		                   	 MatchFancy mfancy = fancyRepository.findByFancyidAndEventid(bean.getMarketid()+"-"+new JSONObject(fancy2Market.get(i).toString()).getString("sid")+"-F2", Integer.parseInt(eventId));
		                   	 if(mfancy!=null){
		                   		 list.setIsActive(true); 
		                   		 list.setMtype(mfancy.getMtype());
		                   		 list.setMaxLiabilityPerMarket(mfancy.getMaxLiabilityPerMarket());
		                   	 }else{
		                   		 list.setIsActive(false);
		                   		list.setMaxLiabilityPerMarket(0);
		                   	 }
		                   	  list.setId(i+1);
		                   	 String status =new JSONObject(fancy2Market.get(i).toString()).getString("gstatus");
		                   			 
		                   		 list.setStatus(status.toString());
		                   		fancyMarket2List.add(list);
						
						}	

					 
				}
				
				
					
			
					
			LinkedHashMap<String,Object> hm1= new LinkedHashMap<String,Object>();			
		               
			
			hm.put("fancyMarket2", fancyMarket2List);
			hm.put("fancyMarket3", fancyMarket3List);
			hm.put("oddEvenMarket", oddEvenMarketList);
			hm.put("ballByBallMarket", ballByBallMarketList);
			hm.put("Daimonfancy", DaimonfancyList);
	            
			}catch (Exception e) {
				e.printStackTrace();
			}
		
		
		return hm;
		
	}
	*/
	
	
	@Override
	public LinkedHashMap<String,Object> getMatchFancyDiamond(String eventId,String fancyprovider) throws JSONException {
		Market bean  = eventMarketRepository.findByStatusAndEventidAndMarketname(true,Integer.parseInt(eventId),"Match Odds");
	
		Event event = eventRepo.findByeventid(Integer.parseInt(eventId));
				
		LinkedHashMap<String,Object> hm = new LinkedHashMap<String,Object>();
		ArrayList<MatchFancy> fancyMarket2List = new ArrayList<>();
		ArrayList<MatchFancy> fancyMarket3List = new ArrayList<>();
		ArrayList<MatchFancy> oddEvenMarketList = new ArrayList<>();
		ArrayList<MatchFancy> ballByBallMarketList= new ArrayList<>();
		ArrayList<MatchFancy> DaimonfancyList= new ArrayList<>();
			try{
				RestTemplate restTemplate = new RestTemplate();
				
				if(event.getFancyprovider().equalsIgnoreCase(EXConstants.RS) || event.getFancyprovider().equalsIgnoreCase(EXConstants.Both)) {
					
				  
					String res = restTemplate.getForObject("http://165.232.188.87:7070/world-data/"+eventId, String.class);
					//String res = restTemplate.getForObject(EXConstants.RSApi+"sessionApi/virtualEventOdds/"+eventId, String.class);
					
					JSONObject obj = new JSONObject(res);
					JSONArray dataArray = new JSONArray(obj.getString("data"));
					JSONArray fancy2Market =new JSONArray();
					for(int i=0; i<dataArray.length();i++) {
						if(new JSONObject(dataArray.get(i).toString()).getString("mname").equalsIgnoreCase("Normal")) {
							 fancy2Market = new JSONArray(new JSONObject(dataArray.get(i).toString()).getString("section"));
						}
					}
					
					
					List<MatchFancy> matchFancyDBList = matchFancyRepository.findByEventidAndIsActive(Integer.parseInt(eventId), true);
					for (MatchFancy mf : matchFancyDBList) {
						MatchFancy mfObj = new MatchFancy();
						mfObj.setOddstype(mf.getOddstype());
						mfObj.setName(mf.getName());
						mfObj.setIds(mf.getIds());
						mfObj.setFancyid(mf.getFancyid());
						mfObj.setEventid(mf.getEventid());
						mfObj.setIsActive(true);
						
						mfObj.setMtype(mf.getMtype());
						mfObj.setMaxLiabilityPerMarket(mf.getMaxLiabilityPerMarket());
				
//						String status =new JSONObject(fancy2Market.get(i).toString()).getString("gstatus");
						mfObj.setStatus("");
                   		fancyMarket2List.add(mfObj);
						
						
					}
//						for(int i=0; i<fancy2Market.length();i++) {
//						
//							MatchFancy list = new MatchFancy();
//						     list.setOddstype("Session");
//		                   	 list.setName(new JSONObject(fancy2Market.get(i).toString()).getString("nat"));
//		                   	 list.setIds(new JSONObject(fancy2Market.get(i).toString()).getString("mid")+"-"+new JSONObject(fancy2Market.get(i).toString()).getString("sid")+"-F2");
//		                   	 list.setFancyid(new JSONObject(fancy2Market.get(i).toString()).getString("mid")+"-"+new JSONObject(fancy2Market.get(i).toString()).getString("sid")+"-F2");
//		                   	 list.setEventid(Integer.parseInt(eventId));
//		                   	 MatchFancy mfancy = fancyRepository.findByFancyidAndEventid(new JSONObject(fancy2Market.get(i).toString()).getString("mid")+"-"+new JSONObject(fancy2Market.get(i).toString()).getString("sid")+"-F2", Integer.parseInt(eventId));
//		                   	 if(mfancy!=null){
//		                   		 list.setIsActive(true); 
//		                   		 list.setMtype(mfancy.getMtype());
//		                   		 list.setMaxLiabilityPerMarket(mfancy.getMaxLiabilityPerMarket());
//		                   	 }else{
//		                   		 list.setIsActive(false);
//		                   		list.setMaxLiabilityPerMarket(0);
//		                   	 }
//		                   	  list.setId(i+1);
//		                   	 String status =new JSONObject(fancy2Market.get(i).toString()).getString("gstatus");
//		                   			 
//		                   		 list.setStatus(status.toString());
//		                   		fancyMarket2List.add(list);
//						
//						}	

					 
				}
				
				
					
			
					
			LinkedHashMap<String,Object> hm1= new LinkedHashMap<String,Object>();			
		               
			
			hm.put("fancyMarket2", fancyMarket2List);
			hm.put("fancyMarket3", fancyMarket3List);
			hm.put("oddEvenMarket", oddEvenMarketList);
			hm.put("ballByBallMarket", ballByBallMarketList);
			hm.put("Daimonfancy", DaimonfancyList);
	            
			}catch (Exception e) {
				e.printStackTrace();
			}
		
		
		return hm;
		
	}
	
	
	
	
	@Override
	public Boolean SaveFancyDiamond(String id, Integer eventId,Integer appid,String fancyid,String skyfancyid,String mytype,String provider) {
		// TODO Auto-generated method stub
		RestTemplate restTemplate = new RestTemplate();
		 
		ArrayList<MatchFancy> eventList = new ArrayList<>();
		try{
			
		     MatchFancy mfancy = fancyRepository.findByFancyidAndEventid(fancyid, eventId);
			     if(mfancy == null){
			    	
			    	 String oddstype =null;
			    		
			    	    Event ev =eventRepo.findByeventid(eventId);
			    	    
			     	    String res = restTemplate.getForObject("http://bm.casinobacklay.com/getbm2?eventId="+eventId, String.class);
						JSONObject obj = new JSONObject(res);
							

							JSONArray fancyMarket = null;
						
							if(fancyid.contains("F2")) {
								
								 fancyMarket = new JSONArray(obj.getString("t3"));
								 oddstype ="F2";
							}else if(fancyid.contains("F3")) { 
								fancyMarket =  new JSONArray(new JSONObject(new JSONObject(res).getString("data")).getString("fancy3Market"));
								oddstype ="F3";
							}else if(fancyid.contains("OE")) { 
								
								fancyMarket =  new JSONArray(new JSONObject(new JSONObject(res).getString("data")).getString("oddEvenMarket"));
								oddstype ="OE";
							}else if(fancyid.contains("BB")) { 
								
								fancyMarket =  new JSONArray(new JSONObject(new JSONObject(res).getString("data")).getString("oddEvenMarket"));
								oddstype ="BB";
							}
							
							
							
							for(int i=0; i<fancyMarket.length();i++) {
								if(fancyid.equalsIgnoreCase(new JSONObject(fancyMarket.get(i).toString()).getString("mid")+"-"+new JSONObject(fancyMarket.get(i).toString()).getString("sid")+"-F2")){

								
									MatchFancy list = new MatchFancy();

									list.setRunnerid(fancyid);
									list.setName(new JSONObject(fancyMarket.get(i).toString()).getString("nat"));
									list.setSportId(4);
									list.setEventid(eventId);
									list.setIsplay(true);
									list.setMaxLiabilityPerBet(0);
									list.setBetDelay(0);
									list.setIsBettable(1);
									list.setFancyid(new JSONObject(fancyMarket.get(i).toString()).getString("mid")+"-"+new JSONObject(fancyMarket.get(i).toString()).getString("sid")+"-F2");
									list.setStatus("OPEN");
									list.setMatchname(eventRepo.findByeventid(eventId).getEventname());
									list.setIssuspendedByAdmin(false);
									list.setSkyfancyid(skyfancyid);
									list.setIsActive(true);
									list.setiSfsmarkedInactive(false);
									list.setIsresultFinished(false);
									
									if(mytype.equalsIgnoreCase("session")) {
										list.setMaxLiabilityPerMarket(ev.getMaxbetfancy()*10);
										
									}else {
										list.setMaxLiabilityPerMarket(ev.getPlayermaxbetfancy()*10);
										
									}
									list.setMtype(mytype);
									list.setIsshow(true);
									list.setOddstype(oddstype);
									list.setAddby("no api");
									list.setProvider(provider);
									list.setCreatedon(new Date());
									eventList.add(list); 

									fancyRepository.save(list);
									return false;
							}
						}

					
			   }else{
				   return true;
			   }
	             
		}catch (Exception e) {
			e.printStackTrace();
		}
		return true;
	
	}
	
	@Override
	public LinkedHashMap<String,Object> getMatchFancyRS(String eventId,String fancyprovider) throws JSONException {
		Market bean  = eventMarketRepository.findByStatusAndEventidAndMarketname(true,Integer.parseInt(eventId),"Match Odds");
	
	Event event = eventRepo.findByeventid(Integer.parseInt(eventId));
			
	LinkedHashMap<String,Object> hm = new LinkedHashMap<String,Object>();
	ArrayList<MatchFancy> fancyMarket2List = new ArrayList<>();
	ArrayList<MatchFancy> fancyMarket3List = new ArrayList<>();
	ArrayList<MatchFancy> oddEvenMarketList = new ArrayList<>();
	ArrayList<MatchFancy> ballByBallMarketList= new ArrayList<>();
	ArrayList<MatchFancy> DaimonfancyList= new ArrayList<>();
		try{
			RestTemplate restTemplate = new RestTemplate();
			
			if(event.getFancyprovider().equalsIgnoreCase(EXConstants.RS) || event.getFancyprovider().equalsIgnoreCase(EXConstants.Both)) {
				   String apiUrl = "http://165.232.188.87:7070/event-wise-odds/";
				   ArrayList<MatchFancy> fancyList = fancyRepository.findByEventidAndIsActiveAndIsshow(Integer.parseInt(eventId), true, true);
                 if(fancyList.size()>0) {
                	 for(MatchFancy mf : fancyList) {
                		 int i=0;
                		 MatchFancy list = new MatchFancy();
						     list.setOddstype(mf.getMtype());
		                   	 list.setName(mf.getName());
		                   	 list.setIds(mf.getFancyid());
		                   	 list.setFancyid(mf.getFancyid());
		                   	 list.setEventid(mf.getEventid());
		                   	 list.setIsActive(true); 
	                   		 list.setMtype(mf.getMtype());
	                   		 list.setMaxLiabilityPerMarket(mf.getMaxLiabilityPerMarket());
	                   		 list.setStatus(mf.getStatus());
	                   		 list.setBetDelay(mf.getBetDelay());
	                   		 list.setMinbet(mf.getMinbet());
	                   		 list.setMaxbet(mf.getMaxbet());
	                   		 
	                   		 list.setId(i+1);
	                   		 if(mf.getFancyid().contains("F2")) {
	                   			fancyMarket2List.add(list);
	                   		 }
	                   		 else if(mf.getFancyid().contains("F3")) {
		                   			fancyMarket3List.add(list);
		                   		 }
	                   		else if(mf.getFancyid().contains("OE")) {
	                   			oddEvenMarketList.add(list);
	                   		 }
	                   		 
		                     
		                   	 i++;
                	 }
                 }
			  
				
		
			}
			
				
				
				
		LinkedHashMap<String,Object> hm1= new LinkedHashMap<String,Object>();			
	               
		
		hm.put("fancyMarket2", fancyMarket2List);
		hm.put("fancyMarket3", fancyMarket3List);
		hm.put("oddEvenMarket", oddEvenMarketList);
		hm.put("ballByBallMarket", ballByBallMarketList);
		hm.put("Daimonfancy", DaimonfancyList);
            
		}catch (Exception e) {
			e.printStackTrace();
		}
	
	
	return hm;
	}
	
	@Transactional(propagation = Propagation.REQUIRED, isolation = Isolation.DEFAULT, rollbackFor = Exception.class)
    public Boolean saveDaimondBookmaker(Integer eventId) throws JSONException {

        LinkedHashMap<String, Object> hm = new LinkedHashMap<String, Object>();

        try {
            RestTemplate restTemplate = new RestTemplate();
            EXDateUtil dtUtil = new EXDateUtil();
            Calendar calendar = new GregorianCalendar();
            TimeZone timeZone = calendar.getTimeZone();
            SimpleDateFormat dateFormater = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

            String res = restTemplate.getForObject("http://165.232.188.87:7070/world-data/" + eventId, String.class);
           
            JSONObject obj = new JSONObject(res);
            JSONArray dataArray = new JSONArray(obj.getString("data"));
            JSONArray bookmaker = new JSONArray();
            Event ev = eventRepo.findByEventidAndStatus(eventId, true);

            if (ev != null) {
                for (int i = 0; i < dataArray.length(); i++) {
                    JSONObject marketObj = new JSONObject(dataArray.get(i).toString());
                    if (marketObj.getString("mname").equalsIgnoreCase("Bookmaker")) {
                        bookmaker = new JSONArray(marketObj.getString("section"));
                        Market mark = eventMarketRepository.findByMarketidAndStatus(marketObj.getString("mid")+"_B-BM", true);
                        ArrayList<SelectionIds> selctionArray = new ArrayList<SelectionIds>();

                        if (mark == null) {
                            mark = new Market();
                            mark.setMarketid(marketObj.getString("mid")+"_B-BM");
                            mark.setMatchname(ev.getEventname());
                            mark.setStatus(true);
                            mark.setIsactive(true);
                            mark.setIspause(false);
                            mark.setIsResult(false);
                            mark.setCricexchageid(null);
                            mark.setCreatedon(dtUtil.convTimeZone2(dateFormater.format(new Date()), timeZone.getID(), "GMT"));
                            mark.setUpdatedon(dtUtil.convTimeZone2(dateFormater.format(new Date()), timeZone.getID(), "GMT"));
                            mark.setMarketname(marketObj.getString("mname"));
                            mark.setAppid(1);
                            mark.setEventid(eventId);
                            mark.setSeriesid(ev.getSeriesid());
                            mark.setSportid(ev.getSportid());
                            mark.setAddautoFancy(false);
                            mark.setPauseByAdmin(false);
                            mark.setOpendate(ev.getMatchstartdate());
                            mark.setInPlay(false);
                            mark.setPauseByAdmin(false);
                            mark.setiSfsmarkedInactive(false);
                            mark.setIsresultFinished(false);
                            mark.setIsautomatchActive(true);
                            mark.setOdds_suspension_on_bm_status(OddSuspensionOnBm.off);
                            mark.setOddsprovider("WORLD");
                            mark.setMinbet(100);
                            mark.setMaxbet(10000);
                            mark.setMinBetRate(1d);
                            mark.setMaxBetRate(100d);
                            mark.setBetlock(false);
                            mark.setBetDelay(0);
                            mark.setMarketname(marketObj.getString("mname"));
                            mark.setStopMarketOdds(true);
                            mark.setIsautomatchActive(false);
                            mark.setMaximumProfit(200000l);
                            SimpleDateFormat newFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                            String formattedDate = newFormat.format(ev.getMatchstartdate());
                            mark.setStartdate(formattedDate);
                           
                           
                            for (int k = 0; k < bookmaker.length(); ++k) {
                                final SelectionIds Idsbook = new SelectionIds();
                                Idsbook.setMarketid(mark.getMarketid());
                                Idsbook.setSelectionid(new JSONObject(bookmaker.get(k).toString()).getInt("sid"));
                                Idsbook.setRunnerName(new JSONObject(bookmaker.get(k).toString()).getString("nat"));
                                Idsbook.setCreatedon(new Date());
                                selctionArray.add(Idsbook);
                            }
                        }
                        eventMarketRepository.save(mark);
                      // System.out.println(100/0);

                        selectionIdRepository.saveAll(selctionArray);
                        return true;
                    }
                }
            }

        } catch (DataAccessException e) {
            // Rollback for any database-related exception
            e.printStackTrace();
            throw new TransactionSystemException("Database error occurred during transaction", e);
        } catch (Exception e) {
            // Rollback for any general exception
            e.printStackTrace();
            throw new RuntimeException("An error occurred during processing", e);
        }

        return false;
    }
	
	@Autowired
	EXMatchFancyRepository matchFancyRepository;
}
