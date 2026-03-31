package com.exchange.api.service;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.exchange.api.bean.EXChipDetail;
import com.exchange.api.bean.EXStake;
import com.exchange.api.bean.EXUser;
import com.exchange.api.bean.ResponseBean;
import com.exchange.api.repositiry.EXChipDetailRepository;
import com.exchange.api.repositiry.EXStakeRepository;
import com.exchange.api.repositiry.EXUserRepository;
import com.exchange.constants.Constants;
import com.exchange.util.EXConstants;
import com.exchange.util.EXDateUtil;

@Service
public class DemoUserService {
	
	public ResponseBean demoUserSignUp() {
	//	System.out.println("inside masterSignup");
		EXUser userbean = null;
		ResponseBean rbean = new ResponseBean();
		Calendar calendar = new GregorianCalendar();
		TimeZone timeZone = calendar.getTimeZone();
		EXUser requestData = new EXUser();
		    
		EXUser parentUser = new EXUser();
		parentUser = userRepository.findByUserid("sba1");
		if (null == parentUser) {
			rbean.setMessage("Unable To Login/ Contact Upline");
			rbean.setType("error");
			rbean.setTitle("Oops...");
			return rbean;
		}
		    
		    	requestData.setUsername("Demos User");
			    requestData.setUserid("u"+System.currentTimeMillis());
				requestData.setAccountlock(false);
				requestData.setPassword(Constants.DEMO_USER_PASSWORD);
				requestData.setIsaccountclosed(false);
				
				
				requestData.setAvailableBalanceWithPnl(0.0);
				requestData.setNetexposure(10000000);
				requestData.setCreditRef(new BigDecimal(1500));
				requestData.setAvailableBalance(new BigDecimal(1500));
				
				
				requestData.setUplineAmount(0.0);
				requestData.setParentid(parentUser.getId() + "");
				requestData.setUsertype(3);
				
			    
			    requestData.setPasswordtype("new");
			    requestData.setIsaccountclosed(false);
			    requestData.setIsdirectbet(false);
			    requestData.setActive(true);
			    requestData.setBetlockBy(0);
			    requestData.setBetCount(false);
			    requestData.setlCasinoLock(false);
			    requestData.setvCasinoLock(false);
			    requestData.setBetlockbyParent(false);
		    	requestData.setBetlock(false);
		    	requestData.setIsCasinoBetlock(false);
		    	requestData.setCasinobetlockBy(0);
		    	requestData.setBetlockBy(0);
		    	
			  
							
							requestData.setDealerid(parentUser.getId() + "");
							
							requestData.setBetDelay("{}");
							requestData.setAdminpartership(parentUser.getAdminpartership());
							requestData.setAdminpartershipc(parentUser.getAdminpartershipc());
							requestData.setAdminid(parentUser.getAdminid());
							
							
							requestData.setHisabkitabtype(parentUser.getHisabkitabtype());

						
							requestData.setUserchain(EXConstants.sbac);
//							requestData.setUserchain(EXConstants.sbasumdc);
								
							


								requestData.setSupermasterid(parentUser.getId().toString());
								requestData.setMasterid(parentUser.getId().toString());
								requestData.setDealerid(parentUser.getId().toString());
								
								requestData.setParentspartnership(parentUser.getSubadminpartnership().doubleValue());
								requestData.setSubadminid(parentUser.getId().toString());
								
								requestData.setSubadminpartnership(parentUser.getSubadminpartnership());
								requestData.setSupermastepartnership(parentUser.getSupermastepartnership());
								requestData.setMasterpartership(parentUser.getMasterpartership());
								requestData.setDelearpartership(parentUser.getDelearpartership());
								
								
								requestData.setSubadminpartnershipc(parentUser.getSubadminpartnershipc());
								requestData.setSupermastepartnershipc(parentUser.getSupermastepartnershipc());
								requestData.setMasterpartershipc(parentUser.getMasterpartershipc());
								requestData.setDelearpartershipc(parentUser.getDelearpartershipc());
								
								requestData.setSubadminid(parentUser.getId().toString());
								requestData.setSupermasterid(parentUser.getId().toString());
								requestData.setMasterid(parentUser.getId().toString());
								requestData.setDealerid(parentUser.getId().toString());
								requestData.setNetexposure(0);						
								requestData.setCasinocommssion(0d);
								requestData.setContact("0000000000");
								requestData.setFancyloss(BigDecimal.ZERO);
								requestData.setDownlineWithProfitLoss(0d);
								requestData.setMyProfitLoss(0d);
								requestData.setFancylosscommisiontype("BetByBet");
								requestData.setOddsloss(BigDecimal.ZERO);
								requestData.setOddslosscommisiontype("BetByBet");
								requestData.setAppid(parentUser.getAppid());
								
								
							 EXStake stake = new EXStake();
	                            stake.setStack1(1000);
	                            stake.setStack2(2000);
	                            stake.setStack3(5000);
	                            stake.setStack4(10000);
	                            stake.setStack5(25000);
	                            stake.setStack6(50000);
	                            stake.setStack7(75000);
	                            stake.setStack8(100000);
	                            stake.setStack9(200000);
	                            stake.setStack10(500000);
	                            stake.setUserid(requestData.getUserid());
	                            stakeRepo.save(stake);
	                          
						

						SimpleDateFormat dateFormater = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
						requestData.setCreatedon(dtUtil.convTimeZone2(dateFormater.format(new Date()), timeZone.getID().toString(), "GMT"));
						requestData.setUpdaedon(dtUtil.convTimeZone2(dateFormater.format(new Date()), timeZone.getID().toString(), "GMT"));
						userbean = userRepository.save(requestData);
						if (null == userbean) {
							rbean.setMessage("Unable To Login/ Contact Upline");
							rbean.setType("error");
							rbean.setTitle("Oops...");
							return rbean;
						}
						rbean.setRate(userbean.getUserid());
						rbean.setRun(userbean.getPassword());
						
						
						
							
						//requestData.setAvailableBalance(new BigDecimal("0"));
//						if(requestData.getHisabkitabtype()== 2) {
//							userbean.setUplineAmount(-requestData.getCreditRef().doubleValue());
//						}
						
						EXChipDetail chipDetail = new EXChipDetail();
						chipDetail.setChips(1500.0);
						chipDetail.setCredit(1500.0);
						chipDetail.setMarketId("0");
						chipDetail.setMatchId(0);
						chipDetail.setParentId(parentUser.getId());
						chipDetail.setType(EXConstants.OpeningBalance);
						chipDetail.setUserId(userbean.getUserid());
						chipDetail.setClosing(new BigDecimal(1500));
						chipDetail.setDebit(0d);
						chipDetail.setDescreption("Opening Balance By " + parentUser.getUserid() + " To " + requestData.getUserid());
						chipDetail.setFromTo(parentUser.getUserid()+" To "+requestData.getUserid());
						chipDetail.setIsSettlement(false);
						chipDetail.setIsmongodbupdated(false);
						Calendar calendarIn = Calendar.getInstance();
						calendarIn.add(Calendar.HOUR_OF_DAY, 5);
						calendarIn.add(Calendar.MINUTE, 30);

						chipDetail.setCreatedOn(new Date());
						
						if (userbean != null) {
							chipDetailRepository.save(chipDetail);
//							    HashMap<String, Object> hm1 = new  HashMap<String, Object>();
//							   
//								hm1.put("amount", requestData.getCreditRef().doubleValue());
//								hm1.put("parentuserid", parentUser.getUserid());
//								hm1.put("childuserid", userbean.getUserid());
//								hm1.put("descreption", "Opening Balance By " + parentUser.getUserid() + " To " + requestData.getUserid());
//								hm1.put("parentid", parentUser.getId() + "");
//								hm1.put("childid", userbean.getId() + "");
//								hm1.put("type", EXConstants.OpeningBalance);
//								hm1.put("fromto", parentUser.getUserid()+" To "+requestData.getUserid());
//								hm1.put("newuser", "Yes");
//								String message1 =mysqlProcedureDao.chipCredit(hm1);
//								System.out.println(message1);
								
//								if(message1.equalsIgnoreCase(EXConstants.Success)) {
//									
//									if(requestData.getHisabkitabtype()== 1) {
//										userbean.setAvailableBalance(amount);
//									}
//								
//									userRepo.save(userbean);
//									
//									EXUserMongo userbeanMongo = new EXUserMongo();
//									BeanUtilsBean.getInstance().getConvertUtils().register(false, false, 0);
//									try {
//										BeanUtils.copyProperties(userbeanMongo, userbean);
//										userMongoRepo.save(userbeanMongo);
//									} catch (IllegalAccessException e) {
//										// TODO Auto-generated catch block
//										e.printStackTrace();
//									} catch (InvocationTargetException e) {
//										// TODO Auto-generated catch block
//										e.printStackTrace();
//									}
//
//									
//									
//									
//									rbean.setMessage("User Created successfully...");
//									rbean.setType("success");
//									rbean.setTitle("Success");
//								
//								}else{
//									
//									
//									rbean.setMessage(message1);
//									rbean.setType("error");
//									rbean.setTitle("Oops...");
//									
//								
//								}
//							
//
//							return rbean;

						}

		return rbean;
	}
	
	@Autowired
	EXStakeRepository stakeRepo;
	
	@Autowired
	EXUserRepository userRepository;
	
	EXDateUtil dtUtil = new EXDateUtil();
	
	@Autowired
	DemoUserServiceTransactional demoUserServiceTransactional;
	@Autowired
	EXChipDetailRepository chipDetailRepository;
	SimpleDateFormat dateFormatForDB = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

}
