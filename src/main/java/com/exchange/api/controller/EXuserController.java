
package com.exchange.api.controller;

import java.math.BigDecimal;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.TimeZone;
import java.util.UUID;
import java.util.stream.Collectors;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

import org.apache.commons.lang3.StringUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.servlet.ModelAndView;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.exchange.api.bean.CasinoBetLoack;
import com.exchange.api.bean.EXKhataBook;
import com.exchange.api.bean.EXMatchSessionCommssion;
import com.exchange.api.bean.EXUser;
import com.exchange.api.bean.EXUserLogin;
import com.exchange.api.bean.ExCashTransation;
import com.exchange.api.bean.ExMatchOddsBetMongo;
import com.exchange.api.bean.JwtTokenMongo;
import com.exchange.api.bean.ResponseBean;
import com.exchange.api.bean.UserIp;
import com.exchange.api.bean.UserLiability;
import com.exchange.api.bean.appBean;
import com.exchange.api.dao.EXMySqlProcedureDao;
import com.exchange.api.dao.EXNativeQueryDao;
import com.exchange.api.dao.EXUserDAO;
import com.exchange.api.dao.ExMatchOddsBetDao;
import com.exchange.api.dao.MarketExpoDAO;
import com.exchange.api.dao.UserLiabilityDao;
import com.exchange.api.repositiry.AppBeanRepo;
import com.exchange.api.repositiry.AppChargeRepo;
import com.exchange.api.repositiry.BetRepository;
import com.exchange.api.repositiry.CasinoBetLoackRepository;
import com.exchange.api.repositiry.EXChipDetailRepository;
import com.exchange.api.repositiry.EXKhataBookRepository;
import com.exchange.api.repositiry.EXLedgerNewRepository;
import com.exchange.api.repositiry.EXLedgerRepository;
import com.exchange.api.repositiry.EXMatchSessionCommssionRepository;
import com.exchange.api.repositiry.EXStakeRepository;
import com.exchange.api.repositiry.EXUserLoginRepository;
import com.exchange.api.repositiry.EXUserRepository;
import com.exchange.api.repositiry.ExMatchOddsBetMongoRepos;
import com.exchange.api.repositiry.FancyResultRepository;
import com.exchange.api.repositiry.LiabilityRepository;
import com.exchange.api.repositiry.MarketRepository;
import com.exchange.api.repositiry.MarketResultRepository;
import com.exchange.api.repositiry.JwtTokenMongoRepository;
import com.exchange.api.repositiry.UserIpRepository;
import com.exchange.api.service.EXuserService;
import com.exchange.constants.RouteConstants;
import com.exchange.requestmodel.FirstLoginChangePassReqBody;
import com.exchange.requestmodel.LoginAdminRequest;
import com.exchange.requestmodel.RequestVerifyOtp;
import com.exchange.responsemodel.ResponseAuthApp;
import com.exchange.security.JwtTokenUtil;
import com.exchange.security.TransportEncryptionService;
import com.exchange.util.EXConstants;
import com.exchange.util.EXDateUtil;
import com.exchange.util.GenerateTransactionPassword;
import com.exchange.util.UtilMethods;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@ControllerAdvice
@RestController
@CrossOrigin
@RequestMapping("/api")
public class EXuserController {

	// private static org.apache.log4j.Logger log =
	// Logger.getLogger(EXuserController.class);
	/* demom */
	@Autowired
	EXUserRepository userRepo;
	
	/*
	 * @Autowired EXUserRediesDao rediesdao;
	 */

	@Autowired
	UserIpRepository userIpRepo;

	@Autowired
	EXChipDetailRepository chipdetailRepo;

	@Autowired
	HttpServletRequest request;

	@Autowired
	HttpServletResponse response;

	EXDateUtil dtUtil = new EXDateUtil();

	@Autowired
	BetRepository exbetRepo;

	@Autowired
	MarketRepository marketrepo;

	@Autowired
	LiabilityRepository liabilityRepository;

	@Autowired
	FancyResultRepository fancyrepo;

	@Autowired
	MarketExpoDAO marketExpoDAO;

	@Autowired
	AppBeanRepo appBeanRepo;

	@Autowired
	AppChargeRepo appchargeRepo;

	@Autowired
	BetRepository placebetrepository;

	@Autowired
	MarketResultRepository matchResultrepo;

	@Autowired
	EXuserService exUserService;

	@Autowired
	ExMatchOddsBetDao betlistDao;

	@Autowired
	UserLiabilityDao userLibDao;

	@Autowired
	EXUserDAO userDao;

	@Autowired
	EXLedgerRepository ledgerRepo;

	@Autowired
	EXUserLoginRepository userLoginRepo;

	@Autowired
	EXMatchSessionCommssionRepository matchSessionCommRepo;

	@Autowired
	EXNativeQueryDao nativeQueryDao;

	@Autowired
	EXMySqlProcedureDao mysqlProcedureDao;

	@Autowired
	EXChipDetailRepository exchipRepo;

	@Autowired
	EXLedgerNewRepository ledgerNewRepo;

	@Autowired
	EXKhataBookRepository khataBookRepo;

	@Autowired
	EXStakeRepository stakeRepo;

	@Autowired
	ExMatchOddsBetMongoRepos exMatchOddsBetMongoRepos;
	
	@Autowired
	CasinoBetLoackRepository casinoBetLockRepo;

	@Autowired
	JwtTokenUtil jwtTokenUtil;

	@Autowired
	JwtTokenMongoRepository jwtTokenMongoRepository;

	@Autowired
	ObjectMapper objectMapper;

	@Autowired
	TransportEncryptionService transportEncryptionService;

	private static final String ENCRYPTED_REQUEST_HEADER = "X-Encrypted-Request";
	private static final String ENCRYPTED_RESPONSE_HEADER = "X-Encrypted-Response";
	private static final String ENCRYPTED_LOGIN_HEADER = "X-Encrypted-Login";

	@PostMapping(value = RouteConstants.CREATE_USER, consumes = "application/json")
	// @CacheEvict(value = "userByParentId", allEntries = true)
	public ResponseEntity<Object> masterSignup(@Valid @RequestBody EXUser requestData) {

		log.info("inside masterSignup");
		log.info(EXConstants.LOG_REQUEST + " - " + requestData);
		ResponseBean rbean = new ResponseBean();
		EXUser usersession = com.exchange.security.AuthContext.getCurrentUser();
		if (usersession != null) {
			if (usersession.getTransactionPasswordAllowed() ? requestData.getParentPassword().equals(usersession.getTransactionPassword()) 
					: requestData.getParentPassword().toLowerCase()
					.equalsIgnoreCase(usersession.getPassword().toLowerCase())) {
				rbean = exUserService.masterSignup(requestData, usersession);
				if (rbean.getType().equals("error"))
					return new ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST);
				else return new ResponseEntity<Object>(rbean, HttpStatus.OK);
			} else {
				log.info(EXConstants.passwordNotOk);
				rbean.setMessage(usersession.getTransactionPasswordAllowed()? EXConstants.INVALID_TRANSACTION_PASSWORD : EXConstants.passwordNotOk);
				rbean.setType("error");
				rbean.setTitle("Oops...");
			}

		}

		return new ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST);

	}

	private ResponseEntity<Object> userListInternal(String parentid, Integer usertype, Boolean active, String type,
			Boolean isaccountclosed) {
		log.info("inside userList");
		DecimalFormat df = new DecimalFormat("#0.00");
		ArrayList<EXUser> list = new ArrayList<EXUser>();
		EXUser usersession = com.exchange.security.AuthContext.getCurrentUser();

		ArrayList<EXUser> master = new ArrayList<EXUser>();
		ArrayList<EXUser> totalList = new ArrayList<EXUser>();
		ArrayList<EXUser> client = new ArrayList<EXUser>();
		LinkedHashMap<String, Object> hm = new LinkedHashMap<String, Object>();
		LinkedHashMap<String, Object> hm1 = new LinkedHashMap<String, Object>();
		DecimalFormat df1 = new DecimalFormat("#0");

		if (usersession != null) {
			list = exUserService.getUserByAparentId(parentid, active, usertype, type, usersession.getId(),isaccountclosed);
			EXUser userbean = new EXUser();
			try {
				BigDecimal creditRef = new BigDecimal("0.0");
				BigDecimal availableBalance = new BigDecimal("0.0");
				Double uplineAmount = 0.0;
				Double availableBalanceWithPnl = 0.0;
				Double profitLoss = 0.0;
				Double balance = 0.0;
				if (list.size() > 0) {
					
					List<Integer> userIdListForCasioBetLock = new ArrayList<>();
					List<String> endUserList = new ArrayList<>();
					List<Integer> parentList = new ArrayList<>();
					for (EXUser bean : list) {
						userIdListForCasioBetLock.add(bean.getId());
						if (bean.getUsertype() == 3) endUserList.add(bean.getUserid());
						else parentList.add(bean.getId());
					}
					List<CasinoBetLoack> casinoLockList = casinoBetLockRepo.findByUseridIn(userIdListForCasioBetLock);
					Map<Integer, CasinoBetLoack> useridWiseCasinoLock = new HashMap<>();
					for (CasinoBetLoack casinoLockSingle : casinoLockList) {
						useridWiseCasinoLock.put(casinoLockSingle.getUserid(), casinoLockSingle);
					}
					
					Map<String, Double> endUserExposureMap = new HashMap<>();
					if (endUserList.size() > 0)
					 endUserExposureMap = nativeQueryDao.userCurrentExpoBulk(endUserList.stream()
				                .map(e -> "'" + e + "'")
				                .collect(Collectors.joining(", ")));
					
					Map<Integer, Double> downLineOccpyBalanceMap = new HashMap<>();
					if (parentList.size() > 0)
						downLineOccpyBalanceMap = userDao.downlineOccupyBalanceForUserList(parentList.toString());
					for (EXUser bean : list) {
						
                       if (bean.getUsertype() != 6) {

							if (bean.getUsertype() == 3) {

								bean.setCurrentExpo(nativeQueryDao.userCurrentExpo(bean.getUserid()));

//								bean.setAvailableBalanceWithPnl((bean.getAvailableBalance().doubleValue()
//										- nativeQueryDao.userCurrentExpo(bean.getUserid()))
//										+ bean.getAvailableBalanceWithPnl());
								
//								bean.setAvailableBalanceWithPnl((bean.getAvailableBalance().doubleValue()
//										- endUserExposureMap.getOrDefault(bean.getUserid(), 0.0))
//										+ bean.getAvailableBalanceWithPnl());
								
								bean.setAvailableBalanceWithPnl(Double.valueOf(df.format((bean.getAvailableBalance().doubleValue()
										- endUserExposureMap.getOrDefault(bean.getUserid(), 0.0))
										+ bean.getAvailableBalanceWithPnl())));
								bean.setUplineAmount(Double.valueOf(df1.format(bean.getUplineAmount())));
								bean.setAvailableBalance(new BigDecimal(Double.valueOf(df1.format(bean.getAvailableBalanceWithPnl())).toString()));
								bean.setBalance(Double.valueOf(df1.format(bean.getAvailableBalanceWithPnl().doubleValue())));
//								bean.setvCasinoLock();
//								bean.setlCasinoLock();
//								CasinoBetLoack cBetLoackbean = casinoBetLockRepo.findByUserid(bean.getId());
//								CasinoBetLoack cBetLoackbean = useridWiseCasinoLock.get(bean.getId());
							//	System.out.println(bean.getUserid() +"Id==>"+bean.getId());
//								if(cBetLoackbean!=null) {
//									if(cBetLoackbean.getTabletype().equalsIgnoreCase("B")) {
//										bean.setvCasinoLock(true);
//										bean.setlCasinoLock(true);
//									}else if(cBetLoackbean.getTabletype().equalsIgnoreCase("L")) {
//										bean.setvCasinoLock(false);
//										bean.setlCasinoLock(true);
//									}if(cBetLoackbean.getTabletype().equalsIgnoreCase("V")) {
//										bean.setvCasinoLock(true);
//										bean.setlCasinoLock(false);
//									}
//								}else {
//									bean.setvCasinoLock(false);
//									bean.setlCasinoLock(false);
//								}
								client.add(bean);
								
							} else {
								if(bean.getHisabkitabtype() ==1) {
									bean.setBalance(bean.getAvailableBalance().doubleValue());
									
								}else {
									bean.setBalance(bean.getAvailableBalance().doubleValue()+bean.getAvailableBalanceWithPnl());
									
								}
								
								//bean.setAvailableBalanceWithPnl(Double.valueOf(df1.format(userDao.downlineOccupyBalance(bean.getId().toString()))));
								bean.setAvailableBalanceWithPnl(Double.valueOf(df1.format(downLineOccpyBalanceMap.getOrDefault(bean.getId(), 0.0))));
								
								if(bean.getHisabkitabtype() ==1) {
									bean.setUplineAmount(Double.valueOf(df1.format(-bean.getUplineAmount())));
									
								}else {
									bean.setUplineAmount(Double.valueOf(df1.format(bean.getUplineAmount())));
									
								}
								bean.setAvailableBalance(
										bean.getCreditRef().add(new BigDecimal(bean.getUplineAmount())));
//								bean.setAvailableBalanceWithPnl(0d);
								
//								CasinoBetLoack cBetLoackbean = casinoBetLockRepo.findByUserid(bean.getId());
//								CasinoBetLoack cBetLoackbean = useridWiseCasinoLock.get(bean.getId());
						//		System.out.println(bean.getUserid());
//								if(cBetLoackbean!=null) {
//									if(cBetLoackbean.getTabletype().equalsIgnoreCase("B")) {
//										bean.setvCasinoLock(true);
//										bean.setlCasinoLock(true);
//									}else if(cBetLoackbean.getTabletype().equalsIgnoreCase("L")) {
//										bean.setvCasinoLock(false);
//										bean.setlCasinoLock(true);
//									}if(cBetLoackbean.getTabletype().equalsIgnoreCase("V")) {
//										bean.setvCasinoLock(true);
//										bean.setlCasinoLock(false);
//									}
//								}else {
//									bean.setvCasinoLock(false);
//									bean.setlCasinoLock(false);
//								}
								
								master.add(bean);
								
								
							}

							creditRef = creditRef.add(bean.getCreditRef());
							availableBalance = availableBalance.add(bean.getAvailableBalance());
							uplineAmount = uplineAmount + bean.getUplineAmount();
							availableBalanceWithPnl = availableBalanceWithPnl + bean.getAvailableBalanceWithPnl();
//							availableBalanceWithPnl = 0d;
							balance = balance + bean.getBalance().doubleValue();

						}
                       
					}
					
					userbean.setCreditRef(creditRef);
					userbean.setAvailableBalance(availableBalance);
					userbean.setId(usersession.getId());
					userbean.setUplineAmount(uplineAmount);
					userbean.setAvailableBalanceWithPnl(Double.valueOf(df1.format(availableBalanceWithPnl)));
//					userbean.setAvailableBalanceWithPnl(0d);
					userbean.setBalance(balance);
					totalList.add(userbean);
					totalList.addAll(master);
					hm1.put("master", master);
					hm1.put("client", client);
					hm1.put("total", totalList);

					hm.put("data", hm1);
					hm.put("status", "Success");
					return new ResponseEntity<Object>(hm, HttpStatus.OK);

				} else {

					hm1.put("master", master);

					hm.put("data", hm1);
					hm.put("status", "Success");
					return new ResponseEntity<Object>(hm, HttpStatus.OK);

				}
			} catch (Exception e) {
				//log.error("an exception was thrown", e);
				e.printStackTrace();
			}

		}

		return new ResponseEntity<Object>(HttpStatus.NO_CONTENT);

	}

	@RequestMapping(value = "/user", method = RequestMethod.POST, consumes = "application/json")
	public ResponseEntity<Object> userListByPayload(@RequestBody String rawBody) {
		try {
			HashMap<String, Object> body = parseAndDecryptPayload(rawBody);
			if (body == null) {
				return new ResponseEntity<Object>(HttpStatus.BAD_REQUEST);
			}
			Object parentObj = body.get("parentid");
			Object userTypeObj = body.get("usertype");
			if (parentObj == null || userTypeObj == null) {
				return new ResponseEntity<Object>(HttpStatus.BAD_REQUEST);
			}
			String parentid = String.valueOf(parentObj);
			Integer usertype = Integer.valueOf(String.valueOf(userTypeObj));
			Boolean active = body.get("active") == null ? Boolean.TRUE
					: Boolean.valueOf(String.valueOf(body.get("active")));
			String type = body.get("type") == null ? "All" : String.valueOf(body.get("type"));
			Boolean isaccountclosed = body.get("isaccountclosed") == null ? Boolean.FALSE
					: Boolean.valueOf(String.valueOf(body.get("isaccountclosed")));
			return userListInternal(parentid, usertype, active, type, isaccountclosed);
		} catch (Exception e) {
			log.error("JWT verification or decryption failed", e);
			return new ResponseEntity<Object>(HttpStatus.UNAUTHORIZED);
		}
	}

	@RequestMapping(value = "/user/{usertype}", method = RequestMethod.GET)
	public ResponseEntity<Object> userListWithoutParent(@PathVariable("usertype") Integer usertype,
			@RequestParam Boolean active, @RequestParam String type, @RequestParam Boolean isaccountclosed) {
		EXUser usersession = com.exchange.security.AuthContext.getCurrentUser();
		if (usersession == null) {
			return new ResponseEntity<Object>(HttpStatus.UNAUTHORIZED);
		}
		return userListInternal(usersession.getId().toString(), usertype, active, type, isaccountclosed);
	}

//	@Transactional
	@PutMapping(RouteConstants.ACCOUNT_LOCK + "/{id}")
	public ResponseEntity<Object> accountLock(@PathVariable("id") Integer id) {
		log.info("inside accountLock - id: " + id);
		ResponseBean rbean = new ResponseBean();
		if (null == id || id <= 0) {
			rbean.setMessage("Somthing went wrong!");
			rbean.setType("error");
			rbean.setTitle("Oops...");
			return new ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST);
		}
		
		EXUser sessionUser = null;
		if (null != com.exchange.security.AuthContext.getCurrentUser())
			sessionUser = com.exchange.security.AuthContext.getCurrentUser();
		if (null == sessionUser || null == sessionUser.getUserid() 
				|| sessionUser.getUserid().length() == 0) {
			rbean.setMessage("Somthing went wrong!");
			rbean.setType("error");
			rbean.setTitle("Oops...");
			return new ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST);
		}
		
		EXUser ubean = userRepo.findByid(id);
		if (null == ubean) {
			rbean.setMessage("Invalid User Detail");
			rbean.setType("error");
			rbean.setTitle("Oops...");
			return new ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST);
		}
		if (!ubean.getParentid().equals(sessionUser.getId() + "")) {
			rbean.setMessage("Invalid User Detail");
			rbean.setType("error");
			rbean.setTitle("Oops...");
			return new ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST);
		}
		
		ubean.setAccountlock(true);
		if (null != userRepo.save(ubean)) {
			rbean.setMessage("Account Locked success fully!");
			rbean.setType("success");
			rbean.setTitle("Success");
			return new ResponseEntity<Object>(rbean, HttpStatus.OK);
		} else {
			rbean.setMessage("Unable To Lock User");
			rbean.setType("error");
			rbean.setTitle("Oops...");
			return new ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST);
		}
		
//		if (id != null) {
//			try {
//
//				
//				if (ubean.getUsertype() == 5) {
//					ArrayList<EXUser> userbeanlist = userRepo.findBySubadminid(id.toString());
//					for (EXUser bean : userbeanlist) {
//						bean.setAccountlock(true);
//						/*rediesdao.deleteUserById(bean.getUserid());*/
//					}
//				} else if (ubean.getUsertype() == 0) {
//					ArrayList<EXUser> userbeanlist = userRepo.findBySupermasterid(id.toString());
//					for (EXUser bean : userbeanlist) {
//						bean.setAccountlock(true);
//						/*rediesdao.deleteUserById(bean.getUserid());*/
//					}
//				} else if (ubean.getUsertype() == 1) {
//					ArrayList<EXUser> userbeanlist = userRepo.findByMasterid(id.toString());
//					for (EXUser bean : userbeanlist) {
//						bean.setAccountlock(true);
//						/*rediesdao.deleteUserById(bean.getUserid());*/
//					}
//				} else if (ubean.getUsertype() == 2) {
//					ArrayList<EXUser> userbeanlist = userRepo.findByDealerid(id.toString());
//					for (EXUser bean : userbeanlist) {
//						bean.setAccountlock(true);
//						/*rediesdao.deleteUserById(bean.getUserid());*/
//					}
//				} else if (ubean.getUsertype() == 3) {
//					ubean.setAccountlock(true);
//					userRepo.save(ubean);
//					/*rediesdao.deleteUserById(ubean.getUserid());*/
//				}
//
//				rbean.setMessage("Account Locked success fully!");
//				rbean.setType("success");
//				rbean.setTitle("Success");
//				return new ResponseEntity<Object>(rbean, HttpStatus.OK);
//
//			} catch (Exception e) {
//				e.printStackTrace();
//			}
//			rbean.setMessage("Somthing went wrong!");
//			rbean.setType("error");
//			rbean.setTitle("Oops...");
//		}
//
//		rbean.setMessage("Somthing went wrong!");
//		rbean.setType("error");
//		rbean.setTitle("Oops...");
		

	}

	@RequestMapping(value = RouteConstants.ACCOUNT_LOCK, method = {RequestMethod.PUT, RequestMethod.POST}, consumes = "application/json")
	public ResponseEntity<Object> accountLockByPayload(@RequestBody String rawBody) {
		try {
			HashMap<String, Object> body = parseAndDecryptPayload(rawBody);
			if (body == null || body.get("id") == null) {
				return new ResponseEntity<Object>(HttpStatus.BAD_REQUEST);
			}
			Integer id = Integer.valueOf(String.valueOf(body.get("id")));
			return accountLock(id);
		} catch (Exception e) {
			log.error("JWT verification or decryption failed", e);
			return new ResponseEntity<Object>(HttpStatus.UNAUTHORIZED);
		}
	}

//	@Transactional
	@PutMapping(RouteConstants.ACCOUNT_UNLOCK + "/{id}")
	public ResponseEntity<Object> accountUnLock(@PathVariable("id") Integer id) {
		log.info("inside accountUnLock - id: " + id);
		ResponseBean rbean = new ResponseBean();
		if (null == id || id <= 0) {
			rbean.setMessage("Somthing went wrong!");
			rbean.setType("error");
			rbean.setTitle("Oops...");
			return new ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST);
		}
		
		EXUser sessionUser = null;
		if (null != com.exchange.security.AuthContext.getCurrentUser())
			sessionUser = com.exchange.security.AuthContext.getCurrentUser();
		if (null == sessionUser || null == sessionUser.getUserid() 
				|| sessionUser.getUserid().length() == 0) {
			rbean.setMessage("Somthing went wrong!");
			rbean.setType("error");
			rbean.setTitle("Oops...");
			return new ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST);
		}
		
		EXUser ubean = userRepo.findByid(id);
		if (null == ubean) {
			rbean.setMessage("Invalid User Detail");
			rbean.setType("error");
			rbean.setTitle("Oops...");
			return new ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST);
		}
		if (!ubean.getParentid().equals(sessionUser.getId() + "")) {
			rbean.setMessage("Invalid User Detail");
			rbean.setType("error");
			rbean.setTitle("Oops...");
			return new ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST);
		}
		ubean.setAccountlock(false);
		if (null != userRepo.save(ubean)) {
			rbean.setMessage("Account Un Locked success fully!");
			rbean.setType("success");
			rbean.setTitle("Success");
			return new ResponseEntity<Object>(rbean, HttpStatus.OK);
		} else {
			rbean.setMessage("Unable To Lock User");
			rbean.setType("error");
			rbean.setTitle("Oops...");
			return new ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST);
		}
//		if (id != null) {
//
//			EXUser ubean = userRepo.findByid(id);
//			try {
//
//				if (ubean.getUsertype() == 5) {
//					ArrayList<EXUser> userbeanlist = userRepo.findBySubadminid(id.toString());
//					for (EXUser bean : userbeanlist) {
//						bean.setAccountlock(false);
//						/*rediesdao.deleteUserById(bean.getUserid());*/
//					}
//				} else if (ubean.getUsertype() == 0) {
//					ArrayList<EXUser> userbeanlist = userRepo.findBySupermasterid(id.toString());
//					for (EXUser bean : userbeanlist) {
//						bean.setAccountlock(false);
//						/*rediesdao.deleteUserById(bean.getUserid());*/
//					}
//				} else if (ubean.getUsertype() == 1) {
//					ArrayList<EXUser> userbeanlist = userRepo.findByMasterid(id.toString());
//					for (EXUser bean : userbeanlist) {
//						bean.setAccountlock(false);
//						/*rediesdao.deleteUserById(bean.getUserid());*/
//					}
//				} else if (ubean.getUsertype() == 2) {
//					ArrayList<EXUser> userbeanlist = userRepo.findByDealerid(id.toString());
//					for (EXUser bean : userbeanlist) {
//						bean.setAccountlock(false);
//						/*rediesdao.deleteUserById(bean.getUserid());*/
//					}
//				} else if (ubean.getUsertype() == 3) {
//					ubean.setAccountlock(false);
//					userRepo.save(ubean);
//					/*rediesdao.deleteUserById(ubean.getUserid());*/
//				}
//
//				rbean.setMessage("Account Un Locked success fully!");
//				rbean.setType("success");
//				rbean.setTitle("Success");
//				return new ResponseEntity<Object>(rbean, HttpStatus.OK);
//
//			} catch (Exception e) {
//				e.printStackTrace();
//			}
//			rbean.setMessage("Somthing went wrong!");
//			rbean.setType("error");
//			rbean.setTitle("Oops...");
//		}

//		rbean.setMessage("Somthing went wrong!");
//		rbean.setType("error");
//		rbean.setTitle("Oops...");
//		return new ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST);

	}

	@RequestMapping(value = RouteConstants.ACCOUNT_UNLOCK, method = {RequestMethod.PUT, RequestMethod.POST}, consumes = "application/json")
	public ResponseEntity<Object> accountUnLockByPayload(@RequestBody String rawBody) {
		try {
			HashMap<String, Object> body = parseAndDecryptPayload(rawBody);
			if (body == null || body.get("id") == null) {
				return new ResponseEntity<Object>(HttpStatus.BAD_REQUEST);
			}
			Integer id = Integer.valueOf(String.valueOf(body.get("id")));
			return accountUnLock(id);
		} catch (Exception e) {
			log.error("JWT verification or decryption failed", e);
			return new ResponseEntity<Object>(HttpStatus.UNAUTHORIZED);
		}
	}

	@Transactional
	@RequestMapping(value = "/chipCredit", method = RequestMethod.POST, consumes = "application/json")
	public ResponseEntity<Object> chipCredit(@RequestBody HashMap<String, String> requestData) {
		log.info("inside chipCredit");
		log.info(EXConstants.LOG_REQUEST + " " + requestData);
		EXUser usersession = com.exchange.security.AuthContext.getCurrentUser();
		ResponseBean rbean = new ResponseBean();

		if (usersession != null) {

			try {
				
				Integer amt =Integer.parseInt(requestData.get("chips"));
				if(amt>0) {
					if (usersession.getTransactionPasswordAllowed() ? requestData.get("password").equals(usersession.getTransactionPassword())  :
						requestData.get("password").toLowerCase()
							.equalsIgnoreCase(usersession.getPassword().toLowerCase())) {

						EXUser parentbean = userRepo.findByid(Integer.parseInt(requestData.get("parentid")));
						if (parentbean != null) {

							EXUser childbean = userRepo.findByUserid(requestData.get("userid"));
							HashMap<String, Object> hm1 = new HashMap<String, Object>();

							hm1.put("amount", Double.parseDouble(requestData.get("chips")));
							hm1.put("parentuserid", parentbean.getUserid());
							hm1.put("childuserid", childbean.getUserid());
							hm1.put("descreption",
									"Chip Credited By " + parentbean.getUserid() + " To " + childbean.getUserid()+"==>"+requestData.get("descreption"));
							hm1.put("parentid", usersession.getId());
							hm1.put("childid", childbean.getId());
							hm1.put("type", EXConstants.Balance);
							hm1.put("newuser", "no");
							hm1.put("fromto", usersession.getUserid() + " To " + childbean.getUserid());

							String message1 = mysqlProcedureDao.chipCredit(hm1);

							if (message1.equalsIgnoreCase(EXConstants.Success)) {
								rbean.setMessage("Chip Credited Successfully..!");
								rbean.setType("success");
								rbean.setTitle("Success");
							} else {
								rbean.setMessage(message1);
								rbean.setType("error");
								rbean.setTitle("Oops...");
							}

						}
					} else {
						rbean.setMessage(usersession.getTransactionPasswordAllowed()? EXConstants.INVALID_TRANSACTION_PASSWORD : EXConstants.passwordNotOk);
						rbean.setType("error");
						rbean.setTitle("Oops...");
					}
				}else {
					rbean.setMessage("Please enter Valid Amount..");
					rbean.setType("error");
					rbean.setTitle("Oops...");
				}
				

				return new ResponseEntity<Object>(rbean, HttpStatus.OK);

			} catch (Exception e) {
				e.printStackTrace();
				return new ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST);

			}

		} else {
			rbean.setMessage("Please Login to Continue!");
			rbean.setType("error");
			rbean.setTitle("Oops...");

		}

		return new ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST);

	}

	@Transactional
	@RequestMapping(value = "chipWithdraw", method = RequestMethod.POST, consumes = "application/json")
	public ResponseEntity<Object> chipWithdraw(@RequestBody HashMap<String, String> requestData) {
		log.info("inside chipWithdraw");
		log.info(EXConstants.LOG_REQUEST + " " + requestData);
		EXUser user = com.exchange.security.AuthContext.getCurrentUser();
		ResponseBean rbean = new ResponseBean();

		
		try {
			if (user != null) {

				Integer amt =Integer.parseInt(requestData.get("chips"));
				if(amt>0) {
				if (user.getTransactionPasswordAllowed() ? requestData.get("password").toString().equals(user.getTransactionPassword()) :
					requestData.get("password").toLowerCase().equalsIgnoreCase(user.getPassword().toLowerCase())) {

					EXUser childbean = userRepo.findByUserid(requestData.get("userid"));
					EXUser parentbean = userRepo.findByid(Integer.parseInt(requestData.get("parentid")));
					HashMap<String, Object> hm1 = new HashMap<String, Object>();

					hm1.put("amount", Double.parseDouble(requestData.get("chips")));
					hm1.put("parentuserid", parentbean.getUserid());
					hm1.put("childuserid", childbean.getUserid());
					hm1.put("descreption", "Chip Withdraw By " + parentbean.getUserid() + " To " + childbean.getUserid()+"==>"+requestData.get("descreption"));
					hm1.put("parentid", parentbean.getId());
					hm1.put("childid", childbean.getId());
					hm1.put("type", EXConstants.Balance);
					hm1.put("fromto", childbean.getUserid() + " To " + childbean.getUserid());

					Thread.sleep(1000);
					String message1 = mysqlProcedureDao.chipWithdraw(hm1);

					if (message1.equalsIgnoreCase(EXConstants.Success)) {
						rbean.setMessage("Chip Withdraw Successfully..!");
						rbean.setType("success");
						rbean.setTitle("Success");
					} else {
						rbean.setMessage(message1);
						rbean.setType("error");
						rbean.setTitle("Oops...");
					}
				} else {
					rbean.setMessage(user.getTransactionPasswordAllowed()? EXConstants.INVALID_TRANSACTION_PASSWORD : EXConstants.passwordNotOk);
					rbean.setType("error");
					rbean.setTitle("Oops...");
				}
			}else {
					rbean.setMessage("Please enter Valid Amount..");
					rbean.setType("error");
					rbean.setTitle("Oops...");
				}
				return new ResponseEntity<Object>(rbean, HttpStatus.OK);

			} else {

				rbean.setMessage("Please Login to Continue!");
				rbean.setType("error");
				rbean.setTitle("Oops...");
			}
			rbean.setMessage("Somthing went wrong!");
			rbean.setType("error");
			rbean.setTitle("Oops...");
		}catch(Exception e) {
			e.printStackTrace();
			
		}
		

		return new ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST);
	}

	// comment my sql
	/*
	 * @RequestMapping(value = "/editOneClickBet", method = RequestMethod.POST)
	 * public ResponseEntity<Object> editOneClickBet(@RequestBody OneClickBetting
	 * user = com.exchange.security.AuthContext.getCurrentUser(); EXUser userbean = new EXUser();
	 * ResponseBean rbean = new ResponseBean();
	 * 
	 * if (user != null) {
	 * 
	 * userbean = userRepo.findByUserid(user.getUserid()); if (userbean != null) {
	 * userbean.setBetting(oneClickBetting);
	 * 
	 * if (userRepo.save(userbean) != null) {
	 * rbean.setMessage("Bets Update Successfully!"); rbean.setType("success");
	 * rbean.setTitle("Success"); return new ResponseEntity<Object>(rbean,
	 * HttpStatus.OK); } } else { rbean.setMessage("Somthing went wrong!");
	 * rbean.setType("error"); rbean.setTitle("Oops..."); return new
	 * ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST); } }
	 * rbean.setMessage("Please Login to Continue!"); rbean.setType("error");
	 * rbean.setTitle("Oops..."); return new ResponseEntity<Object>(rbean,
	 * HttpStatus.BAD_REQUEST); }
	 */

	@RequestMapping(value = "/checkUserLogin")
	public ResponseEntity<Object> checkUserLogin(HttpServletRequest req) throws UnknownHostException, SocketException {
		// req = InetAddress.getLocalHost();
		log.info("inside checkUserLogin");
		log.info(EXConstants.LOG_REQUEST + " " + req);
		ResponseBean rbean = new ResponseBean();
		EXUser user = com.exchange.security.AuthContext.getCurrentUser();
		String authSessionId = (String) request.getAttribute("authSessionId");
		ModelAndView model = new ModelAndView();
		Calendar calendar = new GregorianCalendar();
		TimeZone timeZone = calendar.getTimeZone();
		SimpleDateFormat dateFormater = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

		if (user != null && authSessionId != null && !authSessionId.isBlank()) {
			EXUserLogin userip = userLoginRepo.findByUseridAndSessionid(user.getUserid(), authSessionId);
			if (userip != null) {
				return new ResponseEntity<Object>(HttpStatus.OK);
			}
		}

		rbean.setMessage("Please Login to Continue!");
		rbean.setType("error");
		rbean.setTitle("Oops...");
		model.addObject("result", rbean);

		return new ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST);
	}

	@RequestMapping(value = "/getParentChildBalance/{childId}/{parentId}/{type}", method = RequestMethod.GET)
	public ResponseEntity<Object> getParentChildBalance(@PathVariable("childId") String childId,
			@PathVariable("parentId") String parentId, @PathVariable("type") String type) {
		log.info("inside getUserAccDetails");
		EXUser parentbean;
		EXUser childbean;
		EXUser usersession = com.exchange.security.AuthContext.getCurrentUser();
		DecimalFormat df = new DecimalFormat("#0.00");

		if (usersession != null) {
			parentbean = userRepo.findByUserid(usersession.getUserid());
			childbean = userRepo.findByUserid(childId);
			if (type.equalsIgnoreCase("o")) {
				parentbean.setAvailableBalanceWithPnl(
						parentbean.getAvailableBalance().doubleValue() + parentbean.getAvailableBalanceWithPnl());
				parentbean.setAvailableBalance(parentbean.getAvailableBalance());

			} else {
				parentbean.setAvailableBalanceWithPnl(parentbean.getAvailableBalance().doubleValue());
				parentbean.setAvailableBalance(parentbean.getAvailableBalance());

			}

			if (childbean.getUsertype() == 3) {
				LinkedHashMap<String, Object> map = userLibDao.getUserDetail(childbean.getUserid(), type);
				if (type.equalsIgnoreCase("lenadena")) {
					childbean.setAvailableBalanceWithPnl(childbean.getUplineAmount());

				} else {
					childbean.setAvailableBalanceWithPnl(Double.valueOf(map.get("balance").toString()));

				}

			} else {
				LinkedHashMap<String, Object> map = userLibDao.getUserDetail(childbean.getUserid(), type);
				if (type.equalsIgnoreCase("lenadena")) {
					childbean.setAvailableBalanceWithPnl(-childbean.getUplineAmount());

				} else {
					childbean.setAvailableBalanceWithPnl(childbean.getAvailableBalance().doubleValue());

				}

			}

			LinkedHashMap<String, Object> hm = new LinkedHashMap<String, Object>();

			hm.put("availableBalanceParentPnl", df.format(parentbean.getAvailableBalanceWithPnl()));
			hm.put("availableBalanceParent", df.format(parentbean.getAvailableBalance()));
			hm.put("availableBalanceChild", df.format(childbean.getAvailableBalanceWithPnl()));
			hm.put("availableBcreditRefChild", df.format(childbean.getCreditRef()));
			return new ResponseEntity<Object>(hm, HttpStatus.OK);

		}
		return new ResponseEntity<Object>(HttpStatus.NO_CONTENT);
	}

	@RequestMapping(value = "/getParentChildBalance", method = RequestMethod.POST, consumes = "application/json")
	public ResponseEntity<Object> getParentChildBalanceByPayload(@RequestBody String rawBody) {
		try {
			HashMap<String, Object> body = parseAndDecryptPayload(rawBody);
			if (body == null || body.get("childId") == null || body.get("parentId") == null || body.get("type") == null) {
				return new ResponseEntity<Object>(HttpStatus.BAD_REQUEST);
			}
			String childId = String.valueOf(body.get("childId"));
			String parentId = String.valueOf(body.get("parentId"));
			String type = String.valueOf(body.get("type"));
			return getParentChildBalance(childId, parentId, type);
		} catch (Exception e) {
			log.error("JWT verification or decryption failed", e);
			return new ResponseEntity<Object>(HttpStatus.UNAUTHORIZED);
		}
	}

	@RequestMapping(value = "/user/{parentid}/{usertype}", method = RequestMethod.POST, consumes = "application/json")
	public ResponseEntity<Object> userListPost(@PathVariable("parentid") String parentid,
			@PathVariable("usertype") Integer usertype, @RequestBody HashMap<String, Object> body) {
		Boolean active = Boolean.TRUE;
		String type = "All";
		Boolean isaccountclosed = Boolean.FALSE;
		if (body != null) {
			Object activeObj = body.get("active");
			if (activeObj != null) {
				active = Boolean.valueOf(String.valueOf(activeObj));
			}
			Object typeObj = body.get("type");
			if (typeObj != null && !String.valueOf(typeObj).isBlank()) {
				type = String.valueOf(typeObj);
			}
			Object closedObj = body.get("isaccountclosed");
			if (closedObj != null) {
				isaccountclosed = Boolean.valueOf(String.valueOf(closedObj));
			}
		}
		return userListInternal(parentid, usertype, active, type, isaccountclosed);
	}

	@RequestMapping(value = "/getParentChildBalanceSettlement/{childId}/{parentId}/{type}", method = RequestMethod.GET)
	public ResponseEntity<Object> getParentChildBalanceSettlement(@PathVariable("childId") String childId,
			@PathVariable("parentId") String parentId, @PathVariable("type") String type) {
		log.info("inside getUserAccDetails");
		EXUser parentbean;
		EXUser childbean;
		EXUser usersession = com.exchange.security.AuthContext.getCurrentUser();
		DecimalFormat df = new DecimalFormat("#0.00");

		if (usersession != null) {
			parentbean = userRepo.findByUserid(usersession.getUserid());
			childbean = userRepo.findByUserid(childId);
			if (type.equalsIgnoreCase("lenadena")) {
				parentbean.setAvailableBalanceWithPnl(
						parentbean.getAvailableBalance().doubleValue() + parentbean.getAvailableBalanceWithPnl());
				parentbean.setAvailableBalance(parentbean.getAvailableBalance());

			} else {
				parentbean.setAvailableBalanceWithPnl(parentbean.getAvailableBalance().doubleValue());
				parentbean.setAvailableBalance(parentbean.getAvailableBalance());

			}

			if (childbean.getUsertype() == 3) {
				LinkedHashMap<String, Object> map = userLibDao.getUserDetail(childbean.getUserid(), type);
				if (type.equalsIgnoreCase("lenadena")) {
					childbean.setAvailableBalanceWithPnl(childbean.getUplineAmount());

				} else {
					childbean.setAvailableBalanceWithPnl(Double.valueOf(map.get("balance").toString()));

				}

			} else {
				LinkedHashMap<String, Object> map = userLibDao.getUserDetail(childbean.getUserid(), type);
				if (type.equalsIgnoreCase("lenadena")) {
					childbean.setAvailableBalanceWithPnl(-childbean.getUplineAmount());

				} else {
					childbean.setAvailableBalanceWithPnl(childbean.getAvailableBalance().doubleValue());

				}

			}

			LinkedHashMap<String, Object> hm = new LinkedHashMap<String, Object>();

			hm.put("availableBalanceParentPnl", df.format(parentbean.getAvailableBalanceWithPnl()));
			hm.put("availableBalanceParent", df.format(parentbean.getAvailableBalance()));
			hm.put("availableBalanceChild", df.format(childbean.getAvailableBalanceWithPnl()));
			hm.put("availableBcreditRefChild", df.format(childbean.getCreditRef()));
			return new ResponseEntity<Object>(hm, HttpStatus.OK);

		}
		return new ResponseEntity<Object>(HttpStatus.NO_CONTENT);
	}
	/*
	 * @RequestMapping(value = "/getParentChildBalance/{childId}/{parentId}", method
	 * = RequestMethod.GET) public ResponseEntity<Object>
	 * getUserAccDetails(@PathVariable("childId") String
	 * childId,@PathVariable("parentId") String parentId) { EXUser parentbean;
	 * usersession = com.exchange.security.AuthContext.getCurrentUser(); DecimalFormat df = new
	 * DecimalFormat("#0.00");
	 * 
	 * if (usersession != null) { parentbean =
	 * userRepo.findByUserid(childId); if(parentbean.getUsertype() ==3){
	 * parentbean.setAvailableBalanceWithPnl(parentbean.getAvailableBalance().
	 * doubleValue());
	 * 
	 * }else{
	 * parentbean.setAvailableBalanceWithPnl(parentbean.getAvailableBalance().
	 * doubleValue()+(-nativeQueryDao.profitLossByUserIdWithOutSettlement(parentbean
	 * .getUserid()).getUplineAmount()));
	 * 
	 * }
	 * 
	 * 
	 * if(childbean.getUsertype() ==3){
	 * childbean.setAvailableBalanceWithPnl(childbean.getAvailableBalance().
	 * doubleValue());
	 * 
	 * }else{ childbean.setAvailableBalanceWithPnl(childbean.getAvailableBalance().
	 * doubleValue()+(-nativeQueryDao.profitLossByUserIdWithOutSettlement(childbean.
	 * getUserid()).getUplineAmount());
	 * 
	 * }
	 * 
	 * 
	 * LinkedHashMap<String, Object> hm = new LinkedHashMap<String, Object>();
	 * 
	 * hm.put("availableBalanceParent",
	 * df.format(parentbean.getAvailableBalanceWithPnl()));
	 * hm.put("availableBalanceChild",
	 * df.format(childbean.getAvailableBalanceWithPnl()));
	 * hm.put("availableBcreditRefChild", df.format(childbean.getCreditRef()));
	 * return new ResponseEntity<Object>(hm, HttpStatus.OK);
	 * 
	 * 
	 * 
	 * } return new ResponseEntity<Object>(HttpStatus.NO_CONTENT); }
	 */

	@RequestMapping(value = "addChipToAdmin", method = RequestMethod.POST, consumes = "application/json")
	public ResponseEntity<Object> addChipToAdmin(@RequestBody String rawBody) {
		HashMap<String, String> requestData;
		try {
			requestData = readTransportRequestBody(rawBody, HashMap.class, false);
		} catch (Exception ex) {
			ResponseBean invalidPayload = new ResponseBean();
			invalidPayload.setMessage("Invalid encrypted request payload");
			invalidPayload.setType("error");
			invalidPayload.setTitle("Oops...");
			return new ResponseEntity<Object>(invalidPayload, HttpStatus.BAD_REQUEST);
		}
		log.info("inside addChipToAdmin");
		log.info(EXConstants.LOG_REQUEST + " " + requestData);
		BigDecimal bg1;
		ResponseBean rbean = new ResponseBean();
		EXUser userbean = null;
		EXUser usersession = com.exchange.security.AuthContext.getCurrentUser();

		Calendar calendar = new GregorianCalendar();
		TimeZone timeZone = calendar.getTimeZone();
		if (usersession != null) {
			if (usersession.getPassword().equalsIgnoreCase(requestData.get("parentPassword"))) {
				userbean = userRepo.findByUserid(usersession.getUserid());
				if (userbean == null) {
					rbean.setMessage("User not Found");
					rbean.setType("error");
					rbean.setTitle("Oops...");
					return new ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST);
				} else {
					// nativeQueryDao.updateUserAvailableBalance(userbean.getId(),
					// requestData.getAvailableBalance());

					HashMap<String, Object> hm1 = new HashMap<String, Object>();

					hm1.put("amount", Double.parseDouble(requestData.get("chips")));
					hm1.put("parentuserid", usersession.getUserid());
					hm1.put("childuserid", usersession.getUserid());
					hm1.put("descreption",
							"Chip Credited By " + usersession.getUserid() + " To " + usersession.getUserid());
					hm1.put("parentid", usersession.getId());
					hm1.put("childid", usersession.getId());
					hm1.put("type", EXConstants.Balance);
					hm1.put("fromto", usersession.getUserid() + " To " + usersession.getUserid());
					hm1.put("newuser", "no");
					String message1 = mysqlProcedureDao.chipCredit(hm1);

					if (message1.equalsIgnoreCase(EXConstants.Success)) {
						rbean.setMessage("Chip Credited Successfully..!");
						rbean.setType("success");
						rbean.setTitle("Success");
					} else {
						rbean.setMessage(message1);
						rbean.setType("error");
						rbean.setTitle("Oops...");
					}

					return transportResponse(rbean, HttpStatus.OK);
				}
			} else {
				rbean.setMessage(EXConstants.passwordNotOk);
				rbean.setType("error");
				rbean.setTitle("Oops...");
				return transportResponse(rbean, HttpStatus.OK);
			}
		}

		rbean.setMessage("User not Found");
		rbean.setType("error");
		rbean.setTitle("Oops...");
		return new ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST);

	}

	@RequestMapping(value = "/getLoginTime", method = RequestMethod.GET)
	public ResponseEntity<Object> getLoginTime() {
		log.info("inside getLoginTime");
		EXUser usersession = com.exchange.security.AuthContext.getCurrentUser();
		Calendar calendar = new GregorianCalendar();
		if (usersession != null) {
			UserIp user = userIpRepo.findByuserid(usersession.getId().toString().toString());
			user.setLastlogin(String.valueOf(dtUtil.convTimeZone2((user.getLastlogin()), "GMT", "GMT+5:30")));

			return new ResponseEntity<Object>(user.getLastlogin(), HttpStatus.OK);
		} else {
			return new ResponseEntity<Object>(HttpStatus.NO_CONTENT);
		}

	}

	@RequestMapping(value = "/getUserDetail/{userid}/{childtype}", method = RequestMethod.GET)
	public ResponseEntity<Object> getUserDetail(@PathVariable("userid") String userid,
			@PathVariable("childtype") Integer childtype) {
		log.info("inside getUserDetail");
		ResponseBean responseBean = new ResponseBean();
		EXUser user = null;

		EXUser usersession = com.exchange.security.AuthContext.getCurrentUser();

		if (usersession != null) {
			user = userRepo.findByid(Integer.parseInt(userid));
			if (user != null) {
				return new ResponseEntity<Object>(user, HttpStatus.OK);
			}
		}

		responseBean.setMessage("Something went wrong");
		responseBean.setType("error");
		responseBean.setTitle("Oops...");
		return new ResponseEntity<Object>(responseBean, HttpStatus.BAD_REQUEST);
	}

	@RequestMapping(value = "/getUserDetail", method = RequestMethod.POST, consumes = "application/json")
	public ResponseEntity<Object> getUserDetailByPayload(@RequestBody String rawBody) {
		try {
			HashMap<String, Object> body = parseAndDecryptPayload(rawBody);
			if (body == null || body.get("userid") == null || body.get("childtype") == null) {
				return new ResponseEntity<Object>(HttpStatus.BAD_REQUEST);
			}
			String userid = String.valueOf(body.get("userid"));
			Integer childtype = Integer.valueOf(String.valueOf(body.get("childtype")));
			return getUserDetail(userid, childtype);
		} catch (Exception e) {
			log.error("JWT verification or decryption failed", e);
			return new ResponseEntity<Object>(HttpStatus.UNAUTHORIZED);
		}
	}

	/*
	 * @RequestMapping(value = "/updatePartnership", method = RequestMethod.POST)
	 * public ResponseEntity<Object> updatePartnership(@RequestBody
	 * adminPartnership = Double.valueOf(partnership.get("adminPartnership"));
	 * Double masterPartnership =
	 * Double.valueOf(partnership.get("masterPartnership")); //Integer total =
	 * Integer.parseInt(partnership.get("total")); Integer parenttype =
	 * Integer.parseInt(partnership.get("parenttype")); Integer childtype =
	 * Integer.parseInt(partnership.get("childtype")); Double downlinemaxpartnership
	 * = Double.valueOf(partnership.get("downlinemaxpartnership"));
	 * 
	 * if (usersession != null) {
	 * 
	 * 
	 * EXUser user1 = new EXUser(); user1 =
	 * userRepo.findByid(Integer.parseInt(partnership.get("master")));
	 * 
	 * if(parenttype == 4) {
	 * 
	 * if(user1!=null){
	 * 
	 * ArrayList<EXUser> supermaster =
	 * userRepo.findByParentidAndActive(user1.getId().toString(),true);
	 * if(masterPartnership<downlinemaxpartnership){
	 * 
	 * rbean.setMessage("Please Decrease Downline Partnership");
	 * rbean.setType("error"); rbean.setTitle("Oops..."); return new
	 * ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST); }
	 * 
	 * ArrayList<ExMatchOddsBet> betlist =
	 * placebetrepository.findBySubadminidAndIsactive(user1.getId().toString(),true)
	 * ;
	 * 
	 * if(betlist.size()>0){ for(ExMatchOddsBet usrbean :betlist){
	 * rbean.setMessage("Please Clear Net Exposore of user "+usrbean.getUsername()
	 * +" to Change Partnership"); rbean.setType("error");
	 * rbean.setTitle("Oops..."); return new ResponseEntity<Object>(rbean,
	 * HttpStatus.BAD_REQUEST);
	 * 
	 * } }
	 * 
	 * 
	 * 
	 * if(supermaster.size()>0){
	 * 
	 * user1.setAdminpartership(BigDecimal.valueOf(adminPartnership));
	 * user1.setSubadminpartnership(BigDecimal.valueOf(masterPartnership));
	 * userRepo.save(user1);
	 * 
	 * for(EXUser bean :supermaster){
	 * 
	 * if(bean.getUsertype()==0){
	 * 
	 * bean.setAdminpartership(BigDecimal.valueOf(adminPartnership));
	 * bean.setSubadminpartnership(BigDecimal.valueOf(masterPartnership).subtract(
	 * bean.getSupermastepartnership())); userRepo.save(bean);
	 * 
	 * ArrayList<EXUser> master
	 * =userRepo.findByParentidAndActive(bean.getId().toString(),true);
	 * 
	 * if(master.size()>0){ for(EXUser masterbean :master){
	 * 
	 * if(masterbean.getUsertype()==1){
	 * 
	 * masterbean.setAdminpartership(BigDecimal.valueOf(adminPartnership));
	 * masterbean.setSubadminpartnership(BigDecimal.valueOf(masterPartnership).
	 * subtract(masterbean.getSupermastepartnership().add(masterbean.
	 * getMasterpartership()))); userRepo.save(masterbean);
	 * 
	 * ArrayList<EXUser> dealer
	 * =userRepo.findByParentidAndActive(masterbean.getId().toString(),true);
	 * if(dealer.size()>0){
	 * 
	 * for(EXUser dealbean : dealer){ if(dealbean.getUsertype() ==2){
	 * 
	 * dealbean.setAdminpartership(BigDecimal.valueOf(adminPartnership));
	 * dealbean.setSubadminpartnership(BigDecimal.valueOf(masterPartnership).
	 * subtract(dealbean.getSupermastepartnership().add(dealbean.getMasterpartership
	 * ()).add(dealbean.getDelearpartership()))); userRepo.save(dealbean);
	 * 
	 * ArrayList<EXUser> userlist
	 * =userRepo.findByParentidAndActive(dealbean.getId().toString(),true);
	 * if(userlist.size()>0){ for(EXUser userbean : userlist){
	 * 
	 * userbean.setAdminpartership(BigDecimal.valueOf(adminPartnership));
	 * userbean.setSubadminpartnership(BigDecimal.valueOf(masterPartnership).
	 * subtract(userbean.getSupermastepartnership().add(userbean.getMasterpartership
	 * ()).add(userbean.getDelearpartership()))); userRepo.save(userbean); } }
	 * }else{ dealbean.setAdminpartership(BigDecimal.valueOf(adminPartnership));
	 * dealbean.setSubadminpartnership(BigDecimal.valueOf(masterPartnership).
	 * subtract(dealbean.getSupermastepartnership().add(dealbean.getMasterpartership
	 * ()))); userRepo.save(dealbean); }
	 * 
	 * }
	 * 
	 * }
	 * 
	 * }else if(masterbean.getUsertype()==2){
	 * 
	 * masterbean.setAdminpartership(BigDecimal.valueOf(adminPartnership));
	 * masterbean.setSubadminpartnership(BigDecimal.valueOf(masterPartnership).
	 * subtract(masterbean.getSupermastepartnership().add(masterbean.
	 * getDelearpartership()))); userRepo.save(masterbean);
	 * 
	 * ArrayList<EXUser> client
	 * =userRepo.findByParentidAndUsertypeAndActive(masterbean.getId().toString(),3,
	 * true);{ if(client.size()>0){ for(EXUser clientbean :client){
	 * 
	 * clientbean.setAdminpartership(BigDecimal.valueOf(adminPartnership));
	 * clientbean.setSubadminpartnership(BigDecimal.valueOf(masterPartnership).
	 * subtract(clientbean.getDelearpartership().add(clientbean.
	 * getSupermastepartnership()))); userRepo.save(clientbean); }
	 * 
	 * } }
	 * 
	 * 
	 * 
	 * }else if(masterbean.getUsertype()==3){
	 * 
	 * masterbean.setAdminpartership(BigDecimal.valueOf(adminPartnership));
	 * masterbean.setSubadminpartnership(BigDecimal.valueOf(masterPartnership).
	 * subtract(masterbean.getSupermastepartnership())); userRepo.save(masterbean);
	 * }
	 * 
	 * }
	 * 
	 * }else{
	 * 
	 * if(BigDecimal.valueOf(masterPartnership).compareTo(bean.
	 * getSupermastepartnership()) ==0){
	 * bean.setSubadminpartnership(bean.getSupermastepartnership().subtract(
	 * BigDecimal.valueOf(masterPartnership)));
	 * bean.setAdminpartership(BigDecimal.valueOf(adminPartnership));
	 * userRepo.save(bean);
	 * 
	 * user1.setAdminpartership(BigDecimal.valueOf(adminPartnership));
	 * user1.setSubadminpartnership(BigDecimal.valueOf(masterPartnership));
	 * userRepo.save(user1);
	 * 
	 * }else if(BigDecimal.valueOf(masterPartnership).compareTo(bean.
	 * getSupermastepartnership()) == 1){
	 * bean.setSubadminpartnership(BigDecimal.valueOf(masterPartnership).subtract(
	 * bean.getSupermastepartnership()));
	 * bean.setAdminpartership(BigDecimal.valueOf(adminPartnership));
	 * userRepo.save(bean);
	 * 
	 * user1.setAdminpartership(BigDecimal.valueOf(adminPartnership));
	 * user1.setSubadminpartnership(BigDecimal.valueOf(masterPartnership));
	 * userRepo.save(user1);
	 * 
	 * } } } if(bean.getUsertype()==1){
	 * 
	 * bean.setAdminpartership(BigDecimal.valueOf(adminPartnership));
	 * bean.setSubadminpartnership(BigDecimal.valueOf(masterPartnership).subtract(
	 * bean.getMasterpartership())); userRepo.save(bean);
	 * 
	 * ArrayList<EXUser> dealer
	 * =userRepo.findByParentidAndActive(bean.getId().toString(),true);
	 * if(dealer.size()>0){ for(EXUser dealerbean :dealer){
	 * if(dealerbean.getUsertype() ==2){
	 * 
	 * dealerbean.setAdminpartership(BigDecimal.valueOf(adminPartnership));
	 * dealerbean.setSubadminpartnership(BigDecimal.valueOf(masterPartnership).
	 * subtract(dealerbean.getMasterpartership().add(dealerbean.getDelearpartership(
	 * )))); userRepo.save(dealerbean);
	 * 
	 * 
	 * ArrayList<EXUser> client
	 * =userRepo.findByParentidAndUsertypeAndActive(dealerbean.getId().toString(),3,
	 * true);{ if(client.size()>0){ for(EXUser clientbean :client){
	 * clientbean.setAdminpartership(BigDecimal.valueOf(adminPartnership));
	 * clientbean.setSubadminpartnership(BigDecimal.valueOf(masterPartnership).
	 * subtract(clientbean.getMasterpartership().add(clientbean.getDelearpartership(
	 * )))); userRepo.save(clientbean);
	 * 
	 * }
	 * 
	 * } } }else if(dealerbean.getUsertype() ==3){
	 * 
	 * dealerbean.setAdminpartership(BigDecimal.valueOf(adminPartnership));
	 * dealerbean.setSubadminpartnership(BigDecimal.valueOf(masterPartnership).
	 * subtract(dealerbean.getMasterpartership())); userRepo.save(dealerbean); }
	 * 
	 * 
	 * } }
	 * 
	 * }
	 * 
	 * if(bean.getUsertype()==2){
	 * 
	 * bean.setAdminpartership(BigDecimal.valueOf(adminPartnership));
	 * bean.setSubadminpartnership(BigDecimal.valueOf(masterPartnership).subtract(
	 * bean.getDelearpartership())); userRepo.save(bean);
	 * 
	 * ArrayList<EXUser> client
	 * =userRepo.findByParentidAndUsertypeAndActive(bean.getId().toString(),3,true);
	 * { if(client.size()>0){ for(EXUser clientbean :client){
	 * 
	 * clientbean.setAdminpartership(BigDecimal.valueOf(adminPartnership));
	 * clientbean.setSubadminpartnership(BigDecimal.valueOf(masterPartnership).
	 * subtract(clientbean.getDelearpartership())); userRepo.save(clientbean); }
	 * 
	 * } } } if(bean.getUsertype()==3){
	 * bean.setAdminpartership(BigDecimal.valueOf(adminPartnership));
	 * bean.setSubadminpartnership(BigDecimal.valueOf(masterPartnership));
	 * userRepo.save(bean); } } }else{
	 * user1.setAdminpartership(BigDecimal.valueOf(adminPartnership));
	 * user1.setSubadminpartnership(BigDecimal.valueOf(masterPartnership));
	 * userRepo.save(user1); } }
	 * 
	 * 
	 * }else if(parenttype ==5 && childtype ==0 ) {
	 * 
	 * 
	 * ArrayList<ExMatchOddsBet> betlist =
	 * placebetrepository.findBysupermasteridAndIsactive(user1.getId().toString(),
	 * true);
	 * 
	 * if(betlist.size()>0){ for(ExMatchOddsBet usrbean :betlist){
	 * rbean.setMessage("Please Clear Net Exposore of user "+usrbean.getUsername()
	 * +" to Change Partnership"); rbean.setType("error");
	 * rbean.setTitle("Oops..."); return new ResponseEntity<Object>(rbean,
	 * HttpStatus.BAD_REQUEST);
	 * 
	 * } }
	 * 
	 * 
	 * if(masterPartnership<downlinemaxpartnership){
	 * 
	 * rbean.setMessage("Please Decrease Downline Partnership");
	 * rbean.setType("error"); rbean.setTitle("Oops..."); return new
	 * ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST); } if(user1!=null){
	 * 
	 * user1.setSubadminpartnership(BigDecimal.valueOf(adminPartnership));
	 * user1.setSupermastepartnership(BigDecimal.valueOf(masterPartnership));
	 * userRepo.save(user1);
	 * 
	 * ArrayList<EXUser> master =
	 * userRepo.findByParentidAndActive(user1.getId().toString(),true);
	 * 
	 * if(master.size()>0){
	 * 
	 * for(EXUser masterbean : master){
	 * 
	 * if(masterbean.getUsertype()==1){
	 * 
	 * masterbean.setSubadminpartnership(BigDecimal.valueOf(adminPartnership));
	 * masterbean.setSupermastepartnership(BigDecimal.valueOf(masterPartnership).
	 * subtract(masterbean.getMasterpartership())); userRepo.save(masterbean);
	 * 
	 * ArrayList<EXUser> dealer
	 * =userRepo.findByParentidAndActive(masterbean.getId().toString(),true);
	 * if(dealer.size()>0){ for(EXUser dealerbean :dealer){
	 * if(dealerbean.getUsertype() ==2){
	 * 
	 * dealerbean.setSubadminpartnership(BigDecimal.valueOf(adminPartnership));
	 * dealerbean.setSupermastepartnership(BigDecimal.valueOf(masterPartnership).
	 * subtract(dealerbean.getMasterpartership().add(dealerbean.getDelearpartership(
	 * )))); userRepo.save(dealerbean);
	 * 
	 * 
	 * ArrayList<EXUser> client
	 * =userRepo.findByParentidAndUsertypeAndActive(dealerbean.getId().toString(),3,
	 * true);{ if(client.size()>0){ for(EXUser clientbean :client){
	 * clientbean.setSubadminpartnership(BigDecimal.valueOf(adminPartnership));
	 * clientbean.setSupermastepartnership(BigDecimal.valueOf(masterPartnership).
	 * subtract(clientbean.getMasterpartership().add(clientbean.getDelearpartership(
	 * )))); userRepo.save(clientbean);
	 * 
	 * }
	 * 
	 * } } }else if(dealerbean.getUsertype() ==3){
	 * 
	 * dealerbean.setSubadminpartnership(BigDecimal.valueOf(adminPartnership));
	 * dealerbean.setSupermastepartnership(BigDecimal.valueOf(masterPartnership).
	 * subtract(dealerbean.getMasterpartership())); userRepo.save(dealerbean); }
	 * 
	 * 
	 * } }
	 * 
	 * }else if(masterbean.getUsertype()==2){
	 * 
	 * 
	 * masterbean.setSubadminpartnership(BigDecimal.valueOf(adminPartnership));
	 * masterbean.setSupermastepartnership(BigDecimal.valueOf(masterPartnership).
	 * subtract(masterbean.getDelearpartership())); userRepo.save(masterbean);
	 * 
	 * ArrayList<EXUser> client
	 * =userRepo.findByParentidAndUsertypeAndActive(masterbean.getId().toString().
	 * toString(),3,true);{ if(client.size()>0){ for(EXUser clientbean :client){
	 * 
	 * clientbean.setSubadminpartnership(BigDecimal.valueOf(adminPartnership));
	 * clientbean.setSupermastepartnership(BigDecimal.valueOf(masterPartnership).
	 * subtract(clientbean.getDelearpartership())); userRepo.save(clientbean); }
	 * 
	 * } }
	 * 
	 * }else if(masterbean.getUsertype() == 3){
	 * masterbean.setSubadminpartnership(BigDecimal.valueOf(adminPartnership));
	 * masterbean.setSupermastepartnership(BigDecimal.valueOf(masterPartnership));
	 * userRepo.save(masterbean); } } }else{
	 * user1.setSubadminpartnership(BigDecimal.valueOf(adminPartnership));
	 * user1.setSupermastepartnership(BigDecimal.valueOf(masterPartnership));
	 * 
	 * } }
	 * 
	 * } else if(parenttype ==5 && childtype ==1 ) {
	 * 
	 * ArrayList<ExMatchOddsBet> betlist =
	 * placebetrepository.findByMasteridAndIsactive(user1.getId().toString(),true);
	 * 
	 * if(betlist.size()>0){ for(ExMatchOddsBet usrbean :betlist){
	 * rbean.setMessage("Please Clear Net Exposore of user "+usrbean.getUsername()
	 * +" to Change Partnership"); rbean.setType("error");
	 * rbean.setTitle("Oops..."); return new ResponseEntity<Object>(rbean,
	 * HttpStatus.BAD_REQUEST);
	 * 
	 * } }
	 * 
	 * 
	 * if(masterPartnership<downlinemaxpartnership){
	 * 
	 * rbean.setMessage("Please Decrease Downline Partnership");
	 * rbean.setType("error"); rbean.setTitle("Oops..."); return new
	 * ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST); } if(user1!=null){
	 * 
	 * user1.setSubadminpartnership(BigDecimal.valueOf(adminPartnership));
	 * user1.setMasterpartership(BigDecimal.valueOf(masterPartnership));
	 * userRepo.save(user1);
	 * 
	 * ArrayList<EXUser> dealerlist =
	 * userRepo.findByParentidAndActive(user1.getId().toString(),true);
	 * 
	 * if(dealerlist.size()>0){
	 * 
	 * for(EXUser dealer : dealerlist){
	 * 
	 * if(dealer.getUsertype()==2){
	 * 
	 * 
	 * dealer.setSubadminpartnership(BigDecimal.valueOf(adminPartnership));
	 * dealer.setMasterpartership(BigDecimal.valueOf(masterPartnership).subtract(
	 * dealer.getDelearpartership())); userRepo.save(dealer);
	 * 
	 * ArrayList<EXUser> client
	 * =userRepo.findByParentidAndUsertypeAndActive(dealer.getId().toString(),3,true
	 * );{ if(client.size()>0){ for(EXUser clientbean :client){
	 * 
	 * clientbean.setSubadminpartnership(BigDecimal.valueOf(adminPartnership));
	 * clientbean.setMasterpartership(BigDecimal.valueOf(masterPartnership).subtract
	 * (clientbean.getDelearpartership())); userRepo.save(clientbean); }
	 * 
	 * } }
	 * 
	 * }else if(dealer.getUsertype() == 3){
	 * dealer.setSubadminpartnership(BigDecimal.valueOf(adminPartnership));
	 * dealer.setMasterpartership(BigDecimal.valueOf(masterPartnership));
	 * userRepo.save(dealer); } } }else{
	 * user1.setSubadminpartnership(BigDecimal.valueOf(adminPartnership));
	 * user1.setMasterpartership(BigDecimal.valueOf(masterPartnership));
	 * 
	 * } }
	 * 
	 * 
	 * } else if(parenttype ==5 && childtype ==2 ) {
	 * 
	 * 
	 * ArrayList<ExMatchOddsBet> betlist =
	 * placebetrepository.findByDealeridAndIsactive(user1.getId().toString(),true);
	 * 
	 * if(betlist.size()>0){ for(ExMatchOddsBet usrbean :betlist){
	 * rbean.setMessage("Please Clear Net Exposore of user "+usrbean.getUsername()
	 * +" to Change Partnership"); rbean.setType("error");
	 * rbean.setTitle("Oops..."); return new ResponseEntity<Object>(rbean,
	 * HttpStatus.BAD_REQUEST);
	 * 
	 * } }
	 * 
	 * BigDecimal total = new BigDecimal("0.0"); total = user1.getAdminpartership();
	 * 
	 * if(masterPartnership > new BigDecimal("100").subtract(total).doubleValue()){
	 * 
	 * rbean.setMessage("Please Decrease Downline Partnership");
	 * rbean.setType("error"); rbean.setTitle("Oops..."); return new
	 * ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST); }
	 * 
	 * if(user1!=null){
	 * 
	 * user1.setSubadminpartnership(BigDecimal.valueOf(adminPartnership));
	 * user1.setDelearpartership(BigDecimal.valueOf(masterPartnership));
	 * userRepo.save(user1);
	 * 
	 * ArrayList<EXUser> userlist =
	 * userRepo.findByParentidAndActive(user1.getId().toString(),true);
	 * 
	 * if(userlist.size()>0){
	 * 
	 * for(EXUser userbean :userlist){
	 * userbean.setSubadminpartnership(BigDecimal.valueOf(adminPartnership));
	 * userbean.setDelearpartership(BigDecimal.valueOf(masterPartnership));
	 * userRepo.save(userbean); } }
	 * 
	 * } } else if(parenttype ==0 && childtype ==1) {
	 * 
	 * ArrayList<ExMatchOddsBet> betlist =
	 * placebetrepository.findByMasteridAndIsactive(user1.getId().toString(),true);
	 * 
	 * if(betlist.size()>0){ for(ExMatchOddsBet usrbean :betlist){
	 * rbean.setMessage("Please Clear Net Exposore of user "+usrbean.getUsername()
	 * +" to Change Partnership"); rbean.setType("error");
	 * rbean.setTitle("Oops..."); return new ResponseEntity<Object>(rbean,
	 * HttpStatus.BAD_REQUEST);
	 * 
	 * } }
	 * 
	 * 
	 * 
	 * if(masterPartnership<downlinemaxpartnership){
	 * 
	 * rbean.setMessage("Please Decrease Downline Partnership");
	 * rbean.setType("error"); rbean.setTitle("Oops..."); return new
	 * ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST); } if(user1!=null){
	 * 
	 * user1.setSupermastepartnership(BigDecimal.valueOf(adminPartnership));
	 * user1.setMasterpartership(BigDecimal.valueOf(masterPartnership));
	 * userRepo.save(user1);
	 * 
	 * ArrayList<EXUser> dealerlist =
	 * userRepo.findByParentidAndActive(user1.getId().toString(),true);
	 * 
	 * if(dealerlist.size()>0){
	 * 
	 * for(EXUser dealer : dealerlist){
	 * 
	 * if(dealer.getUsertype()==2){
	 * 
	 * 
	 * dealer.setSupermastepartnership(BigDecimal.valueOf(adminPartnership));
	 * dealer.setMasterpartership(BigDecimal.valueOf(masterPartnership).subtract(
	 * dealer.getDelearpartership())); userRepo.save(dealer);
	 * 
	 * ArrayList<EXUser> client
	 * =userRepo.findByParentidAndUsertypeAndActive(dealer.getId().toString(),3,true
	 * );{ if(client.size()>0){ for(EXUser clientbean :client){
	 * 
	 * clientbean.setSupermastepartnership(BigDecimal.valueOf(adminPartnership));
	 * clientbean.setMasterpartership(BigDecimal.valueOf(masterPartnership).subtract
	 * (clientbean.getDelearpartership())); userRepo.save(clientbean); }
	 * 
	 * } }
	 * 
	 * }else if(dealer.getUsertype() == 3){
	 * dealer.setSupermastepartnership(BigDecimal.valueOf(adminPartnership));
	 * dealer.setMasterpartership(BigDecimal.valueOf(masterPartnership));
	 * userRepo.save(dealer); } } }else{
	 * user1.setSupermastepartnership(BigDecimal.valueOf(adminPartnership));
	 * user1.setMasterpartership(BigDecimal.valueOf(masterPartnership));
	 * 
	 * } }
	 * 
	 * } else if(parenttype ==0 && childtype ==2) {
	 * 
	 * 
	 * ArrayList<ExMatchOddsBet> betlist =
	 * placebetrepository.findByDealeridAndIsactive(user1.getId().toString(),true);
	 * 
	 * if(betlist.size()>0){ for(ExMatchOddsBet usrbean :betlist){
	 * rbean.setMessage("Please Clear Net Exposore of user "+usrbean.getUsername()
	 * +" to Change Partnership"); rbean.setType("error");
	 * rbean.setTitle("Oops..."); return new ResponseEntity<Object>(rbean,
	 * HttpStatus.BAD_REQUEST);
	 * 
	 * } }
	 * 
	 * 
	 * BigDecimal total = new BigDecimal("0.0"); total =
	 * user1.getAdminpartership().add(user1.getSubadminpartnership());
	 * 
	 * if(masterPartnership > new BigDecimal("100").subtract(total).doubleValue()){
	 * 
	 * rbean.setMessage("Please Decrease Downline Partnership");
	 * rbean.setType("error"); rbean.setTitle("Oops..."); return new
	 * ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST); }
	 * 
	 * if(user1!=null){
	 * 
	 * user1.setSupermastepartnership(BigDecimal.valueOf(adminPartnership));
	 * user1.setDelearpartership(BigDecimal.valueOf(masterPartnership));
	 * userRepo.save(user1);
	 * 
	 * ArrayList<EXUser> userlist =
	 * userRepo.findByParentidAndActive(user1.getId().toString(),true);
	 * 
	 * if(userlist.size()>0){
	 * 
	 * for(EXUser userbean :userlist){
	 * userbean.setSupermastepartnership(BigDecimal.valueOf(adminPartnership));
	 * userbean.setDelearpartership(BigDecimal.valueOf(masterPartnership));
	 * userRepo.save(userbean); } }
	 * 
	 * }
	 * 
	 * } else if(parenttype ==1) {
	 * 
	 * ArrayList<ExMatchOddsBet> betlist =
	 * placebetrepository.findByMasteridAndIsactive(user1.getId().toString(),true);
	 * 
	 * if(betlist.size()>0){ for(ExMatchOddsBet usrbean :betlist){
	 * rbean.setMessage("Please Clear Net Exposore of user "+usrbean.getUsername()
	 * +" to Change Partnership"); rbean.setType("error");
	 * rbean.setTitle("Oops..."); return new ResponseEntity<Object>(rbean,
	 * HttpStatus.BAD_REQUEST);
	 * 
	 * } } BigDecimal total = new BigDecimal("0.0"); total =
	 * user1.getAdminpartership().add(user1.getSubadminpartnership().add(user1.
	 * getSupermastepartnership()));
	 * 
	 * if(masterPartnership > new BigDecimal("100").subtract(total).doubleValue()){
	 * 
	 * rbean.setMessage("Please Decrease Downline Partnership");
	 * rbean.setType("error"); rbean.setTitle("Oops..."); return new
	 * ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST); } if(user1!=null){
	 * 
	 * user1.setMasterpartership(BigDecimal.valueOf(adminPartnership));
	 * user1.setDelearpartership(BigDecimal.valueOf(masterPartnership));
	 * userRepo.save(user1);
	 * 
	 * ArrayList<EXUser> userlist =
	 * userRepo.findByParentidAndActive(user1.getId().toString(),true);
	 * 
	 * if(userlist.size()>0){
	 * 
	 * for(EXUser userbean :userlist){
	 * userbean.setMasterpartership(BigDecimal.valueOf(adminPartnership));
	 * userbean.setDelearpartership(BigDecimal.valueOf(masterPartnership));
	 * userRepo.save(userbean); } }
	 * 
	 * }
	 * 
	 * }
	 * 
	 * 
	 * rbean.setMessage("Updated Successfully"); rbean.setType("success");
	 * rbean.setTitle("success..."); return new ResponseEntity<Object>(rbean,
	 * HttpStatus.OK); } return new ResponseEntity<Object>(HttpStatus.BAD_REQUEST);
	 * }
	 */

	@RequestMapping(value = "/deleteUser/{id}", method = RequestMethod.DELETE)
	public ResponseEntity<Object> deleteUser(@PathVariable("id") String id) {
		log.info("inside deleteUser");
		log.info(EXConstants.LOG_REQUEST + " id: " + id);
		ResponseBean rbean = new ResponseBean();

		if (id != null) {

			EXUser user = null;
			Double liability = 0.00;

			Optional<EXUser> useroptional = userRepo.findById(Integer.parseInt(id));
			ArrayList<UserLiability> liab = marketExpoDAO.getNetExposure(id, "userid");
			if (liab.size() > 0) {
				liability = Double.valueOf(liab.get(0).getLiability());
			}

			if (liability != 0.00) {
				rbean.setMessage("Please Clear Exposure To Continue!");
				rbean.setType("error");
				rbean.setTitle("Oops...");
				return new ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST);
			}
			if (useroptional.isPresent()) {
				user = new EXUser();
				user = useroptional.get();
				if (userRepo.save(user) != null) {
					rbean.setMessage("User Deleted successfully!");
					rbean.setType("success");
					rbean.setTitle("Success");
					return new ResponseEntity<Object>(rbean, HttpStatus.OK);
				}

			}

		}

		rbean.setMessage("Somthing went wrong!");
		rbean.setType("error");
		rbean.setTitle("Oops...");
		return new ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST);
	}

	@RequestMapping(value = "/deleteUser", method = RequestMethod.POST, consumes = "application/json")
	public ResponseEntity<Object> deleteUserByPayload(@RequestBody String rawBody) {
		try {
			HashMap<String, Object> body = parseAndDecryptPayload(rawBody);
			if (body == null || body.get("id") == null) {
				return new ResponseEntity<Object>(HttpStatus.BAD_REQUEST);
			}
			return deleteUser(String.valueOf(body.get("id")));
		} catch (Exception e) {
			log.error("JWT verification or decryption failed", e);
			return new ResponseEntity<Object>(HttpStatus.UNAUTHORIZED);
		}
	}

	@RequestMapping(value = "/rollbackUser/{id}", method = RequestMethod.PUT)
	public ResponseEntity<Object> rollbackUser(@PathVariable("id") String id) {
		log.info("inside rollbackUser");
		log.info(EXConstants.LOG_REQUEST + " id: " + id);
		ResponseBean rbean = new ResponseBean();

		if (id != null) {

			EXUser user = null;

			Optional<EXUser> useroptional = userRepo.findById(Integer.parseInt(id));
			if (useroptional.isPresent()) {

				user = new EXUser();
				user = useroptional.get();
				if (userRepo.save(user) != null) {

					rbean.setMessage("User Activated successfully!");
					rbean.setType("success");
					rbean.setTitle("Success");
					return new ResponseEntity<Object>(rbean, HttpStatus.OK);
				}

			}

		}

		rbean.setMessage("Somthing went wrong!");
		rbean.setType("error");
		rbean.setTitle("Oops...");
		return new ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST);
	}

	@RequestMapping(value = "/rollbackUser", method = {RequestMethod.PUT, RequestMethod.POST}, consumes = "application/json")
	public ResponseEntity<Object> rollbackUserByPayload(@RequestBody String rawBody) {
		try {
			HashMap<String, Object> body = parseAndDecryptPayload(rawBody);
			if (body == null || body.get("id") == null) {
				return new ResponseEntity<Object>(HttpStatus.BAD_REQUEST);
			}
			return rollbackUser(String.valueOf(body.get("id")));
		} catch (Exception e) {
			log.error("JWT verification or decryption failed", e);
			return new ResponseEntity<Object>(HttpStatus.UNAUTHORIZED);
		}
	}

	@RequestMapping(value = "/getInactiveUser", method = RequestMethod.GET)
	public ResponseEntity<Object> getInactiveUser() throws JSONException {
		log.info("inside getInactiveUser");
		EXUser usersession = com.exchange.security.AuthContext.getCurrentUser();
		ArrayList<EXUser> inactiveUser = new ArrayList<>();
		if (usersession != null) {
			inactiveUser.addAll(userRepo.findByAppid(usersession.getAppid()));
		}
		JSONArray inactiveUserList = new JSONArray();
		try {
			if (!inactiveUser.isEmpty()) {
				for (int i = 0; i < inactiveUser.size(); i++) {
					JSONObject obj = new JSONObject();
					obj.put("userid", inactiveUser.get(i).getUserid());
					obj.put("mastername", userRepo.findById(Integer.parseInt(inactiveUser.get(i).getMasterid() + "")).get().getUserid());
					obj.put("dealername", userRepo.findById(Integer.parseInt(inactiveUser.get(i).getDealerid() + "")).get().getUserid());
					obj.put("id", inactiveUser.get(i).getId().toString());
					inactiveUserList.put(obj);
				}
				return new ResponseEntity<Object>(inactiveUserList.toString(), HttpStatus.OK);
			}
			return new ResponseEntity<Object>(inactiveUserList.toString(), HttpStatus.NO_CONTENT);

		} catch (Exception e) {
			// TODO: handle exception
			log.error(e.getMessage());
		}
		return new ResponseEntity<Object>(HttpStatus.BAD_REQUEST);
	}

	@RequestMapping(value = "/getUserList", method = RequestMethod.GET)
	public ResponseEntity<Object> getUserList() throws JSONException {
		log.info("inside getUserList");
		EXUser usersession = com.exchange.security.AuthContext.getCurrentUser();

		if (usersession != null) {
			JSONArray usersList = new JSONArray();
			ArrayList<EXUser> users = null;
			if (usersession.getUsertype() == 4) {
				users = userRepo.findByParentidAndUsertype(usersession.getId().toString().toString(), 5);
			} else {
				users = userRepo.findBySubadminid(usersession.getId().toString().toString());
			}

			if (!users.isEmpty()) {
				String IP = "";
				for (int i = 0; i < users.size(); i++) {
					UserIp ip = userIpRepo.findByuserid(users.get(i).getId().toString());
					if (ip != null) {
						IP = ip.getIpdetail();
					}
					JSONObject obj = new JSONObject();
					obj.put("username", users.get(i).getUsername());
					obj.put("id", users.get(i).getId().toString());
					obj.put("userid", users.get(i).getUserid());
					obj.put("ip", IP);
					obj.put("cratedon", dtUtil.convTimeZone2(users.get(i).getCreatedon(), "GMT", "GMT+5:30"));
					if (users.get(i).getUsertype() == 1) {
						obj.put("usertype", "Master");
					} else if (users.get(i).getUsertype() == 2) {
						obj.put("usertype", "Dealer");
					} else {
						obj.put("usertype", "Client");
					}

					UserIp ipdetail = userIpRepo.findByuserid(users.get(i).getId().toString());
					if (ipdetail != null) {
						if (ipdetail.getLastlogin() != null) {
							obj.put("lastlogin", dtUtil.convTimeZone2(ipdetail.getLastlogin(), "GMT", "GMT+5:30"));
						} else {
							obj.put("lastlogin", "Not Available");
						}

						if (ipdetail.getLastlogout() != null) {
							obj.put("lastlogout", dtUtil.convTimeZone2(ipdetail.getLastlogout(), "GMT", "GMT+5:30"));
						} else {
							obj.put("lastlogout", "Not Available");
						}

						if (ipdetail.getIpdetail() != null) {
							obj.put("ipaddress", ipdetail.getIpdetail());
						} else {
							obj.put("ipaddress", "Not Available");
						}

						if (ipdetail.getLogoutby() != null) {
							obj.put("logoutby", ipdetail.getLogoutby());
						} else {
							obj.put("logoutby", "Not Availble");
						}

					} else {
						obj.put("logoutby", "Not Availble");
						obj.put("ipaddress", "Not Available");
						obj.put("lastlogout", "Not Available");
						obj.put("lastlogin", "Not Available");
					}
					usersList.put(obj);
				}
				return new ResponseEntity<Object>(usersList.toString(), HttpStatus.OK);
			}
			return new ResponseEntity<Object>(HttpStatus.NO_CONTENT);
		}

		return new ResponseEntity<Object>(HttpStatus.BAD_REQUEST);
	}

	@RequestMapping(value = "/checklogoutUser")
	public ResponseEntity<Object> checklogoutUser() throws Exception {
		ResponseBean rbean = new ResponseBean();
		EXUser usersession = com.exchange.security.AuthContext.getCurrentUser();
		if (usersession == null) {
			return new ResponseEntity<Object>(HttpStatus.OK);
		}

		if (usersession.getUsertype() != 4) {
			List<EXUserLogin> activeLogin = userLoginRepo.findByUserid(usersession.getUserid());
			if (activeLogin == null || activeLogin.isEmpty()) {
				return new ResponseEntity<Object>(HttpStatus.OK);
			}
		}

		rbean.setMessage("Please Login to Continue!");
		rbean.setType("error");
		rbean.setTitle("Oops...");

		return new ResponseEntity<Object>(rbean, HttpStatus.NO_CONTENT);
	}

	@RequestMapping(value = "/setlogoutUser", method = RequestMethod.POST)
	public ResponseEntity<Object> setlogoutUser(@RequestParam String id,
			@RequestBody LinkedHashMap<String, String> logout) throws ParseException {
		log.info("inside setlogoutUser");
		log.info(EXConstants.LOG_REQUEST + " " + logout);
		ResponseBean rbean = new ResponseBean();
		Calendar calendar = new GregorianCalendar();
		TimeZone timeZone = calendar.getTimeZone();
		SimpleDateFormat dateFormater = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		ModelAndView model = new ModelAndView();
		EXUser user = userRepo.findByid(Integer.parseInt(id));
		Date endDate;
		int days = 0, hours = 0;
		EXUser usersession = com.exchange.security.AuthContext.getCurrentUser();
		String authSessionId = (String) request.getAttribute("authSessionId");

		if (user != null) {
			UserIp userip = userIpRepo.findByuserid(user.getId().toString());
			if (userip != null) {
				if (logout.get("days") != "") {
					days = Integer.parseInt(logout.get("days"));
				}
				if (logout.get("hours") != "") {
					hours = Integer.parseInt(logout.get("hours"));
				}
				userip.setLogout(true);
				if (usersession.getUsertype() != 3) {
					userip.setLogoutby("Admin");
				} else {
					if (authSessionId != null && !authSessionId.isBlank()) {
						userLoginRepo.deleteByUseridAndSessionid(usersession.getUserid(), authSessionId);
					}
					userip.setLogoutby("Self");
				}

				endDate = dateFormater.parse(
						dtUtil.convTimeZone2(dateFormater.format(new Date()), timeZone.getID().toString(), "GMT"));
				calendar.setTime(endDate);
				calendar.add(Calendar.DATE, days);
				calendar.add(Calendar.HOUR_OF_DAY, hours);
				endDate = calendar.getTime();
				userip.setLogoutduration(endDate);
				if (userIpRepo.save(userip) != null) {
					rbean.setMessage("User Logout successfully!");
					rbean.setType("success");
					rbean.setTitle("Success");
					return new ResponseEntity<Object>(rbean, HttpStatus.OK);
				}
			} else {
				return new ResponseEntity<Object>(rbean, HttpStatus.ACCEPTED);
			}
		}

		rbean.setMessage("Please Login to Continue!");
		rbean.setType("error");
		rbean.setTitle("Oops...");
		model.addObject("result", rbean);

		return new ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST);
	}

	@RequestMapping(value = "/logout")
	public ResponseEntity<Object> logout(@RequestParam String id) {
		log.info("inside logout");
		log.info(EXConstants.LOG_REQUEST + " " + id);
		ResponseBean rbean = new ResponseBean();
		Calendar calendar = new GregorianCalendar();
		TimeZone timeZone = calendar.getTimeZone();
		SimpleDateFormat dateFormater = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		ModelAndView model = new ModelAndView();
		EXUser usersession = com.exchange.security.AuthContext.getCurrentUser();
		String authSessionId = (String) request.getAttribute("authSessionId");

		if (usersession != null) {
			if (authSessionId != null && !authSessionId.isBlank()) {
				userLoginRepo.deleteByUseridAndSessionid(usersession.getUserid(), authSessionId);
				jwtTokenMongoRepository.deleteBySessionId(authSessionId);
			} else {
				userLoginRepo.deleteByUserid(usersession.getUserid());
				jwtTokenMongoRepository.deleteByUserid(usersession.getUserid());
			}
			clearAuthCookies(response);
			rbean.setMessage("Logout Successfully!");
			rbean.setType("success");
			rbean.setTitle("Success");
			return transportResponse(rbean, HttpStatus.OK);
		}

		rbean.setMessage("Please Login to Continue!");
		rbean.setType("error");
		rbean.setTitle("Oops...");
		model.addObject("result", rbean);

		return new ResponseEntity<Object>(rbean, HttpStatus.OK);
	}
	
	@RequestMapping(value = "/logoutUserFromSecureAuthPage", method = RequestMethod.POST)
	public ResponseEntity<Object> logoutUserFromSecureAuthPage() {
		if (null == com.exchange.security.AuthContext.getCurrentUser()) {
//			logout("");
			return new ResponseEntity<Object>("true", HttpStatus.OK);
		}
		return new ResponseEntity<Object>("", HttpStatus.OK);
	}

	
	/*
	 * @RequestMapping(value = "/getSecondaryBalanceById", method =
	 * RequestMethod.GET) public ResponseEntity<Object>
	 * getSecondaryBalanceById(@RequestParam Integer id) { LinkedHashMap<String,
	 * String> result = new LinkedHashMap<>(); EXUser user = userRepo.findByid(id);
	 * 
	 * if (user != null) { result.put("balance",
	 * String.valueOf(user.getSecondrybanlce())); result.put("master",
	 * String.valueOf(user.getMasterpartership())); return new
	 * ResponseEntity<Object>(result, HttpStatus.OK); }
	 * 
	 * return new ResponseEntity<Object>(HttpStatus.NO_CONTENT); }
	 */
	@RequestMapping(value = "/betLock/{id}", method = RequestMethod.POST)
	public ResponseEntity<Object> betLock(@PathVariable("id") String id) {
		log.info("inside betLock");
		log.info(EXConstants.LOG_REQUEST + " " + id);
		ResponseBean rbean = new ResponseBean();

		if (id != null) {

			EXUser user = null;

			Optional<EXUser> useroptional = userRepo.findById(Integer.parseInt(id));

			if (useroptional.isPresent()) {
				user = new EXUser();
				user = useroptional.get();
				user.setBetlock(true);
				if (userRepo.save(user) != null) {
					rbean.setMessage("User BetLocked successfully!");
					rbean.setType("success");
					rbean.setTitle("Success");
					return new ResponseEntity<Object>(rbean, HttpStatus.OK);
				}

			}

		}
		return new ResponseEntity<Object>(rbean, HttpStatus.OK);
	}

	@RequestMapping(value = "/betLock", method = RequestMethod.POST, consumes = "application/json")
	public ResponseEntity<Object> betLockByPayload(@RequestBody String rawBody) {
		try {
			HashMap<String, Object> body = parseAndDecryptPayload(rawBody);
			if (body == null || body.get("id") == null) {
				return new ResponseEntity<Object>(HttpStatus.BAD_REQUEST);
			}
			return betLock(String.valueOf(body.get("id")));
		} catch (Exception e) {
			log.error("JWT verification or decryption failed", e);
			return new ResponseEntity<Object>(HttpStatus.UNAUTHORIZED);
		}
	}

	@RequestMapping(value = "/betUnLock/{id}", method = RequestMethod.POST)
	public ResponseEntity<Object> betUnLock(@PathVariable("id") String id) {
		log.info("inside betUnLock");
		log.info(EXConstants.LOG_REQUEST + " " + id);
		ResponseBean rbean = new ResponseBean();

		if (id != null) {

			EXUser user = null;

			Optional<EXUser> useroptional = userRepo.findById(Integer.parseInt(id));

			if (useroptional.isPresent()) {
				user = new EXUser();
				user = useroptional.get();
				if (userRepo.save(user) != null) {
					rbean.setMessage("User BetUnlocked successfully!");
					rbean.setType("success");
					rbean.setTitle("Success");
					return new ResponseEntity<Object>(rbean, HttpStatus.OK);
				}

			}

		}
		return new ResponseEntity<Object>(rbean, HttpStatus.OK);
	}

	@RequestMapping(value = "/betUnLock", method = RequestMethod.POST, consumes = "application/json")
	public ResponseEntity<Object> betUnLockByPayload(@RequestBody String rawBody) {
		try {
			HashMap<String, Object> body = parseAndDecryptPayload(rawBody);
			if (body == null || body.get("id") == null) {
				return new ResponseEntity<Object>(HttpStatus.BAD_REQUEST);
			}
			return betUnLock(String.valueOf(body.get("id")));
		} catch (Exception e) {
			log.error("JWT verification or decryption failed", e);
			return new ResponseEntity<Object>(HttpStatus.UNAUTHORIZED);
		}
	}

	@RequestMapping(value = "/useraccount/{id}", method = RequestMethod.GET)
	public ResponseEntity<Object> useraccount(@PathVariable("id") Integer id) {
		log.info("inside useraccount");
		log.info(EXConstants.LOG_REQUEST + " " + id);
		ResponseBean rbean = new ResponseBean();

		if (id != null) {

			EXUser user = userRepo.findByid(id);

			if (user != null) {
				return new ResponseEntity<Object>(user, HttpStatus.OK);
			}

		}
		return new ResponseEntity<Object>(rbean, HttpStatus.OK);
	}

	@RequestMapping(value = "/useraccount", method = RequestMethod.POST, consumes = "application/json")
	public ResponseEntity<Object> useraccountByPayload(@RequestBody String rawBody) {
		try {
			HashMap<String, Object> body = parseAndDecryptPayload(rawBody);
			if (body == null || body.get("id") == null) {
				return new ResponseEntity<Object>(HttpStatus.BAD_REQUEST);
			}
			Integer id = Integer.valueOf(String.valueOf(body.get("id")));
			return useraccount(id);
		} catch (Exception e) {
			log.error("JWT verification or decryption failed", e);
			return new ResponseEntity<Object>(HttpStatus.UNAUTHORIZED);
		}
	}

	@RequestMapping(value = "/makesubadminActInct", method = RequestMethod.POST)
	public ResponseEntity<Object> makesubadminActInct(@RequestParam Integer appid) {
		log.info("inside makesubadminActInct");
		log.info(EXConstants.LOG_REQUEST + " " + appid);
		LinkedHashMap<String, String> result = new LinkedHashMap<>();
		ResponseBean rbean = new ResponseBean();
		appBean appdeatails = appBeanRepo.findByid(String.valueOf(appid));

		if (appdeatails != null) {
			if (appdeatails.getActive() == true) {
				appdeatails.setActive(false);
				appBeanRepo.save(appdeatails);
				rbean.setMessage("Site blocked successfully");
				rbean.setType("success");
				rbean.setTitle("success");

			} else {
				appdeatails.setActive(true);
				appBeanRepo.save(appdeatails);
				rbean.setMessage("Site unblocked successfully");
				rbean.setType("success");
				rbean.setTitle("success");

			}
			return new ResponseEntity<Object>(rbean, HttpStatus.OK);
		}

		rbean.setMessage("Something Went Wrong");
		rbean.setType("error");
		rbean.setTitle("Oops...");
		return new ResponseEntity<Object>(rbean, HttpStatus.NO_CONTENT);
	}

	/*
	 * @RequestMapping(value="/saveSubadminDetails",method=RequestMethod.POST)
	 * public ResponseEntity<Object> saveSubadminDetails(@RequestBody EXUser
	 * rbean = new ResponseBean(); SimpleDateFormat dateFormater = new
	 * SimpleDateFormat("yyyy-MM-dd HH:mm:ss"); Calendar calendar = new
	 * GregorianCalendar(); TimeZone timeZone = calendar.getTimeZone(); EXUser
	 * usersession =com.exchange.security.AuthContext.getCurrentUser(); if(usersession!=null) {
	 * EXUser user = userRepo.findByUserid(requestData.getUserid()); appBean
	 * appdetails = appBeanRepo.findByid(requestData.getAppid());
	 * 
	 * 
	 * appdetails.setAppname(requestData.getAppname());
	 * appdetails.setAppurl(requestData.getAppurl()); appdetails.setUpdatedon(new
	 * Date()); user.setUpdaedon(dtUtil.convTimeZone2(dateFormater.format(new
	 * Date()), timeZone.getID().toString(), "GMT"));
	 * user.setReference(requestData.getReference());
	 * user.setUsername(requestData.getUsername());
	 * user.setContact(requestData.getContact());
	 * user.setBhaotype(requestData.getBhaotype());
	 * user.setPassword(requestData.getPassword());
	 * user.setCommisiontype(requestData.getCommisiontype());
	 * user.setMobappcharge(requestData.getMobappcharge());
	 * user.setCommision(requestData.getCommision());
	 * if(user.getPrimarybalance().compareTo(requestData.getPrimarybalance()) ==0){
	 * user.setPrimarybalance(requestData.getPrimarybalance()); }else{ EXChipDetail
	 * chipdetail = new EXChipDetail(); EXChipDetail chipdetail2 = new
	 * EXChipDetail();
	 * chipdetail.setChips(Double.parseDouble(requestData.getPrimarybalance().
	 * chipdetail.setNarration("Credit limit changed for " +user.getUserid());
	 * chipdetail.setCreatedOn(new Date());
	 * chipdetail.setType(EXConstants.CrdLimit);
	 * chipdetail.setUserbalance(user.getSecondrybanlce());
	 * chipdetail.setCrdr(true);
	 * user.setPrimarybalance(requestData.getPrimarybalance());
	 * 
	 * chipdetail2.setChips(Double.parseDouble(requestData.getPrimarybalance().
	 * toString())); chipdetail2.setUserid(user.getUserid());
	 * chipdetail2.setNarration("Credit limit changed By "
	 * chipdetail2.setParentid(user.getParentid());
	 * chipdetail2.setType(EXConstants.CrdLimit);
	 * chipdetail2.setUserbalance(user.getSecondrybanlce());
	 * chipdetail2.setCrdr(true); chipdetailRepo.save(chipdetail);
	 * chipdetailRepo.save(chipdetail2);
	 * 
	 * }
	 * 
	 * 
	 * if(requestData.getLosscommision().equalsIgnoreCase("")){
	 * requestData.setLosscommision("0"); }
	 * user.setLosscommision(requestData.getLosscommision());
	 * user.setAppname(requestData.getAppname());
	 * user.setAppurl(requestData.getAppurl());
	 * user.setCommisionpercentage(requestData.getCommisionpercentage());
	 * 
	 * ArrayList<UserLiability> masterexpo =
	 * marketExpoDAO.getNetExposure(user.getUserid(),"subadminid");
	 * 
	 * if (masterexpo.size()>0) { if (masterexpo.get(0).getLiability() != 0.00) {
	 * rbean.setMessage("Please Clear Exposure To Continue!");
	 * rbean.setType("error"); rbean.setTitle("Oops..."); return new
	 * ResponseEntity<Object>(rbean, HttpStatus.OK); } }
	 * appBeanRepo.save(appdetails); userRepo.save(user);
	 * rbean.setMessage("Updated successfully"); rbean.setType("success");
	 * rbean.setTitle("success"); return new
	 * ResponseEntity<Object>(rbean,HttpStatus.OK); }
	 * 
	 * rbean.setMessage("Something went wrong"); rbean.setType("error");
	 * rbean.setTitle("opps.."); return new
	 * ResponseEntity<Object>(rbean,HttpStatus.BAD_REQUEST); }
	 */

	/*
	 * @RequestMapping(value="/saveSpMasterDetails",method=RequestMethod.POST)
	 * public ResponseEntity<Object> saveSpMasterDetails(@RequestBody EXUser
	 * rbean = new ResponseBean(); SimpleDateFormat dateFormater = new
	 * SimpleDateFormat("yyyy-MM-dd HH:mm:ss"); Calendar calendar = new
	 * GregorianCalendar(); TimeZone timeZone = calendar.getTimeZone(); EXUser
	 * usersession =com.exchange.security.AuthContext.getCurrentUser(); DecimalFormat df = new
	 * DecimalFormat("#0.00"); if(usersession!=null) { EXUser user =
	 * userRepo.findByUserid(requestData.getUserid());
	 * 
	 * 
	 * user.setUpdaedon(dtUtil.convTimeZone2(dateFormater.format(new Date()),
	 * timeZone.getID().toString(), "GMT"));
	 * 
	 * user.setReference(requestData.getReference());
	 * user.setUsername(requestData.getUsername());
	 * user.setContact(requestData.getContact());
	 * if(requestData.getPassword().length()<6){
	 * rbean.setMessage("Password should be minimum 6 digits.!");
	 * rbean.setType("error"); rbean.setTitle("Oops..."); return new
	 * ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST); }
	 * user.setPassword(requestData.getPassword());
	 * user.setMobappcharge(requestData.getMobappcharge());
	 * user.setOddsloss(requestData.getOddsloss());
	 * user.setFancyloss(requestData.getFancyloss());
	 * user.setFancywin(requestData.getFancywin());
	 * if(user.getPrimarybalance().compareTo(requestData.getPrimarybalance()) ==0){
	 * user.setPrimarybalance(requestData.getPrimarybalance()); }else{ EXChipDetail
	 * chipdetail = new EXChipDetail(); EXChipDetail chipdetail2 = new
	 * EXChipDetail();
	 * chipdetail.setChips(Double.parseDouble(requestData.getPrimarybalance().
	 * chipdetail.setNarration("Credit limit changed for " +user.getUserid());
	 * chipdetail.setCreatedOn(new Date());
	 * chipdetail.setType(EXConstants.CrdLimit);
	 * chipdetail.setUserbalance(user.getSecondrybanlce());
	 * chipdetail.setCrdr(true);
	 * user.setPrimarybalance(requestData.getPrimarybalance());
	 * 
	 * chipdetail2.setChips(Double.parseDouble(requestData.getPrimarybalance().
	 * toString())); chipdetail2.setUserid(user.getUserid());
	 * chipdetail2.setNarration("Credit limit changed By "
	 * chipdetail2.setParentid(user.getParentid());
	 * chipdetail2.setType(EXConstants.CrdLimit);
	 * chipdetail2.setUserbalance(user.getSecondrybanlce());
	 * chipdetail2.setCrdr(true); chipdetailRepo.save(chipdetail);
	 * chipdetailRepo.save(chipdetail2);
	 * 
	 * }
	 * 
	 * String searchvia = ""; String id = ""; if(user.getUsertype() == 3) { id =
	 * user.getUserid(); searchvia = "userid"; }else if(user.getUsertype() == 0) {
	 * id = user.getId().toString(); searchvia = "supermasterid"; }else
	 * if(user.getUsertype() == 1) { id = user.getId().toString(); searchvia =
	 * "masterid"; }else if(user.getUsertype() == 2) { id = user.getId().toString();
	 * searchvia = "dealerid"; } ArrayList<UserLiability> masterexpo =
	 * marketExpoDAO.getNetExposure(id,searchvia);
	 * 
	 * if (masterexpo.size()>0) { if (masterexpo.get(0).getLiability() != 0.00) {
	 * rbean.setMessage("Please Clear Exposure To Continue!");
	 * rbean.setType("error"); rbean.setTitle("Oops..."); return new
	 * ResponseEntity<Object>(rbean, HttpStatus.OK); } }
	 * 
	 * userRepo.save(user); rbean.setMessage("Updated successfully");
	 * rbean.setType("success"); rbean.setTitle("success"); return new
	 * ResponseEntity<Object>(rbean,HttpStatus.OK); }
	 * 
	 * rbean.setMessage("Something went wrong"); rbean.setType("error");
	 * rbean.setTitle("opps.."); return new
	 * ResponseEntity<Object>(rbean,HttpStatus.BAD_REQUEST); }
	 */

	@RequestMapping(value = "/takeappcharge/{eventid}", method = RequestMethod.GET)
	public ResponseEntity<Object> takeappcharge(@PathVariable("eventid") String eventid) {
		log.info("inside takeappcharge");
		log.info(EXConstants.LOG_REQUEST + " " + eventid);
		EXUser usersession = com.exchange.security.AuthContext.getCurrentUser();
		ResponseBean rbean = new ResponseBean();

		/*
		 * if(usersession!=null) { AppCharge appcharge =
		 * appchargeRepo.findByEventidAndUseridAndAppid(eventid,
		 * AppCharge newappcharge = new AppCharge();
		 * newappcharge.setEventid(eventid);
		 * 
		 * if(admin!=null && subadmin!=null) {
		 * subadmin.setSecondrybanlce(subadmin.getSecondrybanlce().subtract(BigDecimal.
		 * admin.setSecondrybanlce(admin.getSecondrybanlce().add(BigDecimal.valueOf(
		 * UpdatedList.add(admin); userRepo.saveAll(UpdatedList);
		 * 
		 * appchargeRepo.save(newappcharge); rbean.setMessage("Successfully Paid");
		 * rbean.setType("success"); rbean.setTitle("success"); return new
		 * ResponseEntity<Object>(rbean,HttpStatus.OK); }
		 * 
		 * 
		 * }else { rbean.setMessage("Already Paid"); rbean.setType("error");
		 * rbean.setTitle("opps.."); return new
		 * ResponseEntity<Object>(rbean,HttpStatus.NO_CONTENT); } }
		 */
		rbean.setMessage("Something went wrong");
		rbean.setType("error");
		rbean.setTitle("opps..");
		return new ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST);

	}

	/*
	 * @RequestMapping(value="/setOddsRange/{oddsRange}",method=RequestMethod.POST)
	 * public ResponseEntity<Object> setOddsRange(@PathVariable("oddsRange") String
	 * 
	 * if(user!=null){ user.setOddsRange(Double.parseDouble(range));
	 * if(userRepo.save(user)!=null){
	 * rbean.setMessage("Range Successfully Updated"); rbean.setType("success");
	 * rbean.setTitle("success"); return new
	 * ResponseEntity<Object>(rbean,HttpStatus.OK); } } }
	 * rbean.setMessage("Something went wrong"); rbean.setType("error");
	 * rbean.setTitle("opps.."); return new
	 * ResponseEntity<Object>(rbean,HttpStatus.BAD_REQUEST); }
	 */
	/*
	 * @RequestMapping(value="/getOddsRange",method=RequestMethod.GET) public
	 * ResponseEntity<Object> getOddsRange(){ ResponseBean rbean = new
	 * usersession = com.exchange.security.AuthContext.getCurrentUser();
	 * 
	 * if(user!=null){
	 * 
	 * return new ResponseEntity<Object>(user.getOddsRange(),HttpStatus.OK); } }
	 * return new ResponseEntity<Object>(rbean,HttpStatus.BAD_REQUEST); }
	 * 
	 */

	@RequestMapping(value = "/getAppURLList", method = RequestMethod.GET)
	public ResponseEntity<Object> getAppURLList() {
		log.info("inside getAppURLList");
		EXUser usersession = com.exchange.security.AuthContext.getCurrentUser();
		ArrayList<appBean> list = new ArrayList<>();
		if (usersession != null) {
			list = appBeanRepo.findByIsMultipleAndActive(true, true);

			// For Removing Dublicate Values
			for (int in = 0; in <= list.size() - 1; in++) {
				for (int j = list.size() - 1; j > in; j--) {
					if (list.get(j).getAppurl().trim().equalsIgnoreCase(list.get(in).getAppurl().trim())) {

						list.remove(in);
						if (in == 0) {
							j = list.size();
						}
					}
				}
			}
			// For Removing Dublicate Values
			return new ResponseEntity<Object>(list, HttpStatus.OK);

		}
		return new ResponseEntity<Object>(HttpStatus.BAD_REQUEST);
	}

	@RequestMapping(value = "/getChild/{childtype}/{downlinetype}", method = RequestMethod.GET)
	public ResponseEntity<Object> getChild(@PathVariable("childtype") Integer childtype,
			@PathVariable("downlinetype") String downlinetype) {
		log.info("inside getChild");
		EXUser usersession = com.exchange.security.AuthContext.getCurrentUser();

		ResponseBean responseBean = new ResponseBean();
		ArrayList<EXUser> userlist = new ArrayList<EXUser>();
		EXUser bean = null;
		if (usersession != null) {
			if (downlinetype.equalsIgnoreCase(EXConstants.DownLine)) {
				userlist = userRepo.findByParentidAndUsertype(usersession.getId().toString().toString(), childtype);

			}

			else {
				bean = userRepo.findByid(Integer.parseInt(usersession.getParentid()));
				if (bean != null) {
					userlist.add(bean);
				}
			}
		}
		LinkedHashMap<String, Object> hm = new LinkedHashMap<String, Object>();
		hm.put("data", userlist);
		hm.put("status", "Success");

		responseBean.setMessage("Something went wrong");
		responseBean.setType("error");
		responseBean.setTitle("Oops...");
		return new ResponseEntity<Object>(hm, HttpStatus.OK);
	}

	@RequestMapping(value = "/getChild", method = RequestMethod.POST, consumes = "application/json")
	public ResponseEntity<Object> getChildByPayload(@RequestBody String rawBody) {
		try {
			HashMap<String, Object> body = parseAndDecryptPayload(rawBody);
			if (body == null || body.get("childtype") == null || body.get("downlinetype") == null) {
				return new ResponseEntity<Object>(HttpStatus.BAD_REQUEST);
			}
			Integer childtype = Integer.valueOf(String.valueOf(body.get("childtype")));
			String downlinetype = String.valueOf(body.get("downlinetype"));
			return getChild(childtype, downlinetype);
		} catch (Exception e) {
			log.error("JWT verification or decryption failed", e);
			return new ResponseEntity<Object>(HttpStatus.UNAUTHORIZED);
		}
	}

	@RequestMapping(value = "/searchUserdetail/{userid}", method = RequestMethod.GET)
	public ResponseEntity<Object> searchUserdetail(@PathVariable("userid") String userid) {
		log.info("inside searchUserdetail");
		log.info(EXConstants.LOG_REQUEST + " " + userid);
		ResponseBean responseBean = new ResponseBean();
		EXUser user = null;

		EXUser usersession = com.exchange.security.AuthContext.getCurrentUser();
		if (usersession != null) {
			user = userRepo.findByUserid(userid);

			if (user != null) {
				if (user.getParentid().equalsIgnoreCase(usersession.getId().toString().toString())) {
					return new ResponseEntity<Object>(user, HttpStatus.OK);
				} else {
					return new ResponseEntity<Object>(HttpStatus.NO_CONTENT);
				}

			} else {
				return new ResponseEntity<Object>(HttpStatus.NO_CONTENT);
			}
		}

		responseBean.setMessage("Something went wrong");
		responseBean.setType("error");
		responseBean.setTitle("Oops...");
		return new ResponseEntity<Object>(responseBean, HttpStatus.BAD_REQUEST);
	}

	@RequestMapping(value = "/findUserType/{userid}", method = RequestMethod.GET)
	public ResponseEntity<Object> findUserType(@PathVariable("userid") String userid) {
		log.info("inside findUserType");
		log.info(EXConstants.LOG_REQUEST + " " + userid);
		ResponseBean responseBean = new ResponseBean();
		EXUser user = null;

		EXUser usersession = com.exchange.security.AuthContext.getCurrentUser();
		if (usersession != null) {
			user = userRepo.findByUserid(userid);

			if (user != null) {
				return new ResponseEntity<Object>(user, HttpStatus.OK);
			}
		}

		responseBean.setMessage("Something went wrong");
		responseBean.setType("error");
		responseBean.setTitle("Oops...");
		return new ResponseEntity<Object>(responseBean, HttpStatus.BAD_REQUEST);
	}

	@RequestMapping(value = "/getMaxPartShip", method = RequestMethod.POST)
	public ResponseEntity<Object> getMaxPartShip(@RequestBody LinkedHashMap<String, String> partnership) {
		log.info("inside getMaxPartShip");
		log.info(EXConstants.LOG_REQUEST + " " + partnership);
		EXUser usersession = com.exchange.security.AuthContext.getCurrentUser();
		BigDecimal temp = new BigDecimal("0.0");
		HashMap<String, String> hm = new HashMap<String, String>();
		if (usersession != null) {
			EXUser user1 = new EXUser();
			try {
				user1 = userRepo.findByid(Integer.parseInt(partnership.get("master")));

				if (user1 != null) {
					ArrayList<EXUser> userlist = userRepo.findByParentid(partnership.get("master"));
					EXUser bean = userRepo.findByid(Integer.parseInt(partnership.get("master")));
					if (bean != null) {

						if (bean.getUsertype() == 5) {
							hm.put("p1", bean.getAdminpartership().toString());
							hm.put("p2", bean.getSubadminpartnership().toString());

						} else if (bean.getUsertype() == 0) {
							hm.put("p1", bean.getSubadminpartnership().toString());
							hm.put("p2", bean.getSupermastepartnership().toString());
						}

						else if (bean.getUsertype() == 1) {

							if (usersession.getUsertype() == 4 && bean.getUsertype() == 1) {
								hm.put("p1", bean.getSubadminpartnership().toString());
								hm.put("p2", bean.getMasterpartership().toString());
							}

							else if (usersession.getUsertype() == 0 && bean.getUsertype() == 1) {
								hm.put("p1", bean.getSupermastepartnership().toString());
								hm.put("p2", bean.getMasterpartership().toString());
							}

							else if (usersession.getUsertype() == 5 && bean.getUsertype() == 1) {
								hm.put("p1", bean.getSubadminpartnership().toString());
								hm.put("p2", bean.getMasterpartership().toString());
							}

						} else if (bean.getUsertype() == 2) {
							if (usersession.getUsertype() == 4 && bean.getUsertype() == 2) {
								hm.put("p1", bean.getSubadminpartnership().toString());
								hm.put("p2", bean.getDelearpartership().toString());
							} else if (usersession.getUsertype() == 0 && bean.getUsertype() == 2) {
								hm.put("p1", bean.getSupermastepartnership().toString());
								hm.put("p2", bean.getDelearpartership().toString());
							} else if (usersession.getUsertype() == 1 && bean.getUsertype() == 2) {
								hm.put("p1", bean.getMasterpartership().toString());
								hm.put("p2", bean.getDelearpartership().toString());
							} else if (usersession.getUsertype() == 5 && bean.getUsertype() == 2) {
								hm.put("p1", bean.getSubadminpartnership().toString());
								hm.put("p2", bean.getDelearpartership().toString());
							}
						}

					}

					if (userlist.size() > 0) {
						for (EXUser userbean : userlist) {

							if (userbean.getUsertype() == 2) {

								if (userbean.getDelearpartership().compareTo(temp) == 1) {
									temp = userbean.getDelearpartership();
								}
							} else if (userbean.getUsertype() == 1) {

								if (userbean.getMasterpartership().compareTo(temp) == 1) {
									temp = userbean.getMasterpartership();
								}
							} else if (userbean.getUsertype() == 0) {

								if (userbean.getSupermastepartnership().compareTo(temp) == 1) {
									temp = userbean.getSupermastepartnership();
								}
							} else if (userbean.getUsertype() == 3) {
								if (userlist.size() == 1 && bean.getUsertype() == 2) {
									temp = bean.getDelearpartership();
								}
							}

						}
					}
					hm.put("partnership", temp.toString());
				}
			} catch (Exception e) {
				e.printStackTrace();
			}

		}
		return new ResponseEntity<Object>(hm, HttpStatus.OK);
	}

	@RequestMapping(value = "/minusPartnership", method = RequestMethod.POST)
	public ResponseEntity<Object> minusPartnership(@RequestBody LinkedHashMap<String, String> partnership) {
		log.info("inside minusPartnership");
		log.info(EXConstants.LOG_REQUEST + " " + partnership);
		EXUser usersession = com.exchange.security.AuthContext.getCurrentUser();
		BigDecimal masterPartnership = new BigDecimal(partnership.get("masterPartnership").toString());
		BigDecimal adminPartnershiphidden = new BigDecimal(partnership.get("adminPartnershiphidden").toString());
		BigDecimal masterPartnershiphidden = new BigDecimal(partnership.get("masterPartnershiphidden").toString());
		BigDecimal downlinemaxpartnership = new BigDecimal(partnership.get("downlinemaxpartnership").toString());

		HashMap<String, String> hm = new HashMap<String, String>();
		if (usersession != null) {

			if (masterPartnership.compareTo(downlinemaxpartnership) == 1
					|| masterPartnership.compareTo(downlinemaxpartnership) == 0) {
				hm.put("max", "true");
				BigDecimal temp = masterPartnershiphidden.subtract(masterPartnership);
				BigDecimal temp1 = adminPartnershiphidden.add(temp);
				if (temp1.doubleValue() < 0.0) {
					hm.put("max", "minus");

				}
				hm.put("adminPartnership", temp1.toString());

			} else {

				EXUser userbean = userRepo.findByid(Integer.parseInt(partnership.get("master")));
				if (userbean.getUsertype() == 2) {
					BigDecimal temp = masterPartnershiphidden.subtract(masterPartnership);
					BigDecimal temp1 = adminPartnershiphidden.add(temp);
					hm.put("adminPartnership", temp1.toString());

				} else {
					hm.put("max", "false");
				}

			}
		}
		return new ResponseEntity<Object>(hm, HttpStatus.OK);
	}

//	@Transactional
	@PutMapping(RouteConstants.BET_LOCK_BYPARENT + "/{id}")
	public ResponseEntity<Object> betLockByParent(@PathVariable("id") Integer id) {
		log.info("inside betLockByParent");
		log.info(EXConstants.LOG_REQUEST + " " + id);
		ResponseBean rbean = new ResponseBean();
		if (null == id || id <= 0) {
			rbean.setMessage("Somthing went wrong!");
			rbean.setType("error");
			rbean.setTitle("Oops...");
			return new ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST);
		}
		
		EXUser sessionUser = null;
		if (null != com.exchange.security.AuthContext.getCurrentUser())
			sessionUser = com.exchange.security.AuthContext.getCurrentUser();
		if (null == sessionUser || null == sessionUser.getUserid() 
				|| sessionUser.getUserid().length() == 0) {
			rbean.setMessage("Somthing went wrong!");
			rbean.setType("error");
			rbean.setTitle("Oops...");
			return new ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST);
		}
		
		EXUser ubean = userRepo.findByid(id);
		if (null == ubean) {
			rbean.setMessage("Invalid User Detail");
			rbean.setType("error");
			rbean.setTitle("Oops...");
			return new ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST);
		}
		if (!ubean.getParentid().equals(sessionUser.getId() + "")) {
			rbean.setMessage("Invalid User Detail");
			rbean.setType("error");
			rbean.setTitle("Oops...");
			return new ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST);
		}
		ubean.setBetlock(true);
		ubean.setBetlockbyParent(true);
		ubean.setBetlockBy(sessionUser.getId());
		if (null != userRepo.save(ubean)) {
			rbean.setMessage("Bet Locked success fully!");
			rbean.setType("success");
			rbean.setTitle("Success");
			return new ResponseEntity<Object>(rbean, HttpStatus.OK);
		} else {
			rbean.setMessage("Unable To Lock User");
			rbean.setType("error");
			rbean.setTitle("Oops...");
			return new ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST);
		}
		
//		ResponseBean rbean = new ResponseBean();
//
//		EXUser usersession = com.exchange.security.AuthContext.getCurrentUser();
//		if (id != null) {
//
//			EXUser ubean = userRepo.findByid(Integer.parseInt(id));
//			try {
//
//				if (ubean.getUsertype() == 5) {
//					ArrayList<EXUser> userbeanlist = userRepo.findBySubadminid(id.toString());
//					for (EXUser bean : userbeanlist) {
//						bean.setBetlock(true);
//							bean.setBetlockbyParent(true);
//
//						}*/
//						bean.setBetlockbyParent(true);
//						/*rediesdao.deleteUserById(bean.getUserid());*/
//					}
//					userRepo.saveAll(userbeanlist);
//				} else if (ubean.getUsertype() == 0) {
//					ArrayList<EXUser> userbeanlist = userRepo.findBySupermasterid(id.toString());
//					for (EXUser bean : userbeanlist) {
//						bean.setBetlock(true);
//						
//							bean.setBetlockbyParent(true);
//						}*/
//						bean.setBetlockbyParent(true);
//						/*rediesdao.deleteUserById(bean.getUserid());*/
//					}
//					userRepo.saveAll(userbeanlist);
//				} else if (ubean.getUsertype() == 1) {
//					ArrayList<EXUser> userbeanlist = userRepo.findByMasterid(id.toString());
//					for (EXUser bean : userbeanlist) {
//						bean.setBetlock(true);
//							bean.setBetlockbyParent(true);
//						}*/
//						bean.setBetlockbyParent(true);
//						/*rediesdao.deleteUserById(bean.getUserid());*/
//					}
//					userRepo.saveAll(userbeanlist);
//				} else if (ubean.getUsertype() == 2) {
//					ArrayList<EXUser> userbeanlist = userRepo.findByDealerid(id.toString());
//					for (EXUser bean : userbeanlist) {
//						bean.setBetlock(true);
//							bean.setBetlockbyParent(true);
//						}*/
//						bean.setBetlockbyParent(true);
//						/*rediesdao.deleteUserById(bean.getUserid());*/
//					}
//					userRepo.saveAll(userbeanlist);
//					
//				} else if (ubean.getUsertype() == 3) {
//					ubean.setBetlock(true);
//					ubean.setBetlockbyParent(true);
//					userRepo.save(ubean);
//					/*rediesdao.deleteUserById(ubean.getUserid());*/
//				}
//
//				rbean.setMessage("Bet Locked success fully!");
//				rbean.setType("success");
//				rbean.setTitle("Success");
//				return new ResponseEntity<Object>(rbean, HttpStatus.OK);
//
//			} catch (Exception e) {
//				e.printStackTrace();
//			}
//			rbean.setMessage("Somthing went wrong!");
//			rbean.setType("error");
//			rbean.setTitle("Oops...");
//		}
//
//		rbean.setMessage("Somthing went wrong!");
//		rbean.setType("error");
//		rbean.setTitle("Oops...");
//		return new ResponseEntity<Object>(rbean, HttpStatus.OK);

	}

	@RequestMapping(value = RouteConstants.BET_LOCK_BYPARENT, method = {RequestMethod.PUT, RequestMethod.POST}, consumes = "application/json")
	public ResponseEntity<Object> betLockByParentByPayload(@RequestBody String rawBody) {
		try {
			HashMap<String, Object> body = parseAndDecryptPayload(rawBody);
			if (body == null || body.get("id") == null) {
				return new ResponseEntity<Object>(HttpStatus.BAD_REQUEST);
			}
			Integer id = Integer.valueOf(String.valueOf(body.get("id")));
			return betLockByParent(id);
		} catch (Exception e) {
			log.error("JWT verification or decryption failed", e);
			return new ResponseEntity<Object>(HttpStatus.UNAUTHORIZED);
		}
	}

//	@Transactional
	@PutMapping(RouteConstants.BET_UNLOCK_BYPARENT + "/{id}")
	public ResponseEntity<Object> betUnLockByParent(@PathVariable("id") Integer id) {
		log.info("inside betUnLockByParent");
		log.info(EXConstants.LOG_REQUEST + " " + id);
		ResponseBean rbean = new ResponseBean();
		if (null == id || id <= 0) {
			rbean.setMessage("Somthing went wrong!");
			rbean.setType("error");
			rbean.setTitle("Oops...");
			return new ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST);
		}
		
		EXUser sessionUser = null;
		if (null != com.exchange.security.AuthContext.getCurrentUser())
			sessionUser = com.exchange.security.AuthContext.getCurrentUser();
		if (null == sessionUser || null == sessionUser.getUserid() 
				|| sessionUser.getUserid().length() == 0) {
			rbean.setMessage("Somthing went wrong!");
			rbean.setType("error");
			rbean.setTitle("Oops...");
			return new ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST);
		}
		
		EXUser ubean = userRepo.findByid(id);
		if (null == ubean) {
			rbean.setMessage("Invalid User Detail");
			rbean.setType("error");
			rbean.setTitle("Oops...");
			return new ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST);
		}
		if (!ubean.getParentid().equals(sessionUser.getId() + "")) {
			rbean.setMessage("Invalid User Detail");
			rbean.setType("error");
			rbean.setTitle("Oops...");
			return new ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST);
		}
		ubean.setBetlock(false);
		ubean.setBetlockbyParent(false);
		ubean.setBetlockBy(0);
		if (null != userRepo.save(ubean)) {
			rbean.setMessage("Bet Locked success fully!");
			rbean.setType("success");
			rbean.setTitle("Success");
			return new ResponseEntity<Object>(rbean, HttpStatus.OK);
		} else {
			rbean.setMessage("Unable To Lock User");
			rbean.setType("error");
			rbean.setTitle("Oops...");
			return new ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST);
		}
		
//		ResponseBean rbean = new ResponseBean();
//
//		EXUser usersession = com.exchange.security.AuthContext.getCurrentUser();
//		if (id != null) {
//
//			EXUser ubean = userRepo.findByid(Integer.parseInt(id));
//			try {
//
//				if (ubean.getUsertype() == 5) {
//					ArrayList<EXUser> userbeanlist = userRepo.findBySubadminid(id.toString());
//					for (EXUser bean : userbeanlist) {
//						
//						if(bean.getBetlock()) {
//
//								bean.setBetlockbyParent(false);
//								bean.setBetlock(false);
//								bean.setBetlockBy(0);
//								/*rediesdao.deleteUserById(bean.getUserid());*/
//							} else {
//
//								rbean.setMessage("Please ask upline to Unlock Bet..");
//								rbean.setType("error");
//								rbean.setTitle("Oops...");
//								return new ResponseEntity<Object>(rbean, HttpStatus.OK);
//							}
//						}
//						
//
//					}
//				} else if (ubean.getUsertype() == 0) {
//					ArrayList<EXUser> userbeanlist = userRepo.findBySupermasterid(id.toString());
//					for (EXUser bean : userbeanlist) {
//						if(bean.getBetlock()) {
//
//								bean.setBetlockbyParent(false);
//								bean.setBetlock(false);
//								bean.setBetlockBy(0);
//								/*rediesdao.deleteUserById(bean.getUserid());*/
//							} else {
//
//								rbean.setMessage("Please ask upline to Unlock Bet..");
//								rbean.setType("error");
//								rbean.setTitle("Oops...");
//								return new ResponseEntity<Object>(rbean, HttpStatus.OK);
//							}
//						}
//						
//					}
//				} else if (ubean.getUsertype() == 1) {
//					ArrayList<EXUser> userbeanlist = userRepo.findByMasterid(id.toString());
//					for (EXUser bean : userbeanlist) {
//						
//						if(bean.getBetlock()) {
//
//								bean.setBetlockbyParent(false);
//								bean.setBetlock(false);
//								bean.setBetlockBy(0);
//								/*rediesdao.deleteUserById(bean.getUserid());*/
//							} else {
//
//								rbean.setMessage("Please ask upline to Unlock Bet..");
//								rbean.setType("error");
//								rbean.setTitle("Oops...");
//								return new ResponseEntity<Object>(rbean, HttpStatus.OK);
//							}
//						}
//						
//					}
//				} else if (ubean.getUsertype() == 2) {
//					ArrayList<EXUser> userbeanlist = userRepo.findByDealerid(id.toString());
//					for (EXUser bean : userbeanlist) {
//						if(bean.getBetlock()) {
//
//								bean.setBetlockbyParent(false);
//								bean.setBetlock(false);
//								bean.setBetlockBy(0);
//								/*rediesdao.deleteUserById(bean.getUserid());*/
//							} else {
//
//								rbean.setMessage("Please ask upline to Unlock Bet..");
//								rbean.setType("error");
//								rbean.setTitle("Oops...");
//								return new ResponseEntity<Object>(rbean, HttpStatus.OK);
//							}
//						}
//						
//					}
//				} else if (ubean.getUsertype() == 3) {
//					if(ubean.getBetlock()) {
//
//							ubean.setBetlockbyParent(false);
//							ubean.setBetlock(false);
//							ubean.setBetlockBy(0);
//							/*rediesdao.deleteUserById(ubean.getUserid());*/
//						} else {
//
//							rbean.setMessage("Please ask upline to Unlock Bet..");
//							rbean.setType("error");
//							rbean.setTitle("Oops...");
//							return new ResponseEntity<Object>(rbean, HttpStatus.OK);
//						}
//						userRepo.save(ubean);
//					}
//					
//				}
//
//				rbean.setMessage("Bet Un Locked success fully!");
//				rbean.setType("success");
//				rbean.setTitle("Success");
//				return new ResponseEntity<Object>(rbean, HttpStatus.OK);
//
//			} catch (Exception e) {
//				e.printStackTrace();
//			}
//			rbean.setMessage("Somthing went wrong!");
//			rbean.setType("error");
//			rbean.setTitle("Oops...");
//		}
//
//		rbean.setMessage("Somthing went wrong!");
//		rbean.setType("error");
//		rbean.setTitle("Oops...");
//		return new ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST);

	}

	@RequestMapping(value = RouteConstants.BET_UNLOCK_BYPARENT, method = {RequestMethod.PUT, RequestMethod.POST}, consumes = "application/json")
	public ResponseEntity<Object> betUnLockByParentByPayload(@RequestBody String rawBody) {
		try {
			HashMap<String, Object> body = parseAndDecryptPayload(rawBody);
			if (body == null || body.get("id") == null) {
				return new ResponseEntity<Object>(HttpStatus.BAD_REQUEST);
			}
			Integer id = Integer.valueOf(String.valueOf(body.get("id")));
			return betUnLockByParent(id);
		} catch (Exception e) {
			log.error("JWT verification or decryption failed", e);
			return new ResponseEntity<Object>(HttpStatus.UNAUTHORIZED);
		}
	}

	@RequestMapping(value = "/getParent/", method = RequestMethod.GET)
	public ResponseEntity<Object> getParent() {
		log.info("inside getParent");
		EXUser usersession = com.exchange.security.AuthContext.getCurrentUser();
		ResponseBean responseBean = new ResponseBean();
		ArrayList<EXUser> userlist = null;

		if (usersession != null) {

			userlist = userRepo.findByParentidAndUsertype(usersession.getId().toString().toString(),
					usersession.getUsertype());

		}

		LinkedHashMap<String, Object> hm = new LinkedHashMap<String, Object>();
		hm.put("data", userlist);
		hm.put("status", "Success");

		responseBean.setMessage("Something went wrong");
		responseBean.setType("error");
		responseBean.setTitle("Oops...");
		return new ResponseEntity<Object>(hm, HttpStatus.OK);
	}

	@RequestMapping(value = "/getPartnership", method = RequestMethod.GET)
	public ResponseEntity<Object> getPartnership(@RequestParam String userid) {
		log.info("inside getPartnership");
		log.info(EXConstants.LOG_REQUEST + " " + userid);

		EXUser usersession = com.exchange.security.AuthContext.getCurrentUser();
		ResponseBean responseBean = new ResponseBean();
		LinkedHashMap<String, Object> hm = new LinkedHashMap<String, Object>();
		EXUser user = null;

		if (usersession != null) {

			user = userRepo.findByUserid(userid);
			if (user.getUsertype() == 5) {
				hm.put("upline", user.getAdminpartership());
				hm.put("self", user.getSubadminpartnership());
				hm.put("uplinename", "Super Admin");
				hm.put("selfname", "Admin");
			} else if (user.getUsertype() == 0) {
				hm.put("upline", user.getAdminpartership().add(user.getSubadminpartnership()));
				hm.put("self", user.getSupermastepartnership());
				hm.put("uplinename", "Admin");
				hm.put("selfname", "Sub Admin");
			} else if (user.getUsertype() == 1) {
				if (user.getUserchain().equalsIgnoreCase(EXConstants.sbasum)) {
					hm.put("upline", user.getAdminpartership().add(user.getSupermastepartnership())
							.add(user.getSubadminpartnership()));
					hm.put("uplinename", "Subadmin");
				} else {
					hm.put("upline", user.getAdminpartership().add(user.getSubadminpartnership()));
					hm.put("uplinename", "Admin");
				}
				hm.put("self", user.getMasterpartership());

				hm.put("selfname", "Supermaster");
			} else if (user.getUsertype() == 2) {
				if (user.getUserchain().equalsIgnoreCase(EXConstants.sbasumd)) {
					hm.put("upline", user.getAdminpartership().add(user.getSupermastepartnership())
							.add(user.getSubadminpartnership()).add(user.getMasterpartership()));
					hm.put("uplinename", "Super Master");
					hm.put("selfname", "Master");
				} else if (user.getUserchain().equalsIgnoreCase(EXConstants.sbasud)) {
					hm.put("upline", user.getAdminpartership().add(user.getSubadminpartnership())
							.add(user.getSupermastepartnership()));
					hm.put("uplinename", "Subadmin");
					hm.put("selfname", "Master");
				} else if (user.getUserchain().equalsIgnoreCase(EXConstants.sbamd)) {
					hm.put("upline", user.getAdminpartership().add(user.getSubadminpartnership())
							.add(user.getMasterpartership()));
					hm.put("uplinename", "SuperMaster");
					hm.put("selfname", "Master");
				} else if (user.getUserchain().equalsIgnoreCase(EXConstants.sbad)) {
					hm.put("upline", user.getAdminpartership().add(user.getSubadminpartnership()));
					hm.put("uplinename", "Admin");
					hm.put("selfname", "Master");
				}
				hm.put("self", user.getDelearpartership());
			} else if (user.getUsertype() == 3) {
				if (user.getUserchain().equalsIgnoreCase(EXConstants.sbasumdc)) {
					hm.put("upline", user.getAdminpartership().add(user.getSupermastepartnership())
							.add(user.getSubadminpartnership()).add(user.getMasterpartership()));
					hm.put("self", user.getDelearpartership());
					hm.put("uplinename", "Super Master");
					hm.put("selfname", "Master");
				} else if (user.getUserchain().equalsIgnoreCase(EXConstants.sbasudc)) {
					hm.put("upline", user.getAdminpartership().add(user.getSubadminpartnership())
							.add(user.getSupermastepartnership()));
					hm.put("self", user.getDelearpartership());
					hm.put("uplinename", "Subadmin");
					hm.put("selfname", "Master");
				} else if (user.getUserchain().equalsIgnoreCase(EXConstants.sbasumc)) {
					hm.put("upline", user.getAdminpartership().add(user.getSubadminpartnership())
							.add(user.getSupermastepartnership()));
					hm.put("self", user.getMasterpartership());
					hm.put("uplinename", "Subadmin");
					hm.put("selfname", "Super Master");
				} else if (user.getUserchain().equalsIgnoreCase(EXConstants.sbasuc)) {
					hm.put("upline", user.getAdminpartership().add(user.getSubadminpartnership()));
					hm.put("self", user.getSupermastepartnership());
					hm.put("uplinename", "Admin");
					hm.put("selfname", "Super Master");
				} else if (user.getUserchain().equalsIgnoreCase(EXConstants.sbamdc)) {
					hm.put("upline", user.getAdminpartership().add(user.getSubadminpartnership())
							.add(user.getMasterpartership()));
					hm.put("self", user.getDelearpartership());
					hm.put("uplinename", "Super Master");
					hm.put("selfname", "Master");
				} else if (user.getUserchain().equalsIgnoreCase(EXConstants.sbamc)) {
					hm.put("upline", user.getAdminpartership().add(user.getSubadminpartnership()));
					hm.put("self", user.getMasterpartership());
					hm.put("uplinename", "Admin");
					hm.put("selfname", "SuperMaster");
				} else if (user.getUserchain().equalsIgnoreCase(EXConstants.sbadc)) {
					hm.put("upline", user.getAdminpartership().add(user.getSubadminpartnership()));
					hm.put("self", user.getDelearpartership());
					hm.put("uplinename", "Admin");
					hm.put("selfname", "Master");
				} else if (user.getUserchain().equalsIgnoreCase(EXConstants.sbac)) {
					hm.put("upline", user.getAdminpartership());
					hm.put("self", user.getSubadminpartnership());
					hm.put("uplinename", "Super Admin");
					hm.put("selfname", "Admin");
				}

			}

		}

		return new ResponseEntity<Object>(hm, HttpStatus.OK);
	}

	@RequestMapping("/tvApicloase1")
	public ResponseEntity<String> tvApiclose(@RequestParam String eventId) {
		try {

			RestTemplate restTemplate = new RestTemplate();
			String tvUrl = restTemplate.getForObject("https://aaaa-14afe-cc669-betfair.firebaseio.com/liveTV1.json",
					String.class);
			tvUrl = tvUrl.substring(1, tvUrl.length() - 1);
			String result = restTemplate.getForObject(tvUrl + eventId, String.class);
			return new ResponseEntity<String>(result, HttpStatus.OK);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return new ResponseEntity<String>(HttpStatus.OK);
	}

	@RequestMapping("/tvApi2")
	public ResponseEntity<String> tvApi2() {
		try {

			RestTemplate restTemplate = new RestTemplate();
			String tvUrl = restTemplate.getForObject("http://18.132.195.200/tv/", String.class);

			return new ResponseEntity<String>(tvUrl, HttpStatus.OK);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return new ResponseEntity<String>(HttpStatus.OK);
	}

	@RequestMapping("/tvApiMob")
	public ResponseEntity<String> tvApiMob(@RequestParam String eventId) {
		try {

			RestTemplate restTemplate = new RestTemplate();
			// String result =
			// restTemplate.getForObject("http://cricketmasti99.com/channel.php",
			// String.class);

			String result = restTemplate.getForObject("http://104.211.200.90:3002/api/odds/liveTv?eventId=" + eventId,
					String.class);
			// return new ResponseEntity<String>(HttpStatus.OK);
			String str = result.replace("/player", "http://galaxyinfo.tech/player");
			// str.replace("<head>", "<head><link rel='stylesheet' type='text/css'
			// href='https://dzm0kbaskt4pv.cloudfront.net/js/videoplayer/v1.css'>");
			return new ResponseEntity<String>(str.replace("<head>",
					"<head><link rel='stylesheet' type='text/css' href='http://galaxyinfo.tech/v1-mobile.css'>"),
					HttpStatus.OK);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return new ResponseEntity<String>(HttpStatus.OK);
	}

	@RequestMapping("/countUserByCategory")
	public ResponseEntity<Object> countUserByCategory() {
		HashMap<String, Integer> hm = new HashMap<String, Integer>();

		try {
			EXUser usersession = com.exchange.security.AuthContext.getCurrentUser();
			if (usersession != null) {
				Integer admincount = userDao.countUserByCategory(5);
				Integer subadmincount = userDao.countUserByCategory(0);
				Integer supermastercount = userDao.countUserByCategory(1);
				Integer mastercount = userDao.countUserByCategory(2);
				Integer clientcount = userDao.countUserByCategory(3);

				hm.put("admincount", admincount);
				hm.put("subadmincount", subadmincount);
				hm.put("supermastercount", supermastercount);
				hm.put("mastercount", mastercount);
				hm.put("clientcount", clientcount);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return new ResponseEntity<Object>(hm, HttpStatus.OK);
	}

	/*
	 * @Transactional
	 * 
	 * @RequestMapping(value = "/setCashTransactionNew", method =
	 * RequestMethod.POST) public ResponseEntity<Object>
	 * setCashTransactionNew(@RequestBody ExCashTransation trnsaction) throws
	 * usersession = com.exchange.security.AuthContext.getCurrentUser(); DecimalFormat df = new
	 * DecimalFormat("#0.00"); ResponseBean rbean = new ResponseBean();
	 * getPassword().toLowerCase())){ EXUser user =
	 * userRepo.findByUserid(trnsaction.getUserid()); if (usersession != null) {
	 * if(trnsaction.getType().equalsIgnoreCase(EXConstants.Dena)){
	 * BigDecimal(-trnsaction.getAmount()));
	 * nativeQueryDao.updateAvailableBalance(user.getId(),new
	 * BigDecimal(trnsaction.getAmount()));
	 * 
	 * }else{ if(trnsaction.getMastetbalanceplus()){
	 * BigDecimal(trnsaction.getAmount()));
	 * nativeQueryDao.updateAvailableBalance(user.getId(),new
	 * BigDecimal(-trnsaction.getAmount())); }else{
	 * nativeQueryDao.updateAvailableBalance(user.getId(),new
	 * BigDecimal(-trnsaction.getAmount())); }
	 * 
	 * trnsaction.setAmount(-trnsaction.getAmount()); }
	 * 
	 * if(trnsaction.getPaymenttype().equalsIgnoreCase(EXConstants.Dena)){
	 * 
	 * MarketResult mrresult = new MarketResult(); EXLedger ledger = new EXLedger();
	 * 
	 * mrresult.setDate(new Date()); mrresult.setIsResult(true);
	 * mrresult.setMatchid((int) (long) new Date().getTime());
	 * mrresult.setMarketid(mrresult.getMatchid().toString());
	 * mrresult.setMatchname("Amount paid");
	 * mrresult.setSelectionname("Amount paid");
	 * mrresult.setSportname("Settlement"); mrresult.setType("Settlement");
	 * mrresult.setMarkettype("Settlement"); mrresult.setMarketname("Settlement");
	 * mrresult.setResult(-1); mrresult.setSelectionid(1); mrresult.setStatus(true);
	 * mrresult.setSportid(0); mrresult.setSportname("Settlement");
	 * 
	 * 
	 * 
	 * ledger.setMatchname("Amount Paid"); ledger.setMarkettype("Settlement");
	 * ledger.setCollectionname(trnsaction.getPaymentmode());
	 * ledger.setMatchid((int) (long) new Date().getTime()); ledger.setCreatedon(new
	 * ledger.setChildid(user.getId()); if(user.getUsertype() ==3){
	 * ledger.setUplineamount(trnsaction.getAmount());
	 * 
	 * }else{ ledger.setAmount(trnsaction.getAmount());
	 * 
	 * } ledger.setAmount(trnsaction.getAmount());
	 * ledger.setMarketid(ledger.getMatchid().toString());
	 * ledger.setType(trnsaction.getRemark()); ledger.setUserid(user.getUserid());
	 * matchResultrepo.save(mrresult); ledgerRepo.save(ledger);
	 * 
	 * rbean.setMessage("Transaction Created successfully!");
	 * rbean.setType("success"); rbean.setTitle("Success"); return new
	 * ResponseEntity<Object>(rbean, HttpStatus.OK); }else{
	 * 
	 * MarketResult mrresult = new MarketResult(); mrresult.setDate(new Date());
	 * mrresult.setIsResult(true); mrresult.setMatchid((int) (long) new
	 * Date().getTime()); mrresult.setMarketid(mrresult.getMatchid().toString());
	 * mrresult.setMatchname("Amount Recived");
	 * mrresult.setSelectionname("Amount Recived");
	 * mrresult.setSportname("Settlement"); mrresult.setType("Settlement");
	 * mrresult.setMarkettype("Settlement"); mrresult.setMarketname("Settlement");
	 * mrresult.setResult(-1); mrresult.setSelectionid(1); mrresult.setStatus(true);
	 * mrresult.setSportid(0); mrresult.setSportname("Settlement");
	 * 
	 * 
	 * 
	 * EXLedger ledger = new EXLedger(); ledger.setMatchname("Amount Paid");
	 * ledger.setMarkettype("Settlement");
	 * ledger.setCollectionname(trnsaction.getPaymentmode());
	 * ledger.setMatchid((int) (long) new Date().getTime()); ledger.setCreatedon(new
	 * ledger.setChildid(user.getId()); if(user.getUsertype() ==3){
	 * ledger.setUplineamount(trnsaction.getAmount());
	 * 
	 * }else{ ledger.setAmount(trnsaction.getAmount());
	 * 
	 * }
	 * 
	 * ledger.setAmount(trnsaction.getAmount());
	 * ledger.setMarketid(ledger.getMatchid().toString());
	 * ledger.setType(trnsaction.getRemark()); ledger.setUserid(user.getUserid());
	 * 
	 * matchResultrepo.save(mrresult); ledgerRepo.save(ledger);
	 * rbean.setMessage("Transaction Created successfully!");
	 * rbean.setType("success"); rbean.setTitle("Success");
	 * 
	 * }
	 * 
	 * 
	 * } }else{ rbean.setMessage(EXConstants.passwordNotOk); rbean.setType("error");
	 * rbean.setTitle("Oops...");
	 * 
	 * }
	 * 
	 * 
	 * 
	 * return new ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST); }
	 */

	@Transactional
	@RequestMapping(value = "/setCashTransactionNew", method = RequestMethod.POST)
	public ResponseEntity<Object> setCashTransactionNew(@RequestBody ExCashTransation trnsaction)
			throws ParseException {
			log.info("inside setCashTransactionNew");
			log.info(EXConstants.LOG_REQUEST + " " + trnsaction);
			EXUser usersession = com.exchange.security.AuthContext.getCurrentUser();
			DecimalFormat df = new DecimalFormat("#0.00");
			ResponseBean rbean = new ResponseBean();
			HashMap<String, Object> hm = new HashMap<String, Object>();
	        try {
	        	if (usersession.getTransactionPasswordAllowed() ? trnsaction.getPassword().equals(usersession.getTransactionPassword())  : 
	        		trnsaction.getPassword().toLowerCase().equalsIgnoreCase(usersession.getPassword().toLowerCase())) {
	    			EXUser user = userRepo.findByUserid(trnsaction.getUserid());
	    			if (usersession != null ) {
	    				if(trnsaction.getAmount()>0) {
	    					Integer matchId = (int) (long) new Date().getTime();
	    					hm.put("parentid", usersession.getId());
	    					hm.put("childid", user.getId());
	    					hm.put("isresult", true);
	    					hm.put("marketid", matchId);
	    					hm.put("matchid", matchId);
	    					hm.put("selectionid", 1);
	    					hm.put("sportid", 0);
	    					hm.put("marketname", "Settlement");
	    					hm.put("markettype", "Settlement");
	    					hm.put("sportname", "Settlement");
	    					hm.put("status", 1);
	    					hm.put("type", "Settlement");
	    					hm.put("debit", 0.0);
	    					hm.put("credit", 0.0);
	    					hm.put("parentuserid", usersession.getUserid());
	    					hm.put("childuserid", user.getUserid());
	    					hm.put("result", 1);
	    					hm.put("fromto", usersession.getUserid() + " To" + user.getUserid());

	    					if (trnsaction.getPaymenttype().equalsIgnoreCase(EXConstants.Dena)) {

	    						hm.put("matchname", "Amount paid");
	    						hm.put("selectionname", "Amount paid");
	    						hm.put("selectionname", "Amount paid");
	    						hm.put("amount", -trnsaction.getAmount());
	    						hm.put("settlementtype", "dena");
	    						hm.put("description",
	    								"Settlement By" + usersession.getUserid() + " To" + user.getUserid() + "(lena)");

	    					} else {

	    						hm.put("matchname", "Amount Recived");
	    						hm.put("selectionname", "Amount Recived");
	    						hm.put("amount", trnsaction.getAmount());
	    						hm.put("settlementtype", "lena");
	    						hm.put("description",
	    								"Settlement By" + usersession.getUserid() + " To" + user.getUserid() + "(dena)");

	    					}
	    					
	    					if(user.getUsertype() ==3) {
	    						hm.put("cashTranscaton", "cashTranscatonUserTest");
	    					}else {
	    						hm.put("cashTranscaton", "cashTranscatonUser");
	    					}
	    					
	    					String result = mysqlProcedureDao.cashTranction(hm);
	    					if (result.equalsIgnoreCase(EXConstants.Success)) {
	    						rbean.setMessage("Transaction Created successfully!");
	    						rbean.setType("success");
	    						rbean.setTitle("Success");
	    						return new ResponseEntity<Object>(rbean, HttpStatus.OK);
	    					} else {
	    						rbean.setMessage(result);
	    						rbean.setType("error");
	    						rbean.setTitle("Oops...");
	    					}
	    		
	    				}else {
	    					rbean.setMessage("Please enter Valid Amount..");
	    					rbean.setType("error");
	    					rbean.setTitle("Oops...");
	    				}
	    			
	    			}
	    		} else {
	    			rbean.setMessage(usersession.getTransactionPasswordAllowed()? EXConstants.INVALID_TRANSACTION_PASSWORD : EXConstants.passwordNotOk);
	    			rbean.setType("error");
	    			rbean.setTitle("Oops...");

	    		}
	        }catch(Exception e) {
	        	e.printStackTrace();
	        }
			

			return new ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST);
		}

	/*
	 * @Transactional
	 * 
	 * @RequestMapping(value = "/makeSettlement/{id}", method = RequestMethod.GET)
	 * public ResponseEntity<Object> makeSettlement(@PathVariable("id") Integer id)
	 * {
	 * 
	 * 
	 * ResponseBean rbean = new ResponseBean();
	 * 
	 * if(user!=null){
	 * 
	 * ArrayList<UserLiability> libilitylist = new ArrayList<UserLiability>(); if
	 * (user.getUsertype() == 5) { libilitylist
	 * =liabilityRepository.findBySubadminidAndIsactive(user.getUserid(), true);
	 * 
	 * }else if (user.getUsertype() == 0) {
	 * 
	 * libilitylist
	 * =liabilityRepository.findBySubadminidAndIsactive(user.getUserid(), true);
	 * }else if (user.getUsertype() == 1) { libilitylist
	 * =liabilityRepository.findByMasteridAndIsactive(user.getUserid(), true); }else
	 * if (user.getUsertype() == 2) { libilitylist
	 * =liabilityRepository.findByDealeridAndIsactive(user.getUserid(), true); }else
	 * if (user.getUsertype() == 3) {
	 * 
	 * libilitylist =liabilityRepository.findByUseridAndIsactive(user.getUserid(),
	 * true); } if(libilitylist.size()>0){
	 * rbean.setMessage("Please Ask to Downline to clear Libility");
	 * rbean.setType("error"); rbean.setTitle("Oops..."); return new
	 * ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST);
	 * 
	 * }else{
	 * 
	 * EXChipDetail chipdetail = new EXChipDetail(); EXChipDetail chipdetailparent =
	 * new EXChipDetail();
	 * 
	 * 
	 * chipdetail.setUserid(user.getUserid()); chipdetail.setCreatedOn(new Date());
	 * chipdetail.setParentid(user.getParentid());
	 * chipdetail.setType(EXConstants.Settlement);
	 * chipdetail.setUserbalance(user.getThirdbalance());
	 * 
	 * if(Double.valueOf(user.getThirdbalance().toString())<Double.valueOf(user.
	 * getSecondrybanlce().toString())){ chipdetail.setCrdr(false);
	 * chipdetail.setChips(Double.valueOf(user.getSecondrybanlce().toString())-
	 * Double.valueOf(user.getThirdbalance().toString()));
	 * 
	 * }else{ chipdetail.setCrdr(true);
	 * user.getSecondrybanlce().toString())-
	 * Double.valueOf(user.getThirdbalance().toString())){
	 * chipdetail.setChips(Double.valueOf(user.getThirdbalance().toString())-
	 * Double.valueOf(user.getSecondrybanlce().toString()));
	 * 
	 * }else{ rbean.setMessage("You Do not have enough Coin to Update");
	 * rbean.setType("error"); rbean.setTitle("Oops..."); return new
	 * ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST); } }
	 * 
	 * chipdetailparent.setCreatedOn(new Date());
	 * chipdetailparent.setParentid(user.getParentid());
	 * chipdetailparent.setType(EXConstants.Settlement);
	 * chipdetailparent.setUserbalance(user.getThirdbalance());
	 * 
	 * if(Double.valueOf(user.getThirdbalance().toString())<Double.valueOf(user.
	 * getSecondrybanlce().toString())){ chipdetailparent.setCrdr(true);
	 * chipdetailparent.setChips(Double.valueOf(user.getSecondrybanlce().toString())
	 * - Double.valueOf(user.getThirdbalance().toString())); }else{
	 * chipdetailparent.setCrdr(false);
	 * chipdetailparent.setChips(Double.valueOf(user.getThirdbalance().toString())-
	 * Double.valueOf(user.getSecondrybanlce().toString())); }
	 * 
	 * chipdetailRepo.save(chipdetail); chipdetailRepo.save(chipdetailparent);
	 * user.setSecondrybanlce(user.getThirdbalance()); userRepo.save(user);
	 * 
	 * rbean.setMessage("Settlement Successfull"); rbean.setType("success");
	 * rbean.setTitle("Success"); return new ResponseEntity<Object>(rbean,
	 * HttpStatus.OK);
	 * 
	 * }
	 * 
	 * 
	 * }
	 * 
	 * return new ResponseEntity<Object>(rbean, HttpStatus.OK);
	 * 
	 * }
	 */
	@RequestMapping(value = "/settledUser/{startdate}/{enddate}", method = RequestMethod.GET)
	public ResponseEntity<Object> settledUser(@PathVariable("startdate") String startdate,
			@PathVariable("startdate") String enddate) {

		Calendar calendar = Calendar.getInstance();
		DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
		int day = 1;
		switch (day) {
		case Calendar.SUNDAY:

			calendar.add(Calendar.DATE, -4);
			log.info(dateFormat.format(calendar.getTime()));
			break;
		case Calendar.MONDAY:

			calendar.add(Calendar.DATE, -4);
			log.info(dateFormat.format(calendar.getTime()));

			break;
		case Calendar.TUESDAY:
			System.out.print(day);
			calendar.add(Calendar.DATE, -day);
			log.info(dateFormat.format(calendar.getTime()));
			break;
		case Calendar.WEDNESDAY:
			// etc.
			System.out.print(day);
			calendar.add(Calendar.DATE, -(day - 3));
			log.info(dateFormat.format(calendar.getTime()));

			break;
		case Calendar.THURSDAY:
			calendar.add(Calendar.DATE, -(day - 3));
			log.info(dateFormat.format(calendar.getTime()));

			break;
		case Calendar.FRIDAY:
			calendar.add(Calendar.DATE, -(day - 3));
			log.info(dateFormat.format(calendar.getTime()));

			break;
		case Calendar.SATURDAY:
			calendar.add(Calendar.DATE, -(day - 3));
			log.info(dateFormat.format(calendar.getTime()));

			break;
		}

		return null;

	}

	@RequestMapping("/tvApiOld")
	public ResponseEntity<String> tvApiOld(@RequestParam String marketid) {
		try {

			RestTemplate restTemplate = new RestTemplate();
			String result = restTemplate.getForObject("http://cricketmasti99.com/channel.php", String.class);

			return new ResponseEntity<String>(result, HttpStatus.OK);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return new ResponseEntity<String>(HttpStatus.OK);
	}

//	@PostMapping(value = RouteConstants.LOGIN_ADMIN, consumes = "application/json")
//	public ResponseEntity<Object> loginadmin(@RequestBody EXUser login) {
//
//		
//		ModelAndView model = new ModelAndView();
//		EXUser usersession = com.exchange.security.AuthContext.getCurrentUser();
//		EXUser user = null;
//
//		ResponseBean rbean = new ResponseBean();
//		String systemipaddress = "";
//		try {
//			/*URL url_name = new URL("http://bot.whatismyipaddress.com");
//			BufferedReader sc = new BufferedReader(new InputStreamReader(url_name.openStream()));
//			systemipaddress = sc.readLine().trim();
//			*/InetAddress localhost = InetAddress.getLocalHost();
//			NetworkInterface network = NetworkInterface.getByInetAddress(localhost);
//			byte[] mac = network.getHardwareAddress();
//			StringBuilder sb = new StringBuilder();
//			sb.append("");
//			if (null != mac)
//			for (int i = 0; i < mac.length; i++) {
//				sb.append(String.format("%02X%s", mac[i], (i < mac.length - 1) ? "-" : ""));
//			}
//			Calendar calendar = new GregorianCalendar();
//			TimeZone timeZone = calendar.getTimeZone();
//
//			String url = request.getRequestURL().toString();
//			String domain = null;
//			InetAddress ipAddr1 = InetAddress.getLocalHost();
//			EXUserLogin userlogin = null;
//			if (usersession != null) {
//
//					userlogin = userLoginRepo.findByUserid(login.getUserid().toLowerCase());
//
//				} else {
//					userlogin = userLoginRepo.findByUseridAndLoginIp(login.getUserid().toLowerCase(),
//							localhost.getHostAddress().trim());
//
//				}
//			//	userLoginRepo.delete(userlogin);
//			}
//
//			URL url1 = new URL(url);
//			domain = url1.getHost();
//			if (usersession != null) {
//				usersession = null;
//			}
//
//			if (login.getUserid() == null) {
//				rbean.setMessage("Invalid User");
//				rbean.setType("error");
//				rbean.setTitle("Oops...");
//
//			}
//			if (login.getPassword() == null) {
//				rbean.setMessage("Invalid User");
//				rbean.setType("error");
//				rbean.setTitle("Oops...");
//
//			}
//			if (login.getUserid().toLowerCase().equalsIgnoreCase(login.getPassword().toLowerCase())) {
//				user = userRepo.findByUserid(login.getUserid().toLowerCase());
//				if (user != null) {
//					rbean.setMessage("Invalid User* TC");
//					rbean.setType("error");
//					rbean.setTitle("Oops...");
//					model.addObject("result", rbean);
//					model.setViewName("loginhome");
//					userRepo.save(user);
//				}
//			} else {
//				user = userRepo.findByUseridAndPassword(login.getUserid().toLowerCase(),
//						login.getPassword().toLowerCase());
//
//				if (user == null) {
//					rbean.setMessage("Invalid User");
//					rbean.setType("error");
//					rbean.setTitle("Oops...");
//
//				} else if (user.getUsertype() == 3) {
//					rbean.setMessage("Invalid User");
//					rbean.setType("error");
//					rbean.setTitle("Oops...");
//
//				} else {
//
//					UserIp userip = new UserIp();
//
////		              		req  = InetAddress.getLocalHost();
//					
//					/*
//					 * appBean appdtl = appBeanRepo.findByid(user.getAppid()); if(user.getUsertype()
//					 * != 4) { if(appdtl != null) { String appurl = appdtl.getAppurl();
//					 * log.info("appurl: "+appurl+" url:"+url); if(!url.contains(appurl)) {
//					 * log.info("Invalid user"); rbean.setMessage("Invalid User");
//					 * rbean.setType("error"); rbean.setTitle("Oops..."); return new
//					 * ResponseEntity<Object>(rbean, HttpStatus.OK); } } }
//					 * 
//					 */
//
//					// appBean appdtl = appBeanRepo.findByid(user.getAppid());
//					/*
//					 * ArrayList<String> items = new
//					 * ArrayList(Arrays.asList(appdtl.getAppurl().split("\\s*,\\s*")));
//					 * if(!items.contains(domain)){
//					 * 
//					 * rbean.setMessage("Invalid User"); rbean.setType("error");
//					 * rbean.setTitle("Oops..."); return new ResponseEntity<Object>(rbean,
//					 * HttpStatus.OK);
//					 * 
//					 * }
//					 */
//					SimpleDateFormat dateFormater = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//					String remoteAddr = request.getHeader("X-FORWARDED-FOR");
//					if (request != null) {
//						remoteAddr = request.getHeader("X-FORWARDED-FOR");
//						if (remoteAddr == null || "".equals(remoteAddr)) {
//							remoteAddr = request.getRemoteAddr();
//
//						}
//					}
//
//					if (user.getUsertype() == 0 || user.getUsertype() == 1
//							 || user.getUsertype() == 2) {
//						List<Map<String, Object>> userAndParentLockDetail = userRepo.verifyUserAndParentLockAccountLock(user.getUserid());
//						if (null != userAndParentLockDetail && userAndParentLockDetail.size() == 1) {
//							if (userAndParentLockDetail.get(0).get("accountlock").toString().equals("1")) {
//								rbean.setMessage("Account Locked Please contact your Upline..!");
//								rbean.setType("error");
//								rbean.setTitle("Oops...");
//								return new ResponseEntity<Object>(rbean, HttpStatus.OK);
//							} 
//							if (userAndParentLockDetail.get(0).get("isaccountclosed").toString().equals("1")) {
//								rbean.setMessage("Account Suspended Please contact your Upline..!");
//								rbean.setType("error");
//								rbean.setTitle("Oops...");
//								return new ResponseEntity<Object>(rbean, HttpStatus.OK);
//							}
//						} else {
//							rbean.setMessage("Account Locked Please contact your Upline..!");
//							rbean.setType("error");
//							rbean.setTitle("Oops...");
//							return new ResponseEntity<Object>(rbean, HttpStatus.OK);
//						}
//					}
//					if (user.getAccountlock()) {
//						rbean.setMessage("Account Locked Please contact your Upline..!");
//						rbean.setType("error");
//						rbean.setTitle("Oops...");
//
//					}else 	if (user.getIsaccountclosed()) {
//						rbean.setMessage("Account Closed Please contact your Upline..!");
//						rbean.setType("error");
//						rbean.setTitle("Oops...");
//
//					} else {
//						rbean.setMessage("user Verify Successfully");
//						rbean.setType("success");
//						rbean.setTitle("Success");
//
//						if (user.getUsertype() == 4 || user.getUsertype() == 6) {
//							userLoginRepo.deleteByUserid(user.getUserid());
//						} else {
//							userLoginRepo.deleteByUseridAndLoginIp(user.getUserid(), localhost.getHostAddress().trim());
//
//						}
//						
//						
//						 HttpHeaders headers = new HttpHeaders();
//						 headers.setContentType(MediaType.APPLICATION_JSON);
//						 
//						 headers.add("user-agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/54.0.2840.99 Safari/537.36");
//				            
//						 RestTemplate restTemplate = new RestTemplate();
//						 
//						 JSONObject jObj  = new JSONObject();
//						 jObj.put("userId", login.getUserid());
//						 jObj.put("password", login.getPassword());
//						 
//						
//					/*	HttpEntity<String> entity = new HttpEntity<String>(jObj.toString(), headers);
//						 ResponseEntity<String> respEntity = restTemplate.exchange(EXConstants.BfToken+"auth/login", HttpMethod.POST, entity, String.class);
//						   
//						 if (respEntity.getStatusCode() == HttpStatus.OK) {
//							
//							 JSONObject obj  = new JSONObject(respEntity.getBody());
//							 
//							 
//							 
//							 
//							 if(obj.getInt("statusCode")==200) {
//							 }
//							 
//						} */
//						
//						userlogin = new EXUserLogin();
//						userlogin.setUserid(user.getUserid());
//						userlogin.setLogintime(new Date());
//						userlogin.setLoginIp(sb.toString());
//						if (user.getPasswordtype().equals("new"))
//						else  {
//							rbean.setMessage("oldpass");
//						}
//						userLoginRepo.save(userlogin);
//					}
//
//				}
//			}
//		} catch (Exception e) {
//			e.printStackTrace();
//			log.error("Exception Occured: " + e.getMessage());
//		}
//
//		return new ResponseEntity<Object>(rbean, HttpStatus.OK);
//
//	}
	public String  appName(){  

		
    	String appurl = "www."+request.getServerName().substring(6);
    	appBean appbean  = appBeanRepo.findByAppurl(appurl);
    	
    	
    	return appbean.getAppname();
	}

	@RequestMapping(value = "/commssion", method = RequestMethod.GET)
	public ResponseEntity<Object> commssion(@RequestParam String type) {

		ArrayList<EXMatchSessionCommssion> comm = matchSessionCommRepo.findByTypeOrderByCommssion(type);
		if (comm.size() > 0) {
			return new ResponseEntity<Object>(comm, HttpStatus.OK);
		}

		return new ResponseEntity<Object>(HttpStatus.NO_CONTENT);

	}

	@RequestMapping(value = "/headerData", method = RequestMethod.POST, consumes = "application/json")
	public ResponseEntity<Object> headerDataByPayload(@RequestBody String rawBody) {
		try {
			HashMap<String, Object> body = parseAndDecryptPayload(rawBody);
			if (body == null) {
				return new ResponseEntity<Object>(HttpStatus.BAD_REQUEST);
			}
			Object parentObj = body.get("parentId") != null ? body.get("parentId") : body.get("parentid");
			Object idObj = body.get("id") != null ? body.get("id") : body.get("Id");
			if (parentObj == null || idObj == null) {
				return new ResponseEntity<Object>(HttpStatus.BAD_REQUEST);
			}
			String parentId = String.valueOf(parentObj);
			Integer Id = Integer.valueOf(String.valueOf(idObj));
			return headerDataInternal(parentId, Id);
		} catch (Exception e) {
			log.error("JWT verification or decryption failed", e);
			return new ResponseEntity<Object>(HttpStatus.UNAUTHORIZED);
		}
	}

	private ResponseEntity<Object> headerDataInternal(String parentId, Integer Id) {

		EXUser usersession = com.exchange.security.AuthContext.getCurrentUser();
		DecimalFormat df = new DecimalFormat("#0");

		if (usersession != null) {
			try {
				EXUser data = null;
				data = nativeQueryDao.headerData(Integer.parseInt(parentId), Id);
				EXUser bean = nativeQueryDao.creditRefAndAvailableBalSum(Id);
				EXUser ubean = userRepo.findByid(Id);
				EXUser bean1 = nativeQueryDao.profitLossByUserIdWithOutSettlement(ubean.getUserid());
				ArrayList<EXUser> parentlist = userRepo.findByparentid(Id.toString());
				ArrayList<Integer> parentIds = new ArrayList<Integer>();

				if (data != null) {
					if (bean != null) {
						if (ubean.getUsertype() == 6) {
							data.setTotalMasterBalance(0.0);
							data.setDownlineavailableBalance(new BigDecimal("0.0"));
							data.setDownlineWithProfitLoss(0.0);
							data.setMyProfitLoss(0.0);
							data.setDownlinecreditRef(new BigDecimal("0.0"));
							data.setAvailableBalanceWithPnl(0.0);
							data.setUplineAmount(0.0);
							data.setAvailableBalance(new BigDecimal("0.0"));
						} else {
							data.setTotalMasterBalance(data.getCreditRef().doubleValue() - ubean.getUplineAmount());
							data.setDownlineavailableBalance(bean.getDownlineavailableBalance());
							data.setDownlineWithProfitLoss(nativeQueryDao.downleverPnl(Id.toString()));
							data.setMyProfitLoss(bean1.getMyProfitLoss());
							data.setDownlinecreditRef(bean.getDownlinecreditRef());
							data.setAvailableBalanceWithPnl(
									data.getAvailableBalance().doubleValue() + ubean.getAvailableBalanceWithPnl());
							data.setUplineAmount(Double.valueOf(df.format(-ubean.getUplineAmount())));
							data.setAvailableBalance(data.getAvailableBalance());
						}

					}
					return transportResponse(data, HttpStatus.OK);
				} else {
					return new ResponseEntity<Object>(HttpStatus.NO_CONTENT);
				}
			} catch (Exception e) {
				e.printStackTrace();
				log.error(e.getMessage());
			}

		}

		return new ResponseEntity<Object>(HttpStatus.BAD_REQUEST);

	}

	/*
	 * @Transactional
	 * 
	 * @RequestMapping(value = "/chipData", method = RequestMethod.POST) public
	 * ResponseEntity<Object> chipData(){ EXChipDetail chipdtl = new EXChipDetail();
	 * EXLedgerNew ledger = new EXLedgerNew(); ledger.setUserid("1");
	 * chipdtl.setType("sss"); chipdtl.setCreatedOn(new Date());
	 * exchipRepo.save(chipdtl); ledgerNewRepo.save(ledger); ArrayList<String> lis =
	 * new ArrayList<>(); lis.add("My"); lis.add("Name"); log.info(lis.get(2));
	 * 
	 * return new ResponseEntity<Object>(chipdtl,HttpStatus.OK); }
	 */

	@PostMapping(RouteConstants.CHANGE_PASSWORD_BYPARENT)
	public ResponseEntity<Object> changePassword(@RequestBody HashMap<String, String> resuestData) {

		EXUser usersession = com.exchange.security.AuthContext.getCurrentUser();
		ResponseBean rbean = new ResponseBean();
		String passwordMessage = UtilMethods.isPasswordValid(resuestData.get("newPassword"));
		if (null != passwordMessage) {
			rbean.setMessage(passwordMessage);
			rbean.setType("error");
			rbean.setTitle("Oops...");
			return new ResponseEntity<Object>(rbean, HttpStatus.OK);
		}
		if (usersession != null) {
			EXUser parentUser = userRepo.findByid(Integer.parseInt(resuestData.get("parentId")));
			if (parentUser.getTransactionPasswordAllowed() ? resuestData.get("parentPassword").equals(parentUser.getTransactionPassword()) : 
					parentUser.getPassword().equalsIgnoreCase(resuestData.get("parentPassword"))) {
				EXUser user = userRepo.findByUserid(resuestData.get("childId"));
				user.setPassword(resuestData.get("newPassword"));
				user.setPasswordtype("old");
				user.setTransactionPassword(GenerateTransactionPassword.generateTransactionPassword());
				userRepo.save(user);
				rbean.setMessage("password changed Successfully..");
				rbean.setType("success");
				rbean.setTitle("Success");
			} else {
				rbean.setMessage(usersession.getTransactionPasswordAllowed()? EXConstants.INVALID_TRANSACTION_PASSWORD : "Please Enter Your Correct Password!..");
				rbean.setType("error");
				rbean.setTitle("Oops...");
			}
		} else {
			rbean.setMessage("Please Login to Continue!");
			rbean.setType("error");
			rbean.setTitle("Oops...");
		}
		return new ResponseEntity<Object>(rbean, HttpStatus.OK);
	}

	@PostMapping(RouteConstants.CHANGE_PASSWORD_SELF)
	public ResponseEntity<Object> selfChangePassword(@RequestBody HashMap<String, String> resuestData) {

		EXUser usersession = com.exchange.security.AuthContext.getCurrentUser();
		ResponseBean rbean = new ResponseBean();
		String passwordMessage = UtilMethods.isPasswordValid(resuestData.get("newPassword"));
		if (null != passwordMessage) {
			rbean.setMessage(passwordMessage);
			rbean.setType("error");
			rbean.setTitle("Oops...");
			return new ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST);
		}
		
		if (usersession != null) {
			if (userRepo.findByUserid(resuestData.get("userId")).getPassword()
					.equalsIgnoreCase(resuestData.get("currentPassword"))) {
				EXUser user = userRepo.findByUserid(resuestData.get("userId"));
				user.setPassword(resuestData.get("newPassword"));
				user.setPasswordtype("new");
				if (null != userRepo.save(user)) {
					rbean.setMessage("password changed Successfully..");
					rbean.setType("success");
					rbean.setTitle("Success");
					return new ResponseEntity<Object>(rbean, HttpStatus.OK);
				}
			} else {
				rbean.setMessage("Please Enter Your Correct Password!..");
				rbean.setType("error");
				rbean.setTitle("Oops...");
			}
		} else {
			rbean.setMessage("Please Login to Continue!");
			rbean.setType("error");
			rbean.setTitle("Oops...");
		}
		return new ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST);
	}

	@Transactional
	@RequestMapping(value = "/updateCredtRef", method = RequestMethod.POST, consumes = "application/json")
	public ResponseEntity<Object> updateCredtRef(@RequestBody HashMap<String, String> requestData) {
		EXUser user = com.exchange.security.AuthContext.getCurrentUser();
		ResponseBean rbean = new ResponseBean();

		if (user != null) {
			if (requestData.get("password").toLowerCase().equalsIgnoreCase(user.getPassword().toLowerCase())) {

				EXUser parentbean = userRepo.findByid(Integer.parseInt(requestData.get("parentid")));
				if (parentbean != null) {

					String message = mysqlProcedureDao.updateCreditRef(user.getUserid(), requestData.get("userid"),
							Double.parseDouble(requestData.get("creditRef")));
					log.info(message);
					if (message.equalsIgnoreCase("Success")) {
						rbean.setMessage("limit Updated Success Fully..");
						rbean.setType("success");
						rbean.setTitle("Success");
						return new ResponseEntity<Object>(rbean, HttpStatus.OK);
					} else {
						rbean.setMessage(message);
						rbean.setType("success");
						rbean.setTitle("Success");
					}

				}
			} else {
				rbean.setMessage(EXConstants.passwordNotOk);
				rbean.setType("error");
				rbean.setTitle("Oops...");
			}

		} else {
			rbean.setMessage("Please Login to Continue!");
			rbean.setType("error");
			rbean.setTitle("Oops...");
		}

		return new ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST);

	}

	@RequestMapping(value = "/checkUserId", method = RequestMethod.GET)
	public ResponseEntity<Object> checkUserId(@RequestParam String userId) {

		EXUser usersession = com.exchange.security.AuthContext.getCurrentUser();
		ResponseBean rbean = new ResponseBean();

		if (usersession != null) {
			if (userRepo.findByUserid(userId) == null) {
				rbean.setMessage("user Id Not Exist");
				rbean.setType("success");
				rbean.setTitle("Success");
			} else {
				rbean.setMessage("userId already Exist!..");
				rbean.setType("error");
				rbean.setTitle("Oops...");
			}
		} else {
			rbean.setMessage("Please Login to Continue!");
			rbean.setType("error");
			rbean.setTitle("Oops...");
		}
		return new ResponseEntity<Object>(rbean, HttpStatus.OK);
	}

	@RequestMapping(value = "/checkUserId", method = RequestMethod.POST, consumes = "application/json")
	public ResponseEntity<Object> checkUserIdByPayload(@RequestBody String rawBody) {
		try {
			HashMap<String, Object> body = parseAndDecryptPayload(rawBody);
			if (body == null || body.get("userId") == null) {
				return new ResponseEntity<Object>(HttpStatus.BAD_REQUEST);
			}
			return checkUserId(String.valueOf(body.get("userId")));
		} catch (Exception e) {
			log.error("JWT verification or decryption failed", e);
			return new ResponseEntity<Object>(HttpStatus.UNAUTHORIZED);
		}
	}

	@RequestMapping(value = "/userByUserLike", method = RequestMethod.GET)
	public ResponseEntity<Object> userByUserLike(@RequestParam String term) {

		EXUser usersession = com.exchange.security.AuthContext.getCurrentUser();
		ResponseBean rbean = new ResponseBean();
		ArrayList<HashMap<String, String>> list = null;
		if (usersession != null) {

			list = nativeQueryDao.userByUserLike(usersession.getUsertype(), usersession.getId(), term);

			return new ResponseEntity<Object>(list, HttpStatus.OK);
		} else {
			rbean.setMessage("Please Login to Continue!");
			rbean.setType("error");
			rbean.setTitle("Oops...");
		}
		return new ResponseEntity<Object>(rbean, HttpStatus.OK);
	}
	
	@RequestMapping(value = "/subAdminByUserLike", method = RequestMethod.GET)
	public ResponseEntity<Object> subAdminByUserLike(@RequestParam String term) {

		EXUser usersession = com.exchange.security.AuthContext.getCurrentUser();
		ResponseBean rbean = new ResponseBean();
		ArrayList<HashMap<String, String>> list = null;
		if (usersession != null && usersession.getUsertype() == 4 ) {

			list = nativeQueryDao.subAdminByUserLike(usersession.getUsertype(), usersession.getId(), term);

			return new ResponseEntity<Object>(list, HttpStatus.OK);
		} else {
			rbean.setMessage("Please Login to Continue!");
			rbean.setType("error");
			rbean.setTitle("Oops...");
		}
		return new ResponseEntity<Object>(rbean, HttpStatus.OK);
	}

	@RequestMapping(value = "/evictCache", method = RequestMethod.GET)
	// @CacheEvict(value = "netExposure", allEntries = true)
	public void evictCache() {
		log.info("cache cleared" + request.getRequestURL());
	}

	@RequestMapping(value = "addPowerUser", method = RequestMethod.POST, consumes = "application/json")
	public ResponseEntity<Object> addPowerUser(@RequestBody HashMap<String, String> requestData) {

		ResponseBean rbean = new ResponseBean();
		EXUser usersession = com.exchange.security.AuthContext.getCurrentUser();
		if (usersession != null) {
			if (requestData.get("userid") != null && requestData.get("password") != null) {
				EXUser user = new EXUser();
				user.setUserid(requestData.get("userid"));
				user.setPassword(requestData.get("password"));
				user.setUsername(requestData.get("userid"));
				user.setOddslosscommisiontype("None");
				user.setFancyloss(new BigDecimal("0"));
				user.setOddslosscommisiontype("None");
				user.setCasinocommssion(0.0);
				user.setContact("None");
				user.setParentid("1");
				user.setAdminpartership(new BigDecimal("0"));
				user.setOddsloss(new BigDecimal("0"));
				user.setIsaccountclosed(false);
				user.setFancylosscommisiontype("None");

				user.setUsertype(6);
				user.setCreditRef(new BigDecimal("0.0"));
				user.setAccountlock(false);
				user.setAvailableBalance(new BigDecimal("0.0"));
				user.setAvailableBalanceWithPnl(0.0);
				user.setUplineAmount(0.0);
				user.setAppid(usersession.getAppid());
				user.setPasswordtype("old");
				userRepo.save(user);

				rbean.setMessage("user Created Successfully!");
				rbean.setType("success");
				rbean.setTitle("Success");
				return new ResponseEntity<Object>(rbean, HttpStatus.OK);
			} else {
				rbean.setMessage(EXConstants.passwordNotOk);
				rbean.setType("error");
				rbean.setTitle("Oops...");
			}

		}

		return new ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST);

	}

	@RequestMapping(value = "/viewDetail", method = RequestMethod.GET)
	public ResponseEntity<Object> viewDetail(@RequestParam String userId) {

		EXUser usersession = com.exchange.security.AuthContext.getCurrentUser();
		ResponseBean rbean = new ResponseBean();
		HashMap<String, Object> hm = null;
		if (usersession != null) {

			EXUser user = userRepo.findByUserid(userId);
			hm = new HashMap<String, Object>();
			hm.put("matchCommssion", user.getOddsloss());
			hm.put("sessionCommssion", user.getFancyloss());
			hm.put("password", user.getPassword());
			return new ResponseEntity<Object>(hm, HttpStatus.OK);
		} else {
			rbean.setMessage("Please Login to Continue!");
			rbean.setType("error");
			rbean.setTitle("Oops...");
		}
		return new ResponseEntity<Object>(rbean, HttpStatus.OK);
	}

	@RequestMapping(value = "userByParentId/{parentId}", method = RequestMethod.GET)
	// @CacheEvict(value = "userByParentId", allEntries = true)
	public ResponseEntity<Object> userByParentId(@PathVariable String parentId) {

		ResponseBean rbean = new ResponseBean();
		EXUser usersession = com.exchange.security.AuthContext.getCurrentUser();
		if (usersession != null) {
			ArrayList<EXUser> list = userRepo.findByparentid(parentId);
			ArrayList<EXUser> newlist = new ArrayList<EXUser>();
			for (EXUser usr : list) {
				EXUser ubean = new EXUser();
				ubean.setUserid(usr.getUserid());
				newlist.add(ubean);
			}
			return new ResponseEntity<Object>(newlist, HttpStatus.OK);
		}

		return new ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST);

	}

	@RequestMapping(value = "userByParentId", method = RequestMethod.POST, consumes = "application/json")
	public ResponseEntity<Object> userByParentIdByPayload(@RequestBody String rawBody) {
		try {
			HashMap<String, Object> body = parseAndDecryptPayload(rawBody);
			if (body == null || body.get("parentId") == null) {
				return new ResponseEntity<Object>(HttpStatus.BAD_REQUEST);
			}
			return userByParentId(String.valueOf(body.get("parentId")));
		} catch (Exception e) {
			log.error("JWT verification or decryption failed", e);
			return new ResponseEntity<Object>(HttpStatus.UNAUTHORIZED);
		}
	}

	@RequestMapping(value = "updateKhataBook/{childId}/{amount}", method = RequestMethod.POST)
	public ResponseEntity<Object> updateKhataBook(@PathVariable String childId, @PathVariable String amount) {

		ResponseBean rbean = new ResponseBean();
		EXUser usersession = com.exchange.security.AuthContext.getCurrentUser();
		if (usersession != null) {
			EXKhataBook khataBook = khataBookRepo.findByChildIdAndParentId(childId, usersession.getId().toString());
			if (khataBook != null) {
				khataBookRepo.delete(khataBook);

			}

			khataBook = new EXKhataBook();
			khataBook.setChildId(childId);
			khataBook.setParentId(usersession.getId().toString());
			khataBook.setAmount(amount);
			khataBookRepo.save(khataBook);
			rbean.setMessage("KhataBook Updated Successfully!");
			rbean.setType("success");
			rbean.setTitle("Success");
			return new ResponseEntity<Object>(rbean, HttpStatus.OK);
		}

		return new ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST);

	}

	@RequestMapping(value = "updateKhataBook", method = RequestMethod.POST)
	public ResponseEntity<Object> updateKhataBookByParam(@RequestParam String childId, @RequestParam String amount) {
		return updateKhataBook(childId, amount);
	}

	@RequestMapping(value = "viewKhataBook/{childId}", method = RequestMethod.GET)
	public ResponseEntity<Object> viewKhataBook(@PathVariable String childId) {

		EXUser usersession = com.exchange.security.AuthContext.getCurrentUser();
		if (usersession != null) {
			EXKhataBook khataBook = khataBookRepo.findByChildIdAndParentId(childId, usersession.getId().toString());

			return new ResponseEntity<Object>(khataBook, HttpStatus.OK);
		}

		return new ResponseEntity<Object>(HttpStatus.BAD_REQUEST);

	}

	@RequestMapping(value = "viewKhataBook", method = RequestMethod.GET)
	public ResponseEntity<Object> viewKhataBookByParam(@RequestParam String childId) {
		return viewKhataBook(childId);
	}

	@RequestMapping(value = "/lenadena/{parentid}/{usertype}", method = RequestMethod.GET)
	public ResponseEntity<Object> lenadena(@PathVariable("parentid") String parentid,
			@PathVariable("usertype") Integer usertype, @RequestParam Boolean active, @RequestParam String type) {
		DecimalFormat df = new DecimalFormat("#0.00");
		ArrayList<EXUser> list = new ArrayList<EXUser>();
		EXUser usersession = com.exchange.security.AuthContext.getCurrentUser();

		ArrayList<EXUser> master = new ArrayList<EXUser>();
		ArrayList<EXUser> totalList = new ArrayList<EXUser>();
		ArrayList<EXUser> client = new ArrayList<EXUser>();
		LinkedHashMap<String, Object> hm = new LinkedHashMap<String, Object>();
		LinkedHashMap<String, Object> hm1 = new LinkedHashMap<String, Object>();
		DecimalFormat df1 = new DecimalFormat("#0");

		if (usersession != null) {
			list = exUserService.getUserByAparentId(parentid, active, usertype, type, usersession.getId(),false);
			EXUser userbean = new EXUser();
			try {
				BigDecimal creditRef = new BigDecimal("0.0");
				BigDecimal availableBalance = new BigDecimal("0.0");
				Double uplineAmount = 0.0;
				Double availableBalanceWithPnl = 0.0;
				Double profitLoss = 0.0;
				HashMap<String, Object> lena = new HashMap<String, Object>();
				HashMap<String, Object> dena = new HashMap<String, Object>();
				ArrayList<EXUser> lenalist = new ArrayList<EXUser>();
				ArrayList<EXUser> denalist = new ArrayList<EXUser>();
				EXUser ubean = null;
				if (list.size() > 0) {
					for (EXUser bean : list) {
						ubean = new EXUser();
						if (bean.getUsertype() == 3) {
							bean.setUplineAmount(Double.valueOf(df1.format(bean.getUplineAmount())));
							if (bean.getUplineAmount() != 0 && bean.getUplineAmount() < 0) {
								bean.setAvailableBalanceWithPnl((bean.getAvailableBalance().doubleValue()
										- nativeQueryDao.userCurrentExpo(bean.getUserid()))
										+ bean.getAvailableBalanceWithPnl());
								ubean.setUserid(bean.getUserid());
								ubean.setUplineAmount(bean.getUplineAmount());
								ubean.setParentid(bean.getParentid());
								ubean.setUsername(bean.getUsername());
								ubean.setUsertype(bean.getUsertype());
								ubean.setHisabkitabtype(bean.getHisabkitabtype());
								lenalist.add(ubean);

							} else if (bean.getUplineAmount() != 0 && bean.getUplineAmount() > 0) {
								bean.setAvailableBalanceWithPnl((bean.getAvailableBalance().doubleValue()
										- nativeQueryDao.userCurrentExpo(bean.getUserid()))
										+ bean.getAvailableBalanceWithPnl());
								ubean.setUserid(bean.getUserid());
								ubean.setUplineAmount(bean.getUplineAmount());
								ubean.setParentid(bean.getParentid());
								ubean.setUsername(bean.getUsername());
								ubean.setUsertype(bean.getUsertype());
								ubean.setHisabkitabtype(bean.getHisabkitabtype());
								
								denalist.add(ubean);

							}

						} else {
							bean.setUplineAmount(Double.valueOf(df1.format(-bean.getUplineAmount())));

							if (bean.getUplineAmount() != 0 && bean.getUplineAmount() < 0) {
								bean.setAvailableBalanceWithPnl((bean.getAvailableBalance().doubleValue()
										- nativeQueryDao.userCurrentExpo(bean.getUserid()))
										+ bean.getAvailableBalanceWithPnl());
								ubean.setUserid(bean.getUserid());
								ubean.setUplineAmount(bean.getUplineAmount());
								ubean.setParentid(bean.getParentid());
								ubean.setUsername(bean.getUsername());
								ubean.setUsertype(bean.getUsertype());
								ubean.setHisabkitabtype(bean.getHisabkitabtype());
								
								lenalist.add(ubean);

							} else if (bean.getUplineAmount() != 0 && bean.getUplineAmount() > 0) {
								bean.setAvailableBalanceWithPnl((bean.getAvailableBalance().doubleValue()
										- nativeQueryDao.userCurrentExpo(bean.getUserid()))
										+ bean.getAvailableBalanceWithPnl());
								ubean.setUserid(bean.getUserid());
								ubean.setUplineAmount(bean.getUplineAmount());
								ubean.setParentid(bean.getParentid());
								ubean.setUsername(bean.getUsername());
								ubean.setUsertype(bean.getUsertype());
								ubean.setHisabkitabtype(bean.getHisabkitabtype());
								
								denalist.add(ubean);

							}

						}

					}

					hm1.put("lena", lenalist);
					hm1.put("dena", denalist);

					hm.put("data", hm1);
					hm.put("status", "Success");
					return new ResponseEntity<Object>(hm, HttpStatus.OK);

				} else {

					hm.put("data", hm1);
					hm.put("status", "Success");
					return new ResponseEntity<Object>(hm, HttpStatus.OK);

				}
			} catch (Exception e) {
				log.error("an exception was thrown", e);
			}

		}

		return new ResponseEntity<Object>(HttpStatus.NO_CONTENT);

	}

	@RequestMapping(value = "/lenadena/{usertype}", method = RequestMethod.GET)
	public ResponseEntity<Object> lenadenaWithoutParent(@PathVariable("usertype") Integer usertype,
			@RequestParam Boolean active, @RequestParam String type) {
		EXUser usersession = com.exchange.security.AuthContext.getCurrentUser();
		if (usersession == null) {
			return new ResponseEntity<Object>(HttpStatus.UNAUTHORIZED);
		}
		return lenadena(usersession.getId().toString(), usertype, active, type);
	}

	/*
	 * @RequestMapping(value = "updateStake", method = RequestMethod.GET) public
	 * ResponseEntity<Object> updateStake() {
	 * 
	 * 
	 * ArrayList<EXUser> list = userRepo.findByUsertype(3); for(EXUser u :list) {
	 * EXStake stk = new EXStake(); stk.setStack1(u.getStack1());
	 * stk.setStack2(u.getStack2()); stk.setStack3(u.getStack3());
	 * stk.setStack4(u.getStack4()); stk.setStack5(u.getStack4());
	 * stk.setStack6(u.getStack6()); stk.setStack7(u.getStack6());
	 * stk.setStack8(u.getStack7()); stk.setStack9(u.getStack9());
	 * stk.setStack1(u.getStack10()); stk.setUserid(u.getUserid());
	 * stakeRepo.save(stk); }
	 * 
	 * return new ResponseEntity<Object>(HttpStatus.BAD_REQUEST);
	 * 
	 * }
	 */

	@Transactional
	@RequestMapping(value = "/casinoBetLockByParent/{id}", method = RequestMethod.PUT)
	public ResponseEntity<Object> casinoBetLockByParent(@PathVariable("id") String id) {
		log.info("inside betLockByParent");
		log.info(EXConstants.LOG_REQUEST + " " + id);
		ResponseBean rbean = new ResponseBean();

		EXUser usersession = com.exchange.security.AuthContext.getCurrentUser();
		if (id != null) {

			EXUser ubean = userRepo.findByid(Integer.parseInt(id));
			try {

				if (ubean.getUsertype() == 5) {
					ArrayList<EXUser> userbeanlist = userRepo.findBySubadminid(id.toString());
					for (EXUser bean : userbeanlist) {
						bean.setIsCasinoBetlock(true);
						bean.setCasinobetlockBy(usersession.getId());
					}
					userRepo.saveAll(userbeanlist);
				} else if (ubean.getUsertype() == 0) {
					ArrayList<EXUser> userbeanlist = userRepo.findBySupermasterid(id.toString());
					for (EXUser bean : userbeanlist) {
						bean.setIsCasinoBetlock(true);
						bean.setCasinobetlockBy(usersession.getId());
					}
					userRepo.saveAll(userbeanlist);
				} else if (ubean.getUsertype() == 1) {
					ArrayList<EXUser> userbeanlist = userRepo.findByMasterid(id.toString());
					for (EXUser bean : userbeanlist) {
						bean.setIsCasinoBetlock(true);

						bean.setCasinobetlockBy(usersession.getId());
					}
					userRepo.saveAll(userbeanlist);
				} else if (ubean.getUsertype() == 2) {
					ArrayList<EXUser> userbeanlist = userRepo.findByDealerid(id.toString());
					for (EXUser bean : userbeanlist) {
						bean.setIsCasinoBetlock(true);

						bean.setCasinobetlockBy(usersession.getId());
					}
					userRepo.saveAll(userbeanlist);
				} else if (ubean.getUsertype() == 3) {
					ubean.setIsCasinoBetlock(true);
					ubean.setCasinobetlockBy(usersession.getId());
					userRepo.save(ubean);
					
				}

				rbean.setMessage("Bet Locked success fully!");
				rbean.setType("success");
				rbean.setTitle("Success");
				return new ResponseEntity<Object>(rbean, HttpStatus.OK);

			} catch (Exception e) {
				e.printStackTrace();
			}
			rbean.setMessage("Somthing went wrong!");
			rbean.setType("error");
			rbean.setTitle("Oops...");
		}

		rbean.setMessage("Somthing went wrong!");
		rbean.setType("error");
		rbean.setTitle("Oops...");
		return new ResponseEntity<Object>(rbean, HttpStatus.OK);

	}

	@RequestMapping(value = "/casinoBetLockByParent", method = {RequestMethod.PUT, RequestMethod.POST}, consumes = "application/json")
	public ResponseEntity<Object> casinoBetLockByParentByPayload(@RequestBody String rawBody) {
		try {
			HashMap<String, Object> body = parseAndDecryptPayload(rawBody);
			if (body == null || body.get("id") == null) {
				return new ResponseEntity<Object>(HttpStatus.BAD_REQUEST);
			}
			return casinoBetLockByParent(String.valueOf(body.get("id")));
		} catch (Exception e) {
			log.error("JWT verification or decryption failed", e);
			return new ResponseEntity<Object>(HttpStatus.UNAUTHORIZED);
		}
	}

	@Transactional
	@RequestMapping(value = "/casinobetUnLockByParent/{id}", method = RequestMethod.PUT)
	public ResponseEntity<Object> casinobetUnLockByParent(@PathVariable("id") String id) {
		log.info("inside betUnLockByParent");
		log.info(EXConstants.LOG_REQUEST + " " + id);
		ResponseBean rbean = new ResponseBean();

		EXUser usersession = com.exchange.security.AuthContext.getCurrentUser();
		if (id != null) {

			EXUser ubean = userRepo.findByid(Integer.parseInt(id));
			try {

				if (ubean.getUsertype() == 5) {
					ArrayList<EXUser> userbeanlist = userRepo.findBySubadminid(id.toString());
					for (EXUser bean : userbeanlist) {
						 if(bean.getIsCasinoBetlock()) {
							 if (bean.getCasinobetlockBy().toString().equalsIgnoreCase(usersession.getId().toString())) {

									bean.setCasinobetlockBy(0);
									bean.setIsCasinoBetlock(false);
									userRepo.save(bean);
									
								} else {

									rbean.setMessage("Please ask upline to Unlock Bet..");
									rbean.setType("error");
									rbean.setTitle("Oops...");
									return new ResponseEntity<Object>(rbean, HttpStatus.OK);
								}
						 }
					}
				} else if (ubean.getUsertype() == 0) {
					ArrayList<EXUser> userbeanlist = userRepo.findBySupermasterid(id.toString());
					for (EXUser bean : userbeanlist) {
						if(bean.getIsCasinoBetlock()) {
							if (bean.getCasinobetlockBy().toString().equalsIgnoreCase(usersession.getId().toString())) {

								bean.setCasinobetlockBy(0);
								bean.setIsCasinoBetlock(false);
								userRepo.save(bean);
								
							} else {

								rbean.setMessage("Please ask upline to Unlock Bet..");
								rbean.setType("error");
								rbean.setTitle("Oops...");
								return new ResponseEntity<Object>(rbean, HttpStatus.OK);
							}
						}
						
					}
				} else if (ubean.getUsertype() == 1) {
					ArrayList<EXUser> userbeanlist = userRepo.findByMasterid(id.toString());
					for (EXUser bean : userbeanlist) {
						
						if(bean.getIsCasinoBetlock()) {
							if (bean.getCasinobetlockBy().toString().equalsIgnoreCase(usersession.getId().toString())) {

								bean.setCasinobetlockBy(0);
								bean.setIsCasinoBetlock(false);
								userRepo.save(bean);
								
							} else {

								rbean.setMessage("Please ask upline to Unlock Bet..");
								rbean.setType("error");
								rbean.setTitle("Oops...");
								return new ResponseEntity<Object>(rbean, HttpStatus.OK);
							}
						}
						
					}
				} else if (ubean.getUsertype() == 2) {
					ArrayList<EXUser> userbeanlist = userRepo.findByDealerid(id.toString());
					for (EXUser bean : userbeanlist) {
						
						if(bean.getIsCasinoBetlock()) {
							if (bean.getCasinobetlockBy().toString().equalsIgnoreCase(usersession.getId().toString())) {

								bean.setCasinobetlockBy(0);
								bean.setIsCasinoBetlock(false);
								userRepo.save(bean);
								
							} else {

								rbean.setMessage("Please ask upline to Unlock Bet..");
								rbean.setType("error");
								rbean.setTitle("Oops...");
								return new ResponseEntity<Object>(rbean, HttpStatus.OK);
							}
						}
						
					}
				} else if (ubean.getUsertype() == 3) {
					
					if(ubean.getIsCasinoBetlock()) {
						if (ubean.getCasinobetlockBy().toString().equalsIgnoreCase(usersession.getId().toString())) {

							ubean.setCasinobetlockBy(0);
							ubean.setIsCasinoBetlock(false);

						} else {

							rbean.setMessage("Please ask upline to Unlock Bet..");
							rbean.setType("error");
							rbean.setTitle("Oops...");
							return new ResponseEntity<Object>(rbean, HttpStatus.OK);
						}
						userRepo.save(ubean);
					}
					
				}

				rbean.setMessage("Bet Un Locked success fully!");
				rbean.setType("success");
				rbean.setTitle("Success");
				return new ResponseEntity<Object>(rbean, HttpStatus.OK);

			} catch (Exception e) {
				e.printStackTrace();
			}
			rbean.setMessage("Somthing went wrong!");
			rbean.setType("error");
			rbean.setTitle("Oops...");
		}

		rbean.setMessage("Somthing went wrong!");
		rbean.setType("error");
		rbean.setTitle("Oops...");
		return new ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST);

	}

	@RequestMapping(value = "/casinobetUnLockByParent", method = {RequestMethod.PUT, RequestMethod.POST}, consumes = "application/json")
	public ResponseEntity<Object> casinobetUnLockByParentByPayload(@RequestBody String rawBody) {
		try {
			HashMap<String, Object> body = parseAndDecryptPayload(rawBody);
			if (body == null || body.get("id") == null) {
				return new ResponseEntity<Object>(HttpStatus.BAD_REQUEST);
			}
			return casinobetUnLockByParent(String.valueOf(body.get("id")));
		} catch (Exception e) {
			log.error("JWT verification or decryption failed", e);
			return new ResponseEntity<Object>(HttpStatus.UNAUTHORIZED);
		}
	}

	@RequestMapping(value = "/userHerarchy/{id}", method = RequestMethod.GET, produces = "application/json")
	public ResponseEntity<Object> getUserHierarchy(@PathVariable("id") String id) {


		EXUser usersession = com.exchange.security.AuthContext.getCurrentUser();
		Map<String, Object> response = new HashMap<String, Object>();

		try {
			if (usersession != null) {
				Optional<ExMatchOddsBetMongo> responseObj = exMatchOddsBetMongoRepos.findById(id);

				if (responseObj.isPresent()) {
					
				
					String userchain = responseObj.get().getUserchain();
					
					ArrayList<Integer> ids = new ArrayList<>();

					String qid = null;

					if (usersession.getUsertype() == 4) {
						qid = responseObj.get().getAdminid();
					} 

					if(qid != null)
						ids.add(Integer.parseInt(qid));
					
					
					if (userchain.contains("sba")
							&& (usersession.getUsertype() == 5 || usersession.getUsertype() == 4)) {
						ids.add(Integer.parseInt(responseObj.get().getSubadminid())); 
					}
					if (userchain.contains("su") && (usersession.getUsertype() == 5 || usersession.getUsertype() == 4|| usersession.getUsertype() == 0)) {
						ids.add(Integer.parseInt(responseObj.get().getSupermasterid()));
					}
					if (userchain.contains("m") && (usersession.getUsertype() == 5 || usersession.getUsertype() == 4 || usersession.getUsertype() == 0 || usersession.getUsertype() == 1)) {
						ids.add(Integer.parseInt(responseObj.get().getMasterid()));
					}
					if (userchain.contains("d") && (usersession.getUsertype() == 5 || usersession.getUsertype() == 4|| usersession.getUsertype() == 0 || usersession.getUsertype() == 1
							|| usersession.getUsertype() == 2)) {
						ids.add(Integer.parseInt(responseObj.get().getDealerid()));
					}
					 
					List<String> result = userRepo.findByIds(ids);

					String resultObj = StringUtils.join(result, "->");

					response.put("response", resultObj);

					return new ResponseEntity<Object>(response, HttpStatus.OK);
				}
			}
		}
		catch (Exception e) {
			log.info("Exception Occured: " + e.getMessage());
			response.put("response", e.getMessage());
			return new ResponseEntity<Object>(response, HttpStatus.BAD_REQUEST);
		}
		return new ResponseEntity<Object>(response, HttpStatus.BAD_REQUEST);
	}

	@RequestMapping(value = "/userHerarchy", method = RequestMethod.POST, consumes = "application/json", produces = "application/json")
	public ResponseEntity<Object> getUserHierarchyByPayload(@RequestBody String rawBody) {
		try {
			HashMap<String, Object> body = parseAndDecryptPayload(rawBody);
			if (body == null || body.get("id") == null) {
				return new ResponseEntity<Object>(HttpStatus.BAD_REQUEST);
			}
			return getUserHierarchy(String.valueOf(body.get("id")));
		} catch (Exception e) {
			log.error("JWT verification or decryption failed", e);
			return new ResponseEntity<Object>(HttpStatus.UNAUTHORIZED);
		}
	}
	
	@RequestMapping(value = "/powerUser", method = RequestMethod.GET)
	public ResponseEntity<Object> powerUser() {
		ArrayList<EXUser> list = new ArrayList<EXUser>();
		EXUser usersession = com.exchange.security.AuthContext.getCurrentUser();

	
		if (usersession != null) {
			try {
				list = userRepo.findByUsertype(6);
				
				return new ResponseEntity<Object>(list, HttpStatus.OK);

			} catch (Exception e) {
				log.error("an exception was thrown", e);
			}

		}

		return new ResponseEntity<Object>(HttpStatus.NO_CONTENT);

	}
	
	@RequestMapping(value = "/currentPartnership/{userId}", method = RequestMethod.GET)
	public ResponseEntity<Object> currentPartnership(@PathVariable String userId) {
		EXUser usersession = com.exchange.security.AuthContext.getCurrentUser();

	
		if (usersession != null) {
			try {
				
				EXUser bean = userRepo.findByUserid(userId);
				return new ResponseEntity<Object>(bean, HttpStatus.OK);

			} catch (Exception e) {
				log.error("an exception was thrown", e);
			}

		}

		return new ResponseEntity<Object>(HttpStatus.NO_CONTENT);

	}

	@RequestMapping(value = "/currentPartnership", method = RequestMethod.POST, consumes = "application/json")
	public ResponseEntity<Object> currentPartnershipByPayload(@RequestBody String rawBody) {
		try {
			HashMap<String, Object> body = parseAndDecryptPayload(rawBody);
			if (body == null || body.get("userId") == null) {
				return new ResponseEntity<Object>(HttpStatus.BAD_REQUEST);
			}
			return currentPartnership(String.valueOf(body.get("userId")));
		} catch (Exception e) {
			log.error("JWT verification or decryption failed", e);
			return new ResponseEntity<Object>(HttpStatus.UNAUTHORIZED);
		}
	}
	
	@RequestMapping(value = "updatePartnerShip/{subadminId}/{partnership}/{type}/{deletePass}", method = RequestMethod.POST)
	
	public ResponseEntity<Object> updatePartnerShip(@PathVariable String subadminId, @PathVariable BigDecimal partnership,@PathVariable String type,@PathVariable String deletePass) {

		ResponseBean rbean = new ResponseBean();
		EXUser usersession = com.exchange.security.AuthContext.getCurrentUser();
		if (usersession != null) {
			
			
			//90 subadmin
			//90 baata kisi ko
			if(deletePass.equalsIgnoreCase("rahulgandhi")) {
				if(!type.equalsIgnoreCase("-1")) {
					Boolean value=true;
					EXUser usr = userRepo.findByUserid(subadminId);
					if(usr!=null) {
						ArrayList<EXUser> usrlist = userRepo.findBySubadminid(usr.getId().toString());
						for(EXUser bn :usrlist) {
							
							
							if(type.equalsIgnoreCase("sport")) {
								BigDecimal par = bn.getSupermastepartnership().add(bn.getMasterpartership()).add(bn.getDelearpartership());
								
								if(par.compareTo(partnership) ==1) {
									value =false;
									rbean.setMessage("Partnership  Can Not be changed please downgarade Partnership..");
									rbean.setType("error");
									rbean.setTitle("Oops...");
									return new ResponseEntity<Object>(rbean, HttpStatus.OK);
								}
							}else if(type.equalsIgnoreCase("casino")) {
								BigDecimal par = bn.getSupermastepartnershipc().add(bn.getMasterpartershipc()).add(bn.getDelearpartershipc());
								
							
									if(par.compareTo(partnership) ==1) {
										value =false;
										rbean.setMessage("Partnership  Can Not be changed please downgarade Partnership..");
										rbean.setType("error");
										rbean.setTitle("Oops...");
										return new ResponseEntity<Object>(rbean, HttpStatus.OK);
									}
															
							
						}
					}		
						if(value) {
						
							
							HashMap<String, Object> hm = new HashMap<String, Object>();
							hm.put("subadminid", subadminId);
							hm.put("userid", usr.getUserid());
							hm.put("partnership", partnership);
							hm.put("subadminpartnership", partnership);
							hm.put("ptype", type);
							
							
							String result = mysqlProcedureDao.updatePartnership(hm);
							if (result.equalsIgnoreCase(EXConstants.Success)) {
								rbean.setMessage("Partnership Changed Successfully..");
								rbean.setType("success");
								rbean.setTitle("Success");
								return new ResponseEntity<Object>(rbean, HttpStatus.OK);
							} else {
								rbean.setMessage("Somthing went wrong!");
								rbean.setType("error");
								rbean.setTitle("Oops...");
							}
				
						}else {
							rbean.setMessage("Partnership  Can Not be changed please downgarade Partnership..");
							rbean.setType("error");
							rbean.setTitle("Oops...");
						}
					 
					return new ResponseEntity<Object>(rbean, HttpStatus.OK);
				}
			}else {
				rbean.setMessage("Please select Type...");
				rbean.setType("error");
				rbean.setTitle("Oops...");
				return new ResponseEntity<Object>(rbean, HttpStatus.OK);
			}
				
			}else {
				rbean.setMessage("Please enter CorrectPassword...");
				rbean.setType("error");
				rbean.setTitle("Oops...");
				return new ResponseEntity<Object>(rbean, HttpStatus.OK);
			}
			

		
	}
		return new ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST);

 }
	
	@RequestMapping(value = "/testApi",method = RequestMethod.GET)
	public boolean testApi(){

		DecimalFormat df1 = new DecimalFormat("#0");
	//	System.out.println(df1.format(8.2));
		
		return true;
  

	}
	
	@RequestMapping(value = "/closedAccount/{parentid}/{usertype}", method = RequestMethod.GET)
	public ResponseEntity<Object> closedAccount(@PathVariable("parentid") String parentid,
			@PathVariable("usertype") Integer usertype, @RequestParam Boolean active, @RequestParam String type) {
		log.info("inside userList");
		DecimalFormat df = new DecimalFormat("#0.00");
		ArrayList<EXUser> list = new ArrayList<EXUser>();
		EXUser usersession = com.exchange.security.AuthContext.getCurrentUser();

		ArrayList<EXUser> master = new ArrayList<EXUser>();
		ArrayList<EXUser> totalList = new ArrayList<EXUser>();
		ArrayList<EXUser> client = new ArrayList<EXUser>();
		LinkedHashMap<String, Object> hm = new LinkedHashMap<String, Object>();
		LinkedHashMap<String, Object> hm1 = new LinkedHashMap<String, Object>();
		DecimalFormat df1 = new DecimalFormat("#0");

		if (usersession != null) {
			list = exUserService.getUserByAparentId(parentid, active, usertype, type, usersession.getId(),true);
			EXUser userbean = new EXUser();
			try {
				BigDecimal creditRef = new BigDecimal("0.0");
				BigDecimal availableBalance = new BigDecimal("0.0");
				Double uplineAmount = 0.0;
				Double availableBalanceWithPnl = 0.0;
				Double profitLoss = 0.0;
				Double balance = 0.0;
				if (list.size() > 0) {
					for (EXUser bean : list) {
						if (bean.getUsertype() != 6) {

							if (bean.getUsertype() == 3) {

								bean.setCurrentExpo(nativeQueryDao.userCurrentExpo(bean.getUserid()));

								bean.setAvailableBalanceWithPnl((bean.getAvailableBalance().doubleValue()
										- nativeQueryDao.userCurrentExpo(bean.getUserid()))
										+ bean.getAvailableBalanceWithPnl());
								bean.setUplineAmount(Double.valueOf(df1.format(bean.getUplineAmount())));
								bean.setAvailableBalance(new BigDecimal(bean.getAvailableBalanceWithPnl().toString()));
								bean.setBalance(bean.getAvailableBalanceWithPnl().doubleValue());

								CasinoBetLoack cBetLoackbean = casinoBetLockRepo.findByUserid(bean.getId());
							//	System.out.println(bean.getUserid() +"Id==>"+bean.getId());
								if(cBetLoackbean!=null) {
									if(cBetLoackbean.getTabletype().equalsIgnoreCase("B")) {
										bean.setvCasinoLock(true);
										bean.setlCasinoLock(true);
									}else if(cBetLoackbean.getTabletype().equalsIgnoreCase("L")) {
										bean.setvCasinoLock(false);
										bean.setlCasinoLock(true);
									}if(cBetLoackbean.getTabletype().equalsIgnoreCase("V")) {
										bean.setvCasinoLock(true);
										bean.setlCasinoLock(false);
									}
								}else {
									bean.setvCasinoLock(false);
									bean.setlCasinoLock(false);
								}
								client.add(bean);

							} else {
								
								bean.setBalance(bean.getAvailableBalance().doubleValue());
								bean.setAvailableBalanceWithPnl(Double.valueOf(df1.format(userDao.downlineOccupyBalance(bean.getId().toString()))));
								bean.setUplineAmount(Double.valueOf(df1.format(-bean.getUplineAmount())));
								bean.setAvailableBalance(
										bean.getCreditRef().add(new BigDecimal(bean.getUplineAmount())));

								
								CasinoBetLoack cBetLoackbean = casinoBetLockRepo.findByUserid(bean.getId());
						//		System.out.println(bean.getUserid());
								if(cBetLoackbean!=null) {
									if(cBetLoackbean.getTabletype().equalsIgnoreCase("B")) {
										bean.setvCasinoLock(true);
										bean.setlCasinoLock(true);
									}else if(cBetLoackbean.getTabletype().equalsIgnoreCase("L")) {
										bean.setvCasinoLock(false);
										bean.setlCasinoLock(true);
									}if(cBetLoackbean.getTabletype().equalsIgnoreCase("V")) {
										bean.setvCasinoLock(true);
										bean.setlCasinoLock(false);
									}
								}else {
									bean.setvCasinoLock(false);
									bean.setlCasinoLock(false);
								}
								
								master.add(bean);
								
									
							}

							creditRef = creditRef.add(bean.getCreditRef());
							availableBalance = availableBalance.add(bean.getAvailableBalance());
							uplineAmount = uplineAmount + bean.getUplineAmount();
							availableBalanceWithPnl = availableBalanceWithPnl + bean.getAvailableBalanceWithPnl();
							balance = balance + bean.getBalance().doubleValue();

						}

					}
					userbean.setCreditRef(creditRef);
					userbean.setAvailableBalance(availableBalance);
					userbean.setId(usersession.getId());
					userbean.setUplineAmount(uplineAmount);
					userbean.setAvailableBalanceWithPnl(Double.valueOf(df1.format(availableBalanceWithPnl)));
					userbean.setBalance(balance);
					totalList.add(userbean);
					totalList.addAll(master);
					hm1.put("master", master);
					hm1.put("client", client);
					hm1.put("total", totalList);

					hm.put("data", hm1);
					hm.put("status", "Success");
					return new ResponseEntity<Object>(hm, HttpStatus.OK);

				} else {

					hm1.put("master", master);

					hm.put("data", hm1);
					hm.put("status", "Success");
					return new ResponseEntity<Object>(hm, HttpStatus.OK);

				}
			} catch (Exception e) {
				log.error("an exception was thrown", e);
			}

		}

		return new ResponseEntity<Object>(HttpStatus.NO_CONTENT);

	}

	@RequestMapping(value = "/closedAccount/{usertype}", method = RequestMethod.GET)
	public ResponseEntity<Object> closedAccountWithoutParent(@PathVariable("usertype") Integer usertype,
			@RequestParam Boolean active, @RequestParam String type) {
		EXUser usersession = com.exchange.security.AuthContext.getCurrentUser();
		if (usersession == null) {
			return new ResponseEntity<Object>(HttpStatus.UNAUTHORIZED);
		}
		return closedAccount(usersession.getId().toString(), usertype, active, type);
	}
	
	@Transactional
	@RequestMapping(value = "/changeCredtRef", method = RequestMethod.POST, consumes = "application/json")
	public ResponseEntity<Object> changeCredtRef(@RequestBody HashMap<String, String> requestData) {
		log.info("inside changeCredtRef");
		log.info(EXConstants.LOG_REQUEST + " " + requestData);
		EXUser usersession = com.exchange.security.AuthContext.getCurrentUser();
		ResponseBean rbean = new ResponseBean();

		if (usersession != null) {

			try {
				
				Integer amount =Integer.parseInt(requestData.get("amount"));
				if(amount>0 || amount ==0 ) {
					if (requestData.get("password").toLowerCase()
							.equalsIgnoreCase(usersession.getPassword().toLowerCase())) {

						EXUser parentbean = userRepo.findByid(Integer.parseInt(requestData.get("parentid")));
						if (parentbean != null) {

							EXUser childbean = userRepo.findByid(Integer.parseInt(requestData.get("childid")));
							HashMap<String, Object> hm1 = new HashMap<String, Object>();

							hm1.put("amount", Double.parseDouble(requestData.get("amount")));
							hm1.put("parentuserid", parentbean.getUserid());
							hm1.put("childuserid", childbean.getUserid());
							hm1.put("parentid", usersession.getId());
							hm1.put("childid", childbean.getId());
							hm1.put("descreption", "credit ref chnage by"+usersession.getUserid()+"to"+childbean.getUserid());
							
							String message1 = mysqlProcedureDao.changeCreditRef(hm1);

							if (message1.equalsIgnoreCase(EXConstants.Success)) {
								rbean.setMessage("Credited Limit Change Successfully..!");
								rbean.setType("success");
								rbean.setTitle("Success");
							} else {
								rbean.setMessage(message1);
								rbean.setType("error");
								rbean.setTitle("Oops...");
							}

						}
					} else {
						rbean.setMessage(EXConstants.passwordNotOk);
						rbean.setType("error");
						rbean.setTitle("Oops...");
					}
				}else {
					rbean.setMessage("Please enter Valid Amount..");
					rbean.setType("error");
					rbean.setTitle("Oops...");
				}
				

				return new ResponseEntity<Object>(rbean, HttpStatus.OK);

			} catch (Exception e) {
				e.printStackTrace();
				return new ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST);

			}

		} else {
			rbean.setMessage("Please Login to Continue!");
			rbean.setType("error");
			rbean.setTitle("Oops...");

		}

		return new ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST);

	}

	@RequestMapping(value = "updatePartnerShip", method = RequestMethod.POST, consumes = "application/json")
	public ResponseEntity<Object> updatePartnerShipByPayload(@RequestBody String rawBody) {
		try {
			HashMap<String, Object> body = parseAndDecryptPayload(rawBody);
			if (body == null || body.get("subadminId") == null || body.get("partnership") == null || body.get("type") == null
					|| body.get("deletePass") == null) {
				return new ResponseEntity<Object>(HttpStatus.BAD_REQUEST);
			}
			String subadminId = String.valueOf(body.get("subadminId"));
			BigDecimal partnership = new BigDecimal(String.valueOf(body.get("partnership")));
			String type = String.valueOf(body.get("type"));
			String deletePass = String.valueOf(body.get("deletePass"));
			return updatePartnerShip(subadminId, partnership, type, deletePass);
		} catch (Exception e) {
			log.error("JWT verification or decryption failed", e);
			return new ResponseEntity<Object>(HttpStatus.UNAUTHORIZED);
		}
	}
	
	
	@PutMapping(RouteConstants.ACCOUNT_LOCK_BYPARENT + "/{id}")
	public ResponseEntity<Object> accouCloseByParent(@PathVariable("id") Integer id) {
		log.info("inside closedAccountByParent");
		log.info(EXConstants.LOG_REQUEST + " " + id);
		ResponseBean rbean = new ResponseBean();
		if (null == id || id <= 0) {
			rbean.setMessage("Somthing went wrong!");
			rbean.setType("error");
			rbean.setTitle("Oops...");
			return new ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST);
		}
		
		EXUser sessionUser = null;
		if (null != com.exchange.security.AuthContext.getCurrentUser())
			sessionUser = com.exchange.security.AuthContext.getCurrentUser();
		if (null == sessionUser || null == sessionUser.getUserid() 
				|| sessionUser.getUserid().length() == 0) {
			rbean.setMessage("Somthing went wrong!");
			rbean.setType("error");
			rbean.setTitle("Oops...");
			return new ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST);
		}
		
		EXUser ubean = userRepo.findByid(id);
		if (null == ubean) {
			rbean.setMessage("Invalid User Detail");
			rbean.setType("error");
			rbean.setTitle("Oops...");
			return new ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST);
		}
		if (!ubean.getParentid().equals(sessionUser.getId() + "")) {
			rbean.setMessage("Invalid User Detail");
			rbean.setType("error");
			rbean.setTitle("Oops...");
			return new ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST);
		}
		
		ubean.setIsaccountclosed(true);
		ubean.setAccountclosedby(sessionUser.getId());
		ubean.setAccountclosedbyParent(true);
		if (null != userRepo.save(ubean)) {
			rbean.setMessage("Account Locked success fully!");
			rbean.setType("success");
			rbean.setTitle("Success");
			return new ResponseEntity<Object>(rbean, HttpStatus.OK);
		} else {
			rbean.setMessage("Unable To Lock User");
			rbean.setType("error");
			rbean.setTitle("Oops...");
			return new ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST);
		}
		
//
//		EXUser usersession = com.exchange.security.AuthContext.getCurrentUser();
//		if (id != null) {
//
//			EXUser ubean = userRepo.findByid(Integer.parseInt(id));
//			try {
//
//				if (ubean.getUsertype() == 5) {
//					ArrayList<EXUser> userbeanlist = userRepo.findBySubadminid(id.toString());
//					for (EXUser bean : userbeanlist) {
//						bean.setIsaccountclosed(true);
//						bean.setAccountclosedbyParent(true);
//					}
//					userRepo.saveAll(userbeanlist);
//				} else if (ubean.getUsertype() == 0) {
//					ArrayList<EXUser> userbeanlist = userRepo.findBySupermasterid(id.toString());
//					for (EXUser bean : userbeanlist) {
//						bean.setIsaccountclosed(true);
//						bean.setAccountclosedbyParent(true);
//						
//					}
//					userRepo.saveAll(userbeanlist);
//				} else if (ubean.getUsertype() == 1) {
//					ArrayList<EXUser> userbeanlist = userRepo.findByMasterid(id.toString());
//					for (EXUser bean : userbeanlist) {
//						bean.setIsaccountclosed(true);
//						bean.setAccountclosedbyParent(true);
//					}
//					userRepo.saveAll(userbeanlist);
//				} else if (ubean.getUsertype() == 2) {
//					ArrayList<EXUser> userbeanlist = userRepo.findByDealerid(id.toString());
//					for (EXUser bean : userbeanlist) {
//						bean.setIsaccountclosed(true);
//						bean.setAccountclosedbyParent(true);
//					}
//					userRepo.saveAll(userbeanlist);
//				} else if (ubean.getUsertype() == 3) {
//					ubean.setIsaccountclosed(true);
//					ubean.setAccountclosedbyParent(true);
//					userRepo.save(ubean);
//					
//				}
//
//				rbean.setMessage("Account Closed success fully!");
//				rbean.setType("success");
//				rbean.setTitle("Success");
//				return new ResponseEntity<Object>(rbean, HttpStatus.OK);
//
//			} catch (Exception e) {
//				e.printStackTrace();
//			}
//			rbean.setMessage("Somthing went wrong!");
//			rbean.setType("error");
//			rbean.setTitle("Oops...");
//		}

//		rbean.setMessage("Somthing went wrong!");
//		rbean.setType("error");
//		rbean.setTitle("Oops...");
//		return new ResponseEntity<Object>(rbean, HttpStatus.OK);

	}

	@RequestMapping(value = RouteConstants.ACCOUNT_LOCK_BYPARENT, method = {RequestMethod.PUT, RequestMethod.POST}, consumes = "application/json")
	public ResponseEntity<Object> accouCloseByParentByPayload(@RequestBody String rawBody) {
		try {
			HashMap<String, Object> body = parseAndDecryptPayload(rawBody);
			if (body == null || body.get("id") == null) {
				return new ResponseEntity<Object>(HttpStatus.BAD_REQUEST);
			}
			Integer id = Integer.valueOf(String.valueOf(body.get("id")));
			return accouCloseByParent(id);
		} catch (Exception e) {
			log.error("JWT verification or decryption failed", e);
			return new ResponseEntity<Object>(HttpStatus.UNAUTHORIZED);
		}
	}

	@PutMapping(RouteConstants.ACCOUNT_UNLOCK_BYPARENT + "/{id}")
	public ResponseEntity<Object> accountOpenByParent(@PathVariable("id") Integer id) {
		log.info("inside open accountby Parent");
		log.info(EXConstants.LOG_REQUEST + " " + id);
		ResponseBean rbean = new ResponseBean();
		if (null == id || id <= 0) {
			rbean.setMessage("Somthing went wrong!");
			rbean.setType("error");
			rbean.setTitle("Oops...");
			return new ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST);
		}
		
		EXUser sessionUser = null;
		if (null != com.exchange.security.AuthContext.getCurrentUser())
			sessionUser = com.exchange.security.AuthContext.getCurrentUser();
		if (null == sessionUser || null == sessionUser.getUserid() 
				|| sessionUser.getUserid().length() == 0) {
			rbean.setMessage("Somthing went wrong!");
			rbean.setType("error");
			rbean.setTitle("Oops...");
			return new ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST);
		}
		
		EXUser ubean = userRepo.findByid(id);
		if (null == ubean) {
			rbean.setMessage("Invalid User Detail");
			rbean.setType("error");
			rbean.setTitle("Oops...");
			return new ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST);
		}
		if (!ubean.getParentid().equals(sessionUser.getId() + "")) {
			rbean.setMessage("Invalid User Detail");
			rbean.setType("error");
			rbean.setTitle("Oops...");
			return new ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST);
		}
		
		ubean.setIsaccountclosed(false);
		ubean.setAccountclosedby(0);
		ubean.setAccountclosedbyParent(false);
		if (null != userRepo.save(ubean)) {
			rbean.setMessage("Account Locked success fully!");
			rbean.setType("success");
			rbean.setTitle("Success");
			return new ResponseEntity<Object>(rbean, HttpStatus.OK);
		} else {
			rbean.setMessage("Unable To Lock User");
			rbean.setType("error");
			rbean.setTitle("Oops...");
			return new ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST);
		}
		
//		EXUser usersession = com.exchange.security.AuthContext.getCurrentUser();
//		if (id != null) {
//
//			EXUser ubean = userRepo.findByid(Integer.parseInt(id));
//			try {
//
//				if (ubean.getUsertype() == 5) {
//					ArrayList<EXUser> userbeanlist = userRepo.findBySubadminid(id.toString());
//					for (EXUser bean : userbeanlist) {
//						
//						if(bean.getIsaccountclosed()) {
//
//								bean.setIsaccountclosed(false);
//								bean.setAccountclosedby(0);
//								bean.setAccountclosedbyParent(false);
//							} else {
//
//								rbean.setMessage("Please ask upline to Unlock Bet..");
//								rbean.setType("error");
//								rbean.setTitle("Oops...");
//								return new ResponseEntity<Object>(rbean, HttpStatus.OK);
//							}
//						}
//						
//
//					}
//				} else if (ubean.getUsertype() == 0) {
//					ArrayList<EXUser> userbeanlist = userRepo.findBySupermasterid(id.toString());
//					for (EXUser bean : userbeanlist) {
//						if(bean.getIsaccountclosed()) {
//
//								bean.setIsaccountclosed(false);
//								bean.setAccountclosedby(0);
//								bean.setAccountclosedbyParent(false);
//							} else {
//
//								rbean.setMessage("Please ask upline to Unlock Bet..");
//								rbean.setType("error");
//								rbean.setTitle("Oops...");
//								return new ResponseEntity<Object>(rbean, HttpStatus.OK);
//							}
//						}
//						
//					}
//				} else if (ubean.getUsertype() == 1) {
//					ArrayList<EXUser> userbeanlist = userRepo.findByMasterid(id.toString());
//					for (EXUser bean : userbeanlist) {
//						
//						if(bean.getIsaccountclosed()) {
//
//								bean.setIsaccountclosed(false);
//								bean.setAccountclosedby(0);
//								bean.setAccountclosedbyParent(false);
//							} else {
//
//								rbean.setMessage("Please ask upline to Unlock Bet..");
//								rbean.setType("error");
//								rbean.setTitle("Oops...");
//								return new ResponseEntity<Object>(rbean, HttpStatus.OK);
//							}
//						}
//						
//					}
//				} else if (ubean.getUsertype() == 2) {
//					ArrayList<EXUser> userbeanlist = userRepo.findByDealerid(id.toString());
//					for (EXUser bean : userbeanlist) {
//						if(bean.getIsaccountclosed()) {
//
//								bean.setIsaccountclosed(false);
//								bean.setAccountclosedby(0);
//								bean.setAccountclosedbyParent(false);
//							} else {
//
//								rbean.setMessage("Please ask upline to Unlock Bet..");
//								rbean.setType("error");
//								rbean.setTitle("Oops...");
//								return new ResponseEntity<Object>(rbean, HttpStatus.OK);
//							}
//						}
//						
//					}
//				} else if (ubean.getUsertype() == 3) {
//					if(ubean.getIsaccountclosed()) {
//							ubean.setIsaccountclosed(false);
//							ubean.setAccountclosedby(0);
//							ubean.setAccountclosedbyParent(false);
//						} else {
//
//							rbean.setMessage("Please ask upline to Unlock Bet..");
//							rbean.setType("error");
//							rbean.setTitle("Oops...");
//							return new ResponseEntity<Object>(rbean, HttpStatus.OK);
//						}
//						userRepo.save(ubean);
//					}
//					
//				}
//
//				rbean.setMessage("Account Open success fully!");
//				rbean.setType("success");
//				rbean.setTitle("Success");
//				return new ResponseEntity<Object>(rbean, HttpStatus.OK);
//
//			} catch (Exception e) {
//				e.printStackTrace();
//			}
//			rbean.setMessage("Somthing went wrong!");
//			rbean.setType("error");
//			rbean.setTitle("Oops...");
//		}
//
//		rbean.setMessage("Somthing went wrong!");
//		rbean.setType("error");
//		rbean.setTitle("Oops...");
//		return new ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST);

	}

	@RequestMapping(value = RouteConstants.ACCOUNT_UNLOCK_BYPARENT, method = {RequestMethod.PUT, RequestMethod.POST}, consumes = "application/json")
	public ResponseEntity<Object> accountOpenByParentByPayload(@RequestBody String rawBody) {
		try {
			HashMap<String, Object> body = parseAndDecryptPayload(rawBody);
			if (body == null || body.get("id") == null) {
				return new ResponseEntity<Object>(HttpStatus.BAD_REQUEST);
			}
			Integer id = Integer.valueOf(String.valueOf(body.get("id")));
			return accountOpenByParent(id);
		} catch (Exception e) {
			return new ResponseEntity<Object>(HttpStatus.UNAUTHORIZED);
		}
	}

	
	@RequestMapping(value = "/findbetCountUser", method = RequestMethod.GET)
	public ResponseEntity<Object> findbetCountUser() {
		ResponseBean responseBean = new ResponseBean();
		
		EXUser usersession = com.exchange.security.AuthContext.getCurrentUser();
	//	if (usersession != null) {
			ArrayList<EXUser> user = userRepo.findByBetCount(true);

			if (user.size()>0) {
				return new ResponseEntity<Object>(user, HttpStatus.OK);
			}else {
				return new ResponseEntity<Object>(HttpStatus.OK);
			}
	//	}

		
		
	}
	
	@RequestMapping(value = "/AddBetCountUser/{userid}", method = RequestMethod.POST)
	public ResponseEntity<Object> AddBetCountUser(@PathVariable("userid") String userid) {
		ResponseBean rbean = new ResponseBean();

		if (userid != null) {

			
			EXUser user = userRepo.findByUserid(userid);

			if (user!=null) {
				user.setBetCount(true);
				if (userRepo.save(user) != null) {
					rbean.setMessage("User Added successfully!");
					rbean.setType("success");
					rbean.setTitle("Success");
					return new ResponseEntity<Object>(rbean, HttpStatus.OK);
				}

			}

		}
		return new ResponseEntity<Object>(rbean, HttpStatus.OK);
	}

	@RequestMapping(value = "/AddBetCountUser", method = RequestMethod.POST)
	public ResponseEntity<Object> addBetCountUserByParam(@RequestParam("userid") String userid) {
		return AddBetCountUser(userid);
	}

	@RequestMapping(value = "/RemoveBetCountUser/{userid}", method = RequestMethod.POST)
	public ResponseEntity<Object> RemoveBetCountUser(@PathVariable("userid") String userid) {
		ResponseBean rbean = new ResponseBean();

		if (userid != null) {

			
			EXUser user = userRepo.findByUserid(userid);

			if (user!=null) {
				user.setBetCount(false);
				if (userRepo.save(user) != null) {
					rbean.setMessage("User Removed successfully!");
					rbean.setType("success");
					rbean.setTitle("Success");
					return new ResponseEntity<Object>(rbean, HttpStatus.OK);
				}

			}

		}
		return new ResponseEntity<Object>(rbean, HttpStatus.OK);
	}
	
	@ResponseBody
	@GetMapping(value="/showTransactionPaas/{id}")
	public ModelAndView  listClietnLoginBannerPage(){  

		ModelAndView model = new ModelAndView();
		EXUser user =com.exchange.security.AuthContext.getCurrentUser();
		
			model.setViewName("transactionPass");
		
		

		return model;
	}
	
	@ResponseBody
	@GetMapping(value="/secureOtpLogin")
	public ModelAndView  secureOtpLogin(){  

		ModelAndView model = new ModelAndView();
		EXUser user =com.exchange.security.AuthContext.getCurrentUser();
		
			model.setViewName("secureOtpLogin");
		
		

		return model;
	}
	
	
	
	@ResponseBody
	@GetMapping(value="/secureauth")
	public ModelAndView  showSecureAuthPage(){  

		ModelAndView model = new ModelAndView();
		EXUser user =com.exchange.security.AuthContext.getCurrentUser();
		
		if(user!=null && user.getUsertype() != 3) {
//			model.setViewName("transactionPass");
			EXUser userDb = userRepo.findByUserid(user.getUserid());
			model.addObject("authAppActiveStatus", null != userDb.getAuthappstatus() && userDb.getAuthappstatus()? "Enabled":"Disabled");
			
			model.setViewName("secureauth");
		} else {
			model.setViewName("adminlogin");
		}
		
		
		

		return model;
	}
	
	@ResponseBody
	@GetMapping(value="/firstloingpasschange")
	public ModelAndView  firstLoginPasswordChange(){  

		ModelAndView model = new ModelAndView();
		EXUser user =com.exchange.security.AuthContext.getCurrentUser();
		if(user!=null && user.getUsertype() != 3)
		{
//			model.addObject("bannerimg", adminService.getClinetBanner());
			model.setViewName("first-login-passchange");
		}
		else
		{
			model.setViewName("adminlogin");
		}

		return model;
	}
	
	
	@PostMapping(value="/update-first-login-pass", consumes = "application/json")
	public ResponseEntity<Object> updateFirstLoginPassword(@RequestBody String rawBody) {
		try {
			// Standalone page (no secure AJAX bridge) — parse JSON directly, session auth only
			HashMap<String, Object> body = null;
			String authorization = request.getHeader("Authorization");
			if (authorization != null && authorization.startsWith("Bearer ")) {
				body = parseAndDecryptPayload(rawBody);
			} else {
				com.fasterxml.jackson.databind.ObjectMapper mapper = new com.fasterxml.jackson.databind.ObjectMapper();
				body = mapper.readValue(rawBody, HashMap.class);
			}
			if (body == null || body.get("currentpassword") == null || body.get("confirmpasswrod") == null) {
				return new ResponseEntity<Object>("Invalid request payload", HttpStatus.BAD_REQUEST);
			}
			String currentpassword = String.valueOf(body.get("currentpassword"));
			String confirmpasswrod = String.valueOf(body.get("confirmpasswrod"));

			String passwordMessage = UtilMethods.isPasswordValid(confirmpasswrod);
			if (null != passwordMessage)
				return new ResponseEntity<Object>(passwordMessage, HttpStatus.BAD_REQUEST);

			EXUser currentUser = com.exchange.security.AuthContext.getCurrentUser();
			if (currentUser == null) {
				return new ResponseEntity<Object>("Unauthorized", HttpStatus.UNAUTHORIZED);
			}
			EXUser user = userRepo.findByUserid(currentUser.getUserid());
			if (user != null && user.getUsertype() != 3) {
				if (!user.getPassword().equals(currentpassword)) {
					return new ResponseEntity<Object>("Invalid Current Password", HttpStatus.BAD_REQUEST);
				}
				user.setPassword(confirmpasswrod);
				user.setPasswordtype("new");
				if (null != userRepo.save(user)) {
					return new ResponseEntity<Object>(null != user.getTransactionPasswordAllowed() &&
							user.getTransactionPasswordAllowed() ? "" + user.getTransactionPassword() : "ok", HttpStatus.OK);
				}
			}
			return new ResponseEntity<Object>("Invalid User", HttpStatus.BAD_REQUEST);
		} catch (Exception e) {
			log.error("update-first-login-pass failed", e);
			return new ResponseEntity<Object>(HttpStatus.UNAUTHORIZED);
		}
	}

	private HashMap<String, Object> parseAndDecryptPayload(String rawBody) throws Exception {
		// Verify JWT token
		String authorization = request.getHeader("Authorization");
		if (authorization == null || !authorization.startsWith("Bearer ")) {
			throw new Exception("Missing or invalid JWT token");
		}
		String token = authorization.substring(7);
		if (!jwtTokenUtil.validateToken(token)) {
			throw new Exception("Invalid JWT token");
		}

		// Parse and decrypt if needed
		HashMap<String, Object> body = null;
		if (rawBody != null && !rawBody.isBlank()) {
			if ("1".equals(request.getHeader("X-Encrypted-Request"))) {
				// Encrypted payload
				com.fasterxml.jackson.databind.ObjectMapper mapper = new com.fasterxml.jackson.databind.ObjectMapper();
				HashMap<String, String> encryptedBody = mapper.readValue(rawBody, HashMap.class);
				String decryptedJson = transportEncryptionService.decryptForToken(token, encryptedBody.get("payload"));
				body = mapper.readValue(decryptedJson, HashMap.class);
			} else {
				// Plain JSON
				com.fasterxml.jackson.databind.ObjectMapper mapper = new com.fasterxml.jackson.databind.ObjectMapper();
				body = mapper.readValue(rawBody, HashMap.class);
			}
		}
		return body;
	}

	private String sha256(String value) {
		if (value == null) {
			return null;
		}
		try {
			MessageDigest digest = MessageDigest.getInstance("SHA-256");
			byte[] hash = digest.digest(value.getBytes(StandardCharsets.UTF_8));
			StringBuilder sb = new StringBuilder();
			for (byte b : hash) {
				sb.append(String.format("%02x", b));
			}
			return sb.toString();
		} catch (NoSuchAlgorithmException ex) {
			throw new IllegalStateException("SHA-256 not available", ex);
		}
	}

	private String getClientFingerprint(HttpServletRequest request) {
		String userAgent = request.getHeader("User-Agent");
		if (userAgent == null) {
			userAgent = "unknown";
		}
		return sha256(userAgent);
	}

	private String getCookieValue(HttpServletRequest request, String cookieName) {
		Cookie[] cookies = request.getCookies();
		if (cookies == null) {
			return null;
		}
		for (Cookie cookie : cookies) {
			if (cookieName.equals(cookie.getName())) {
				return cookie.getValue();
			}
		}
		return null;
	}

	private String getAccessTokenFromRequest() {
		String authorization = request.getHeader(HttpHeaders.AUTHORIZATION);
		if (authorization != null && authorization.startsWith("Bearer ")) {
			return authorization.substring(7);
		}

		String token = request.getHeader("X-Auth-Token");
		if (token != null && !token.isBlank()) {
			return token;
		}

		return getCookieValue(request, "jwtToken");
	}

	private boolean wantsEncryptedResponse() {
		return "1".equals(request.getHeader(ENCRYPTED_RESPONSE_HEADER));
	}

	private ResponseEntity<Object> transportResponse(Object body, HttpStatus status) {
		if (body == null || !status.is2xxSuccessful() || !wantsEncryptedResponse()) {
			return new ResponseEntity<Object>(body, status);
		}

		String token = getAccessTokenFromRequest();
		if (token == null || token.isBlank()) {
			return new ResponseEntity<Object>(body, status);
		}

		try {
			HashMap<String, Object> encryptedBody = new HashMap<String, Object>();
			encryptedBody.put("encrypted", true);
			encryptedBody.put("payload",
					transportEncryptionService.encryptForToken(token, objectMapper.writeValueAsString(body)));
			return new ResponseEntity<Object>(encryptedBody, status);
		} catch (Exception ex) {
			log.error("Unable to encrypt response payload", ex);
			return new ResponseEntity<Object>(body, status);
		}
	}

	private <T> T readTransportRequestBody(String rawBody, Class<T> clazz, boolean loginBootstrap) throws Exception {
		String resolvedBody = rawBody;
		if (rawBody != null && !rawBody.isBlank()) {
			if (loginBootstrap && "1".equals(request.getHeader(ENCRYPTED_LOGIN_HEADER))) {
				HashMap<String, String> encryptedBody = objectMapper.readValue(rawBody, HashMap.class);
				resolvedBody = transportEncryptionService.decryptLoginPayload(encryptedBody.get("payload"));
			} else if ("1".equals(request.getHeader(ENCRYPTED_REQUEST_HEADER))) {
				HashMap<String, String> encryptedBody = objectMapper.readValue(rawBody, HashMap.class);
				resolvedBody = transportEncryptionService.decryptForToken(getAccessTokenFromRequest(),
						encryptedBody.get("payload"));
			}
		}
		return objectMapper.readValue(resolvedBody, clazz);
	}

	private void addCookie(HttpServletResponse response, String name, String value, int maxAge, boolean httpOnly) {
		Cookie cookie = new Cookie(name, value == null ? "" : value);
		cookie.setPath("/");
		cookie.setHttpOnly(httpOnly);
		if (maxAge >= 0) {
			cookie.setMaxAge(maxAge);
		}
		response.addCookie(cookie);
	}

	private void setAuthCookies(HttpServletResponse response, String accessToken, String refreshToken) {
		addCookie(response, "jwtToken", accessToken, -1, true);
		addCookie(response, "refreshToken", refreshToken, -1, true);
	}

	private void clearAuthCookies(HttpServletResponse response) {
		addCookie(response, "jwtToken", "", 0, true);
		addCookie(response, "refreshToken", "", 0, true);
		addCookie(response, "csrfToken", "", 0, false);
	}

	private void persistRefreshToken(String userId, String sessionId, String refreshToken, String refreshTokenId,
			HttpServletRequest request) {
		JwtTokenMongo refresh = new JwtTokenMongo();
		refresh.setUserid(userId);
		refresh.setSessionId(sessionId);
		refresh.setTokenId(refreshTokenId);
		String refreshHash = sha256(refreshToken);
		refresh.setToken(refreshTokenId + "-" + System.currentTimeMillis());
		refresh.setTokenHash(refreshHash);
		refresh.setUserAgentHash(getClientFingerprint(request));
		Date now = new Date();
		refresh.setCreatedAt(now);
		refresh.setExpiresAt(new Date(now.getTime() + jwtTokenUtil.getRefreshTokenExpirationMs()));
		refresh.setRevoked(false);
		try {
			jwtTokenMongoRepository.save(refresh);
		} catch (DuplicateKeyException ex) {
			if (jwtTokenMongoRepository.existsById(refreshTokenId)) {
				return;
			}
			refresh.setToken(refreshTokenId + "-" + System.nanoTime() + "-" + UUID.randomUUID());
			jwtTokenMongoRepository.save(refresh);
		}
	}
	
	@GetMapping("/auth/encryption/public-key")
	public ResponseEntity<Object> getTransportPublicKey() {
		HashMap<String, String> response = new HashMap<String, String>();
		response.put("algorithm", "RSA-OAEP-256");
		response.put("publicKey", transportEncryptionService.getLoginPublicKey());
		return new ResponseEntity<Object>(response, HttpStatus.OK);
	}

	//siddarth code

@PostMapping(value = RouteConstants.LOGIN_ADMIN, consumes = "application/json")
	public ResponseEntity<Object> loginadmin(@RequestBody String rawBody) {
		LoginAdminRequest login;
		try {
			login = readTransportRequestBody(rawBody, LoginAdminRequest.class, true);
		} catch (Exception ex) {
			ResponseBean invalidPayload = new ResponseBean();
			invalidPayload.setMessage("Invalid encrypted login payload");
			invalidPayload.setType("error");
			invalidPayload.setTitle("Oops...");
			return new ResponseEntity<Object>(invalidPayload, HttpStatus.BAD_REQUEST);
		}

		ModelAndView model = new ModelAndView();
		EXUser usersession = com.exchange.security.AuthContext.getCurrentUser();
		EXUser user = null;

		
		
		ResponseBean rbean = new ResponseBean();
		String systemipaddress = "";
		try {
			/*
			 * URL url_name = new URL("http://bot.whatismyipaddress.com"); BufferedReader sc
			 * = new BufferedReader(new InputStreamReader(url_name.openStream()));
			 * systemipaddress = sc.readLine().trim();
			 */InetAddress localhost = InetAddress.getLocalHost();
			NetworkInterface network = NetworkInterface.getByInetAddress(localhost);
			
			StringBuilder sb = new StringBuilder();
			if (null != network && null != network.getHardwareAddress()) {
				byte[] mac = network.getHardwareAddress();
				sb.append("");
				if (null != mac)
					for (int i = 0; i < mac.length; i++) {
						sb.append(String.format("%02X%s", mac[i], (i < mac.length - 1) ? "-" : ""));
					}
			}
			Calendar calendar = new GregorianCalendar();
			TimeZone timeZone = calendar.getTimeZone();

			String url = request.getRequestURL().toString();
			String domain = null;
			InetAddress ipAddr1 = InetAddress.getLocalHost();
			List<EXUserLogin> userlogin = null;
			if (usersession != null) {
				

				if (usersession.getUsertype() == 4 || usersession.getUsertype() == 6) {
					userlogin = userLoginRepo.findByUserid(login.getUserid().toLowerCase());

				} else {
					userlogin = userLoginRepo.findByUseridAndLoginIp(login.getUserid().toLowerCase(),
							localhost.getHostAddress().trim());

				}
				// userLoginRepo.delete(userlogin);
			}

			URL url1 = new URL(url);
			domain = url1.getHost();
			if (usersession != null) {
				usersession = null;
			}

			if (login.getUserid() == null) {
				rbean.setMessage("Invalid User");
				rbean.setType("error");
				rbean.setTitle("Oops...");

			}
			if (login.getPassword() == null) {
				rbean.setMessage("Invalid User");
				rbean.setType("error");
				rbean.setTitle("Oops...");

			}
			if (login.getUserid().toLowerCase().equalsIgnoreCase(login.getPassword().toLowerCase())) {
				user = userRepo.findByUserid(login.getUserid().toLowerCase());
				if (user != null) {
					rbean.setMessage("Invalid User* TC");
					rbean.setType("error");
					rbean.setTitle("Oops...");
					model.addObject("result", rbean);
					model.setViewName("loginhome");
					userRepo.save(user);
				}
			} else {
				user = userRepo.findByUseridAndPassword(login.getUserid().toLowerCase(),
						login.getPassword().toLowerCase());

				List<EXUserLogin> existingSession = userLoginRepo.findByUserid(login.getUserid());
				if (existingSession != null && user != null) {
		            // Invalidate the existing session
					if (user.getUsertype() != 4) {
						userLoginRepo.deleteByUserid(login.getUserid());
						jwtTokenMongoRepository.deleteByUserid(login.getUserid());
					}
		        }
				
				if (user == null) {
					rbean.setMessage("Invalid User");
					rbean.setType("error");
					rbean.setTitle("Oops...");

				} else if (user.getUsertype() == 3) {
					rbean.setMessage("Invalid User");
					rbean.setType("error");
					rbean.setTitle("Oops...");

				} else {

//					if (user.getSubadminid().equals("2211") || 
//							user.getSubadminid().equals("58021") ) {
//						rbean.setMessage("Account Locked");
//						rbean.setType("error");
//						rbean.setTitle("Oops...");
//						return new ResponseEntity<Object>(rbean, HttpStatus.OK);
//					}
					UserIp userip = new UserIp();

//		              		req  = InetAddress.getLocalHost();

					/*
					 * appBean appdtl = appBeanRepo.findByid(user.getAppid()); if(user.getUsertype()
					 * != 4) { if(appdtl != null) { String appurl = appdtl.getAppurl();
					 * log.info("appurl: "+appurl+" url:"+url); if(!url.contains(appurl)) {
					 * log.info("Invalid user"); rbean.setMessage("Invalid User");
					 * rbean.setType("error"); rbean.setTitle("Oops..."); return new
					 * ResponseEntity<Object>(rbean, HttpStatus.OK); } } }
					 * 
					 */

					// appBean appdtl = appBeanRepo.findByid(user.getAppid());
					/*
					 * ArrayList<String> items = new
					 * ArrayList(Arrays.asList(appdtl.getAppurl().split("\\s*,\\s*")));
					 * if(!items.contains(domain)){
					 * 
					 * rbean.setMessage("Invalid User"); rbean.setType("error");
					 * rbean.setTitle("Oops..."); return new ResponseEntity<Object>(rbean,
					 * HttpStatus.OK);
					 * 
					 * }
					 */
					SimpleDateFormat dateFormater = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
					String remoteAddr = request.getHeader("X-FORWARDED-FOR");
					if (request != null) {
						remoteAddr = request.getHeader("X-FORWARDED-FOR");
						if (remoteAddr == null || "".equals(remoteAddr)) {
							remoteAddr = request.getRemoteAddr();

						}
					}

					if (user.getUsertype() == 0 || user.getUsertype() == 1 || user.getUsertype() == 2) {
						List<Map<String, Object>> userAndParentLockDetail = userRepo
								.verifyUserAndParentLockAccountLock(user.getUserid());
						if (null != userAndParentLockDetail && userAndParentLockDetail.size() == 1) {
							if (userAndParentLockDetail.get(0).get("accountlock").toString().equals("1")) {
								rbean.setMessage("Account Locked Please contact your Upline..!");
								rbean.setType("error");
								rbean.setTitle("Oops...");
								return new ResponseEntity<Object>(rbean, HttpStatus.OK);
							}
							if (userAndParentLockDetail.get(0).get("isaccountclosed").toString().equals("1")) {
								rbean.setMessage("Account Suspended Please contact your Upline..!");
								rbean.setType("error");
								rbean.setTitle("Oops...");
								return new ResponseEntity<Object>(rbean, HttpStatus.OK);
							}
						} else {
							rbean.setMessage("Account Locked Please contact your Upline..!");
							rbean.setType("error");
							rbean.setTitle("Oops...");
							return new ResponseEntity<Object>(rbean, HttpStatus.OK);
						}
					}
					if (user.getAccountlock()) {
						rbean.setMessage("Account Locked Please contact your Upline..!");
						rbean.setType("error");
						rbean.setTitle("Oops...");

					} else if (user.getIsaccountclosed()) {
						rbean.setMessage("Account Closed Please contact your Upline..!");
						rbean.setType("error");
						rbean.setTitle("Oops...");
						
					} else {
						if (user.getAuthappstatus()) {
							if (login.getOtp() == null) {
								rbean.setMessage("authotprequired");
								rbean.setType("success");//auth_app_otp
								rbean.setTitle("Enter OTP from APP");
								return new ResponseEntity<Object>(rbean, HttpStatus.OK);
							}  else if (!user.getOtp().equalsIgnoreCase(login.getOtp())) {
								rbean.setMessage("Entered OTP is Invalid");
								rbean.setType("error");
								rbean.setTitle("Oops...");
								return new ResponseEntity<Object>(rbean, HttpStatus.OK);
							} else {
								DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
							    LocalDateTime expiryTime = LocalDateTime.parse(user.getOtpexpire(),formatter);
							    if (LocalDateTime.now().isAfter(expiryTime)) {
									rbean.setMessage("Entered OTP is Expired");
									rbean.setType("error");
									rbean.setTitle("Oops...");
									return new ResponseEntity<Object>(rbean, HttpStatus.OK);
							    }
							}
						}
						rbean.setMessage("user Verify Successfully");
						rbean.setType("success");
						rbean.setTitle("Success");

						// Only usertype 4 is allowed to keep multiple active sessions.
						if (user.getUsertype() != 4) {
							userLoginRepo.deleteByUserid(user.getUserid());
							jwtTokenMongoRepository.deleteByUserid(user.getUserid());
						}

						HttpHeaders headers = new HttpHeaders();
						headers.setContentType(MediaType.APPLICATION_JSON);

						headers.add("user-agent",
								"Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/54.0.2840.99 Safari/537.36");

						RestTemplate restTemplate = new RestTemplate();

						JSONObject jObj = new JSONObject();
						jObj.put("userId", login.getUserid());
						jObj.put("password", login.getPassword());

						/*
						 * HttpEntity<String> entity = new HttpEntity<String>(jObj.toString(), headers);
						 * ResponseEntity<String> respEntity =
						 * restTemplate.exchange(EXConstants.BfToken+"auth/login", HttpMethod.POST,
						 * entity, String.class);
						 * 
						 * if (respEntity.getStatusCode() == HttpStatus.OK) {
						 * 
						 * JSONObject obj = new JSONObject(respEntity.getBody());
						 * 
						 * 
						 * 
						 * 
						 * JSONObject(obj.getString("data")).getString("token")); }
						 * 
						 * }
						 */

						String loginSessionId = UUID.randomUUID().toString();
						EXUserLogin userloginToSave = new EXUserLogin();
						userloginToSave.setSessionid(loginSessionId);
						userloginToSave.setUserid(user.getUserid());
						userloginToSave.setLogintime(new Date());
						userloginToSave.setLoginIp(sb.toString());
						if (!user.getPasswordtype().equals("new"))

						{

							rbean.setMessage("oldpass");

						}

						userLoginRepo.save(userloginToSave);

						if ("success".equalsIgnoreCase(rbean.getType())) {
							String accessToken = jwtTokenUtil.generateAccessToken(user.getUserid(), loginSessionId);
							String refreshTokenId = UUID.randomUUID().toString();
							String refreshToken = jwtTokenUtil.generateRefreshToken(user.getUserid(), loginSessionId,
									refreshTokenId);
							persistRefreshToken(user.getUserid(), loginSessionId, refreshToken, refreshTokenId, request);
							rbean.setToken(accessToken);
							response.setHeader("X-Auth-Token", accessToken);
							setAuthCookies(response, accessToken, refreshToken);
						}
					}

				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			log.error("Exception Occured: " + e.getMessage());
		}

		return new ResponseEntity<Object>(rbean, HttpStatus.OK);

	}
	
	@RequestMapping(value = "/getAuthAppStatus", method = RequestMethod.GET)
	public ResponseEntity<Object> GetAuthAppStatus() {
		ResponseAuthApp rbean = new ResponseAuthApp();

		EXUser user = com.exchange.security.AuthContext.getCurrentUser();

		HashMap<String, Object> data = new HashMap<>();

		EXUser user2 = userRepo.getById(user.getId());
		data.put("authappstatus", user2.getAuthappstatus());

		rbean.setData(data);
		rbean.setSuccess(true);
		rbean.setMessage("App Status Fetched Successfully!");

		return new ResponseEntity<Object>(rbean, HttpStatus.OK);
	}

	@GetMapping("/auth/me")
	public ResponseEntity<Object> jwtAuthCheck() {
		EXUser user = com.exchange.security.AuthContext.getCurrentUser();
		if (user == null) {
			ResponseBean rbean = new ResponseBean();
			rbean.setType("error");
			rbean.setTitle("Unauthorized");
			rbean.setMessage("Missing or invalid JWT token");
			return new ResponseEntity<Object>(rbean, HttpStatus.UNAUTHORIZED);
		}

		Map<String, Object> data = new HashMap<>();
		data.put("userid", user.getUserid());
		data.put("usertype", user.getUsertype());
		data.put("username", user.getUsername());

		Map<String, Object> response = new HashMap<>();
		response.put("status", true);
		response.put("message", "JWT authentication working");
		response.put("data", data);
		return new ResponseEntity<Object>(response, HttpStatus.OK);
	}

	@PostMapping("/auth/refresh")
	public ResponseEntity<Object> refreshAuthToken(
			@RequestHeader(value = "X-Refresh-Token", required = false) String refreshHeaderToken) {
		ResponseBean rbean = new ResponseBean();
		String refreshToken = refreshHeaderToken;
		if (refreshToken == null || refreshToken.isBlank()) {
			refreshToken = getCookieValue(request, "refreshToken");
		}

		// DEBUG: log cookie names received
		Cookie[] debugCookies = request.getCookies();
		if (debugCookies != null) {
			StringBuilder cookieNames = new StringBuilder();
			for (Cookie c : debugCookies) {
				cookieNames.append(c.getName()).append(" ");
			}
			log.info("[auth/refresh] Cookies received: {}", cookieNames.toString().trim());
		} else {
			log.info("[auth/refresh] No cookies received in request");
		}
		log.info("[auth/refresh] refreshToken from header: {}, from cookie: {}",
				refreshHeaderToken != null ? "present" : "null",
				refreshToken != null ? "present(len=" + refreshToken.length() + ")" : "null");

		if (refreshToken == null || refreshToken.isBlank() || !jwtTokenUtil.validateRefreshToken(refreshToken)) {
			rbean.setType("error");
			rbean.setTitle("Unauthorized");
			rbean.setMessage("Missing or invalid refresh token");
			clearAuthCookies(response);
			return new ResponseEntity<Object>(rbean, HttpStatus.UNAUTHORIZED);
		}

		String userId = jwtTokenUtil.getUserIdFromToken(refreshToken);
		String refreshTokenId = jwtTokenUtil.getTokenIdFromToken(refreshToken);
		String sessionId = jwtTokenUtil.getSessionIdFromToken(refreshToken);

		JwtTokenMongo stored = jwtTokenMongoRepository.findById(refreshTokenId).orElse(null);
		if (stored == null && refreshTokenId != null && !refreshTokenId.isBlank()) {
			// Backward compatibility for documents saved before proper Mongo @Id mapping.
			stored = jwtTokenMongoRepository.findByTokenId(refreshTokenId);
		}
		if (stored == null) {
			log.info("[auth/refresh] No DB record for refreshTokenId={}, userId={}, sessionId={}",
					refreshTokenId, userId, sessionId);
		}
		if (stored == null || stored.getExpiresAt() == null || stored.getExpiresAt().before(new Date())) {
			rbean.setType("error");
			rbean.setTitle("Unauthorized");
			rbean.setMessage("Refresh session expired");
			clearAuthCookies(response);
			return new ResponseEntity<Object>(rbean, HttpStatus.UNAUTHORIZED);
		}

		String incomingHash = sha256(refreshToken);
		if (!incomingHash.equals(stored.getTokenHash())) {
			jwtTokenMongoRepository.deleteByUserid(stored.getUserid());
			userLoginRepo.deleteByUserid(stored.getUserid());
			clearAuthCookies(response);
			rbean.setType("error");
			rbean.setTitle("Unauthorized");
			rbean.setMessage("Token tampering detected");
			return new ResponseEntity<Object>(rbean, HttpStatus.UNAUTHORIZED);
		}

		if (stored.isRevoked()) {
			jwtTokenMongoRepository.deleteByUserid(stored.getUserid());
			userLoginRepo.deleteByUserid(stored.getUserid());
			clearAuthCookies(response);
			rbean.setType("error");
			rbean.setTitle("Unauthorized");
			rbean.setMessage("Refresh token reuse detected. Please login again.");
			return new ResponseEntity<Object>(rbean, HttpStatus.UNAUTHORIZED);
		}

		String fingerprintHash = getClientFingerprint(request);
		if (stored.getUserAgentHash() != null && !stored.getUserAgentHash().equals(fingerprintHash)) {
			jwtTokenMongoRepository.deleteByUserid(stored.getUserid());
			userLoginRepo.deleteByUserid(stored.getUserid());
			clearAuthCookies(response);
			rbean.setType("error");
			rbean.setTitle("Unauthorized");
			rbean.setMessage("Device mismatch detected. Please login again.");
			return new ResponseEntity<Object>(rbean, HttpStatus.UNAUTHORIZED);
		}

		if (sessionId == null || sessionId.isBlank() || !sessionId.equals(stored.getSessionId())) {
			rbean.setType("error");
			rbean.setTitle("Unauthorized");
			rbean.setMessage("Invalid refresh session");
			clearAuthCookies(response);
			return new ResponseEntity<Object>(rbean, HttpStatus.UNAUTHORIZED);
		}

		EXUserLogin activeLogin = userLoginRepo.findByUseridAndSessionid(userId, sessionId);
		if (activeLogin == null) {
			rbean.setType("error");
			rbean.setTitle("Unauthorized");
			rbean.setMessage("Login session revoked");
			jwtTokenMongoRepository.deleteBySessionId(sessionId);
			clearAuthCookies(response);
			return new ResponseEntity<Object>(rbean, HttpStatus.UNAUTHORIZED);
		}

		String newRefreshTokenId = UUID.randomUUID().toString();
		String newRefreshToken = jwtTokenUtil.generateRefreshToken(userId, sessionId, newRefreshTokenId);
		String newAccessToken = jwtTokenUtil.generateAccessToken(userId, sessionId);

		stored.setRevoked(true);
		stored.setReplacedByTokenId(newRefreshTokenId);
		jwtTokenMongoRepository.save(stored);
		persistRefreshToken(userId, sessionId, newRefreshToken, newRefreshTokenId, request);

		setAuthCookies(response, newAccessToken, newRefreshToken);
		response.setHeader("X-Auth-Token", newAccessToken);

		rbean.setType("success");
		rbean.setTitle("Success");
		rbean.setMessage("Token refreshed successfully");
		rbean.setToken(newAccessToken);
		return new ResponseEntity<Object>(rbean, HttpStatus.OK);
	}

	@PostMapping("/getOtpToEnableAuthApp")
	public ResponseEntity<Object> GetOTPToEnableAuthApp() {
		ResponseAuthApp rbean = new ResponseAuthApp();

		EXUser user = com.exchange.security.AuthContext.getCurrentUser();

		HashMap<String, Object> data = new HashMap<>();

		EXUser user2 = userRepo.getById(user.getId());
		
		if (user2.getAuthappstatus() == true) {
			rbean.setSuccess(false);
			rbean.setMessage("Auth app already Enabled!");
			return new ResponseEntity<Object>(rbean, HttpStatus.OK);
		}
		
		if (user2.getAuthapptoken() != null) {
			rbean.setSuccess(false);
			rbean.setMessage("Please Remove Account from App First");
			return new ResponseEntity<Object>(rbean, HttpStatus.OK);
		}

		String otp = String.valueOf(100000 + new java.util.Random().nextInt(900000));

		LocalDateTime expiryTime = LocalDateTime.now().plusMinutes(5);
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
		String otpExpire = expiryTime.format(formatter);

		user2.setOtp(otp);
		user2.setOtpexpire(otpExpire);

		userRepo.save(user2);

		data.put("otp", otp);
		data.put("otpExpire", otpExpire);

		rbean.setData(data);
		rbean.setSuccess(true);
		rbean.setMessage("OTP generated Successfully!");

		return new ResponseEntity<Object>(rbean, HttpStatus.OK);
	}
	
	
	@PostMapping("/disableAuthApp")
	public ResponseEntity<Object> DisableAuthApp(@RequestBody RequestVerifyOtp body) {
		ResponseAuthApp rbean = new ResponseAuthApp();


		if (body.getOtp() == null) {
			rbean.setSuccess(false);
			rbean.setMessage("OTP is Required");
			return new ResponseEntity<Object>(rbean, HttpStatus.OK);
		}
		
		EXUser user = com.exchange.security.AuthContext.getCurrentUser();

		HashMap<String, Object> data = new HashMap<>();

		EXUser user2 = userRepo.getById(user.getId());
		
		if (user2.getAuthappstatus() == false) {
			rbean.setSuccess(false);
			rbean.setMessage("Auth app already Disabled!");
			return new ResponseEntity<Object>(rbean, HttpStatus.OK);
		}

		if (user2.getOtp() == null || !user2.getOtp().equals(body.getOtp())) {
			rbean.setSuccess(false);
			rbean.setMessage("Invalid OTP Entered");
			return new ResponseEntity<Object>(rbean, HttpStatus.OK);
		}
		
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
	    LocalDateTime expiryTime = LocalDateTime.parse(user2.getOtpexpire(),formatter);
	    if (LocalDateTime.now().isAfter(expiryTime)) {
			rbean.setSuccess(false);
			rbean.setMessage("OTP is Expired");
			return new ResponseEntity<Object>(rbean, HttpStatus.OK);
	    }
	    

		user2.setAuthappstatus(false);
		user2.setOtpexpire(null);
		user2.setOtp(null);

		userRepo.save(user2);

		rbean.setData(data);
		rbean.setSuccess(true);
		rbean.setMessage("Auth App Disabled Successfully!");
		logout("");

		return new ResponseEntity<Object>(rbean, HttpStatus.OK);
	}


@PostMapping("/verifyOtp")
public ResponseEntity<Object> VerifyOtp(@RequestBody RequestVerifyOtp body) {
		ResponseAuthApp rbean = new ResponseAuthApp();

		HashMap<String, Object> data = new HashMap<>();

		if (body.getUser_name() == null) {
		rbean.setStatus(false);
		rbean.setMsg("UserName is Required");
		return new ResponseEntity<Object>(rbean, HttpStatus.OK);
		}
		if (body.getPassword() == null) {
		rbean.setStatus(false);
		rbean.setMsg("Password is Required");
		return new ResponseEntity<Object>(rbean, HttpStatus.OK);
		}
		if (body.getOtp() == null) {
		rbean.setStatus(false);
		rbean.setMsg("OTP is Required");
		return new ResponseEntity<Object>(rbean, HttpStatus.OK);
		}


		EXUser user2 = userRepo.findByUserid(body.getUser_name());
		if (user2 == null) {
		rbean.setStatus(false);
		rbean.setMsg("Invalid UserName");
		return new ResponseEntity<Object>(rbean, HttpStatus.OK);
		}

		if (!user2.getPassword().equals(body.getPassword())) {
		rbean.setStatus(false);
		rbean.setMsg("Invalid UserName or Password");
		return new ResponseEntity<Object>(rbean, HttpStatus.OK);
		}

		if (user2.getAuthappstatus()) {
		rbean.setStatus(false);
		rbean.setMsg("Auth App Already Enabled");
		return new ResponseEntity<Object>(rbean, HttpStatus.OK);
		}

		if (user2.getOtp() == null || !user2.getOtp().equals(body.getOtp())) {
		rbean.setStatus(false);
		rbean.setMsg("Invalid OTP Entered");
		return new ResponseEntity<Object>(rbean, HttpStatus.OK);
		}

		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
		LocalDateTime expiryTime = LocalDateTime.parse(user2.getOtpexpire(),formatter);
		if (LocalDateTime.now().isAfter(expiryTime)) {
		rbean.setStatus(false);
		rbean.setMsg("OTP is Expired");
		return new ResponseEntity<Object>(rbean, HttpStatus.OK);
		}

		String CHARACTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";

		EXUser tokenUser = null;
		String token;
		do {
		SecureRandom RANDOM = new SecureRandom();
		StringBuilder sb = new StringBuilder(100);
		for (int i = 0; i < 100; i++) {
		int index = RANDOM.nextInt(CHARACTERS.length());
		sb.append(CHARACTERS.charAt(index));
		}

		token = sb.toString();

		tokenUser = userRepo.findByAuthapptoken(token);
		} while(tokenUser != null);

		user2.setOtp(null);
		user2.setOtpexpire(null);
		user2.setAuthappstatus(true);
		user2.setAuthapptoken(token);
		userRepo.save(user2);

		data.put("user_id", user2.getUserid());
		data.put("user_name", user2.getUsername());

		rbean.setData(data);
		rbean.setToken(token);
		rbean.setStatus(true);
		rbean.setMsg("Auth App Enabled Successfully!");

		return new ResponseEntity<Object>(rbean, HttpStatus.OK);
		}



@PostMapping("/getAuthAppOTP")
public ResponseEntity<Object> GetAuthAppOTP(@RequestHeader("Authorization") String authorizationHeader) {
		ResponseAuthApp rbean = new ResponseAuthApp();

		HashMap<String, Object> data = new HashMap<>();

		String token = null;

		if (authorizationHeader != null && authorizationHeader.startsWith("Bearer ")) {
		token = authorizationHeader.substring(7);  // Extract token after "Bearer "
		}

		EXUser user2 = userRepo.findByAuthapptoken(token);

		if (user2 == null) {
		rbean.setStatus(false);
		rbean.setMsg("Invalid Auth App Token");
		return new ResponseEntity<Object>(rbean, HttpStatus.OK);
		}

		String otp = String.valueOf(100000 + new java.util.Random().nextInt(900000));

		LocalDateTime expiryTime = LocalDateTime.now().plusSeconds(35);
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
		String otpExpire = expiryTime.format(formatter);

		user2.setOtp(otp);
		user2.setOtpexpire(otpExpire);

		userRepo.save(user2);

		rbean.setOtp(otp);
		rbean.setExpires_in_sec("35");
		rbean.setStatus(true);
		rbean.setMsg("Auth App OTP generated Successfully!");

		return new ResponseEntity<Object>(rbean, HttpStatus.OK);
		}




@PostMapping("/removeAccountFromAuthApp")
public ResponseEntity<Object> removeAccountFromAuthApp(@RequestHeader("Authorization") String authorizationHeader) {
		ResponseAuthApp rbean = new ResponseAuthApp();

		String token = null;

		if (authorizationHeader != null && authorizationHeader.startsWith("Bearer ")) {
		token = authorizationHeader.substring(7);  // Extract token after "Bearer "
		}


		EXUser user2 = userRepo.findByAuthapptoken(token);

		if (user2 == null) {
		rbean.setStatus(false);
		rbean.setMsg("Invalid Auth App Token");
		return new ResponseEntity<Object>(rbean, HttpStatus.OK);
		}

		if (user2.getAuthappstatus()) {
		rbean.setStatus(false);
		rbean.setMsg("First Disable Auth App");
		return new ResponseEntity<Object>(rbean, HttpStatus.OK);
		}


		user2.setAuthapptoken(null);

		userRepo.save(user2);

		rbean.setStatus(true);
		rbean.setMsg("User Removed Successfully!");

		return new ResponseEntity<Object>(rbean, HttpStatus.OK);
		}


}
