package com.exchange.api.controller;

import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import com.exchange.api.bean.EXUser;
import com.exchange.api.bean.ResponseBean;
import com.exchange.api.service.AdminResultService;
import com.exchange.api.service.AdminService;
import com.exchange.constants.RouteConstants;
import com.exchange.requestmodel.MatchAbandonedOrTieRequestModel;
import com.exchange.requestmodel.MatchIdRequestModel;
import com.exchange.requestmodel.SetAllFancyMaxBetRequestModel;
import com.exchange.responsemodel.ObjectCommonResponseModel;

@CrossOrigin
@RestController
@RequestMapping(RouteConstants.API + RouteConstants.ADMIN_CONTROLLER)
public class AdminController {

	@PostMapping(RouteConstants.GET_USER_VISIT_AND_BET_COUNT)
	public ResponseEntity<Object> getUserVisitAndBetCountMatchWise(@Valid @RequestBody MatchIdRequestModel matchIdRequestModel) {
		
		EXUser usersession = com.exchange.security.AuthContext.getCurrentUser();
		ObjectCommonResponseModel responseModel = new ObjectCommonResponseModel();
		if (null == usersession) {
			responseModel.setStatus(false);
			responseModel.setMessage("Invalid User");
			return ResponseEntity.ok(responseModel);
		}
		if (usersession.getUsertype() != 4) {
			responseModel.setStatus(false);
			responseModel.setMessage("UnAuthorized Request");
			return ResponseEntity.ok(responseModel);
		}
		return adminService.getUserVisitAndBetCountMatchWise(matchIdRequestModel);
	}
	
	
	@GetMapping(RouteConstants.AURA_CASINO_TABLE_LIST)
	public ResponseEntity<Object> getAuraCasinoTableList() {
		ResponseEntity<String> response = restTemplate.exchange(
//              "https://api.kalyanexch.com/user/login",
//      		"https://api.kalyanexch.com/auth/login",
//      		"https://s3buket.blr1.cdn.digitaloceanspaces.com/aura-list-1.json",
				"https://s3buket.blr1.cdn.digitaloceanspaces.com/aura-new-casino/aura-2.json",
              HttpMethod.GET,
              null,
              String.class // Define the response type (e.g., String, JSON object, etc.)
      );
		return new ResponseEntity<Object>(response.getBody(), HttpStatus.OK);
	}
	
	@ResponseBody
	@GetMapping(value="/suspectUserList")
	public ModelAndView  powerUserList(){  

		ModelAndView model = new ModelAndView();
		EXUser user =com.exchange.security.AuthContext.getCurrentUser();

		if(user!=null && user.getUsertype()==4)
		{
			
			model.setViewName("funtingUsersList");
		}
		else
		{
			model.setViewName("adminlogin");
		}

		return model;
	}
	
	@ResponseBody
	@GetMapping(value="/loginBannerPage")
	public ModelAndView  listClietnLoginBannerPage(){  

		ModelAndView model = new ModelAndView();
		EXUser user =com.exchange.security.AuthContext.getCurrentUser();

		if(user!=null && user.getUsertype()==4)
		{
			model.addObject("bannerimg", adminService.getClinetBanner());
			model.setViewName("loginBannerShowPage");
		}
		else
		{
			model.setViewName("adminlogin");
		}

		return model;
	}
	
	@PostMapping(value = "/updateClientLoginlogoimg")
	public ModelAndView UpdateClientLoginBanner(@RequestParam(name = "logo", required = true) MultipartFile logo, String type) {
		
		ModelAndView model = new ModelAndView();
		EXUser user =com.exchange.security.AuthContext.getCurrentUser();
		
		
		if(user!=null && user.getUsertype()==4 && ("desktop".equals(type) || "mobile".equals(type)))
		{
			if (!isInputTypeImage(logo)) {
				model.setViewName("adminlogin");
				return model;
			} 
			adminService.uploadUserBanner(logo, type);
			model.addObject("bannerimg", adminService.getClinetBanner());
			model.setViewName("loginBannerShowPage");
		} else {
			model.setViewName("adminlogin");
		}

		return model;

	}
	
	@PostMapping(value = "matchAbandonedOrTie")
	public ResponseEntity<Object> createEntryForMatchAbandonedOrTie(@Valid @RequestBody MatchAbandonedOrTieRequestModel matchAbandoned) {
		matchAbandoned.setMarketType("MARKET");
		matchAbandoned.setStatus("ROLLBACK");
		adminResultService.setMatchAbandoned(matchAbandoned);
		
		return null;
	}
	
	@PostMapping(value = "/rollbackMarket")
	public ResponseEntity<Object> rollbackMarket(@Valid @RequestBody MatchAbandonedOrTieRequestModel matchAbandoned) {
		matchAbandoned.setMarketType("MARKET");
		matchAbandoned.setStatus("ROLLBACK");
		ResponseBean rbean = new ResponseBean();
		rbean.setMessage("Unable To Create Rollback Request");
		rbean.setType("error");
		rbean.setTitle("Oops...");
		try {
			if (adminResultService.setMatchAbandoned(matchAbandoned)) {
				rbean.setMessage("Rollback Request Done");
				rbean.setType("succes");
				rbean.setTitle("Completed");
				
			}
		} catch (Exception e) {
			// TODO: handle exception
		}
		return new ResponseEntity<Object>(rbean, HttpStatus.OK);
	}
	
	boolean isInputTypeImage(MultipartFile input) {
		try {
			if (input.getSize() < 1044000 * 2) return true;
		} catch (Exception e) {
			
		}
		return false;
	}
	
	@PostMapping(RouteConstants.UPDATE_ALLFANCY_MAXBET)
	public ResponseEntity<Object> updateAllFancyMaxBet(@Valid @RequestBody SetAllFancyMaxBetRequestModel setFancyBetAmount) {
		
		EXUser usersession = com.exchange.security.AuthContext.getCurrentUser();
		ObjectCommonResponseModel responseModel = new ObjectCommonResponseModel();
		if (null == usersession) {
			responseModel.setStatus(false);
			responseModel.setMessage("Invalid User");
			return new ResponseEntity<Object>(responseModel, HttpStatus.BAD_REQUEST);
		}
		if (!(usersession.getUsertype() == 4 || usersession.getUsertype() == 6)) {
			responseModel.setStatus(false);
			responseModel.setMessage("UnAuthorized Request");
			return new ResponseEntity<Object>(responseModel, HttpStatus.BAD_REQUEST);
		}
		return adminService.setAllFancyMaxBetAmount(setFancyBetAmount);
	}
	
	
	private RestTemplate restTemplate = new RestTemplate();
	@Autowired
	HttpServletRequest request;
	@Autowired
	AdminService adminService;
	@Autowired
	AdminResultService adminResultService;

	@Autowired
	com.exchange.security.JwtTokenUtil jwtTokenUtil;

	@Autowired
	com.exchange.security.TransportEncryptionService transportEncryptionService;

	@PostMapping(value = "/updateClientLoginlogoimg-secure", consumes = "application/json")
	public ResponseEntity<?> updateClientLoginBannerSecure(@RequestBody String rawBody) {
		try {
			java.util.HashMap<String, Object> body = parseAndDecryptPayload(rawBody);
			if (body == null || body.get("logoBase64") == null || body.get("type") == null) {
				ResponseBean errBean = new ResponseBean();
				errBean.setMessage("Invalid request"); errBean.setType("error"); errBean.setTitle("Oops...");
				return new ResponseEntity<>(errBean, HttpStatus.BAD_REQUEST);
			}

			EXUser user = com.exchange.security.AuthContext.getCurrentUser();
			if (user == null || user.getUsertype() != 4) {
				ResponseBean errBean = new ResponseBean();
				errBean.setMessage("Unauthorized"); errBean.setType("error"); errBean.setTitle("Oops...");
				return new ResponseEntity<>(errBean, HttpStatus.UNAUTHORIZED);
			}

			String type = String.valueOf(body.get("type"));
			if (!"desktop".equals(type) && !"mobile".equals(type)) {
				ResponseBean errBean = new ResponseBean();
				errBean.setMessage("Invalid type"); errBean.setType("error"); errBean.setTitle("Oops...");
				return new ResponseEntity<>(errBean, HttpStatus.BAD_REQUEST);
			}

			String logoBase64 = String.valueOf(body.get("logoBase64"));
			String logoName = body.get("logoName") != null ? String.valueOf(body.get("logoName")) : "banner.png";
			String logoContentType = body.get("logoContentType") != null ? String.valueOf(body.get("logoContentType")) : "image/png";

			byte[] fileBytes = java.util.Base64.getDecoder().decode(logoBase64);
			final String fLogoName = logoName;
			final String fLogoContentType = logoContentType;
			final byte[] fFileBytes = fileBytes;
			MultipartFile logo = new MultipartFile() {
				public String getName() { return "logo"; }
				public String getOriginalFilename() { return fLogoName; }
				public String getContentType() { return fLogoContentType; }
				public boolean isEmpty() { return fFileBytes.length == 0; }
				public long getSize() { return fFileBytes.length; }
				public byte[] getBytes() { return fFileBytes; }
				public java.io.InputStream getInputStream() { return new java.io.ByteArrayInputStream(fFileBytes); }
				public void transferTo(java.io.File dest) throws java.io.IOException {
					new java.io.FileOutputStream(dest).write(fFileBytes);
				}
			};

			if (!isInputTypeImage(logo)) {
				ResponseBean errBean = new ResponseBean();
				errBean.setMessage("File too large"); errBean.setType("error"); errBean.setTitle("Oops...");
				return new ResponseEntity<>(errBean, HttpStatus.BAD_REQUEST);
			}

			adminService.uploadUserBanner(logo, type);

			ResponseBean rb = new ResponseBean();
			rb.setMessage("Banner uploaded successfully");
			rb.setType("success");
			rb.setTitle("Done");
			return new ResponseEntity<>(rb, HttpStatus.OK);
		} catch (Exception e) {
			e.printStackTrace();
			return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
		}
	}

	private java.util.HashMap<String, Object> parseAndDecryptPayload(String rawBody) throws Exception {
		if (rawBody == null || rawBody.isBlank()) return null;
		String token = null;
		String authorization = request.getHeader("Authorization");
		if (authorization != null && authorization.startsWith("Bearer ")) token = authorization.substring(7).trim();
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
			java.util.HashMap<String, String> encryptedBody = mapper.readValue(rawBody, java.util.HashMap.class);
			String decryptedJson = transportEncryptionService.decryptForToken(token, encryptedBody.get("payload"));
			return mapper.readValue(decryptedJson, java.util.HashMap.class);
		} else {
			return mapper.readValue(rawBody, java.util.HashMap.class);
		}
	}
}
