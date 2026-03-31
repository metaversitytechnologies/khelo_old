package com.exchange.api.controller;

import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.exchange.api.bean.ResponseBean;
import com.exchange.api.service.DemoUserService;
import com.exchange.constants.Constants;
import com.exchange.constants.RouteConstants;
import com.exchange.responsemodel.DemoLoginResponseModel;
import com.exchange.responsemodel.LoginSuccessREsponseModel;
import com.exchange.responsemodel.ObjectCommonResponseModel;
import com.google.gson.Gson;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@ControllerAdvice
@RestController
@CrossOrigin
@RequestMapping("/api")
public class DemoUserController {

	@Autowired
	HttpServletRequest request;
	
	@PostMapping(value = RouteConstants.DEMO_USER_SIGNUP)
	// @CacheEvict(value = "userByParentId", allEntries = true)
	public ResponseEntity<Object> demoUserSingUp() {
		ObjectCommonResponseModel responseModel = new ObjectCommonResponseModel();
		log.info("inside demo user signup");
		
		HttpSession session = request.getSession(true);
//		EXUser usersession = (EXUser) session.getAttribute("user");
//		if (usersession != null) {
//			rbean.setMessage("User Already Login");
//			rbean.setType("error");
//			rbean.setTitle("Oops...");
//			return new ResponseEntity<Object>(rbean, HttpStatus.BAD_REQUEST);
//		}
		ResponseBean signUpResponse = demoUserService.demoUserSignUp();
		if (!(null != signUpResponse.getRun() && signUpResponse.getRun().equals(Constants.DEMO_USER_PASSWORD) && 
				null != signUpResponse.getRate() && signUpResponse.getRate().length() > 0)) {
			responseModel.setMessage("Unable To Login/Contact Upline");
			responseModel.setStatus(false);
			return new ResponseEntity<Object>(responseModel, HttpStatus.BAD_REQUEST);
		}
		
		HttpHeaders headers = new HttpHeaders();
        headers.set("Content-Type", "application/json");
        Map<String, String> requestBody = new HashMap<>();
        requestBody.put("login", "" + signUpResponse.getRate());
        requestBody.put("password", "" + signUpResponse.getRun());
        requestBody.put("userIp", "");
        requestBody.put("userType", "3");
        requestBody.put("type", "mobile");
        requestBody.put("appUrl", "kalyanexch.com");
        
        HttpEntity<Object> entity = new HttpEntity<>(requestBody, headers);
        ResponseEntity<String> response = restTemplate.exchange(
//                "https://api.kalyanexch.com/user/login",
//        		"https://api.kalyanexch.com/auth/login",
        		"https://client-api.kalyanexch.com/user/login",
                HttpMethod.POST,
                entity,
                String.class // Define the response type (e.g., String, JSON object, etc.)
        );
//        System.out.println(response);
        if (null != response && null != response.getBody() && response.getBody().length() > 50) {
        	DemoLoginResponseModel resonseFromClient = gson.fromJson(response.getBody(), DemoLoginResponseModel.class); 
        	LoginSuccessREsponseModel loginData =  resonseFromClient.getData();
        	if (null != loginData && null != loginData.getToken() && loginData.getToken().length() > 10) {
        		loginData.setDemoUser(true);
        		responseModel.setStatus(true);
        		responseModel.setData(loginData);
            	return new ResponseEntity<Object>(responseModel, HttpStatus.OK);
        	}
        }

        responseModel.setStatus(false);
        responseModel.setMessage("Unable To Login/Contact Upline");
		
		return new ResponseEntity<Object>(responseModel, HttpStatus.BAD_REQUEST);
	}
	
	private RestTemplate restTemplate = new RestTemplate();
	
	@Autowired
	DemoUserService demoUserService;
	Gson gson = new Gson();
	
}
