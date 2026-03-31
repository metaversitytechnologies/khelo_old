package com.exchange.api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.exchange.constants.RouteConstants;

@RestController
@RequestMapping(value = RouteConstants.CASINO_CONTROLLER)
public class VirtualCasnioDataController {

	@CrossOrigin(origins = "*")
	@RequestMapping(value = "/t20Data", method = RequestMethod.GET)	
	public String getT20Data(Model model) {
		return "" + redisTemplate.opsForValue().get("t20Data");
	}
	
	@CrossOrigin(origins = "*")
	@RequestMapping(value = "/t20Result", method = RequestMethod.GET)	
	public String getT20Last10Result(Model model) {
		return "" + redisTemplate.opsForValue().get("t20Result");
	}
	
	//lucky7a
	@CrossOrigin(origins = "*")
	@RequestMapping(value = "/lucky7AData", method = RequestMethod.GET)	
	public String getLucky7AData(Model model) {
		return "" + redisTemplate.opsForValue().get("lucky7AData");
	}
	
	@CrossOrigin(origins = "*")
	@RequestMapping(value = "/lucky7AResult", method = RequestMethod.GET)	
	public String getLucky7aLast10Result(Model model) {
		return "" + redisTemplate.opsForValue().get("lucky7AResult");
	}
	
	//AAA
	@CrossOrigin(origins = "*")
	@RequestMapping(value = "/aaaData", method = RequestMethod.GET)	
	public String getaaaData(Model model) {
		return "" + redisTemplate.opsForValue().get("aaaData");
	}
	
	@CrossOrigin(origins = "*")
	@RequestMapping(value = "/aaaResult", method = RequestMethod.GET)	
	public String getaaaLast10Result(Model model) {
		return "" + redisTemplate.opsForValue().get("aaaResult");
	}
	
	//BollywoodTable
		@CrossOrigin(origins = "*")
		@RequestMapping(value = "/bwdtblData", method = RequestMethod.GET)	
		public String getbwdtblData(Model model) {
			return "" + redisTemplate.opsForValue().get("bwdtblData");
		}
		
		@CrossOrigin(origins = "*")
		@RequestMapping(value = "/bwdtblResult", method = RequestMethod.GET)	
		public String getbwdtblLast10Result(Model model) {
			return "" + redisTemplate.opsForValue().get("bwdtblResult");
		}
		
		//DT20
		@CrossOrigin(origins = "*")
		@RequestMapping(value = "/dt20Data", method = RequestMethod.GET)	
		public String getDt20Data(Model model) {
			return "" + redisTemplate.opsForValue().get("dt20Data");
		}
		
		@CrossOrigin(origins = "*")
		@RequestMapping(value = "/dt20Result", method = RequestMethod.GET)	
		public String getDt20Last10Result(Model model) {
			return "" + redisTemplate.opsForValue().get("dt20Result");
		}
		
		//DTL20
		@CrossOrigin(origins = "*")
		@RequestMapping(value = "/dtl20Data", method = RequestMethod.GET)	
		public String getDtl20Data(Model model) {
			return "" + redisTemplate.opsForValue().get("dtl20Data");
		}
		
		@CrossOrigin(origins = "*")
		@RequestMapping(value = "/dtl20Result", method = RequestMethod.GET)	
		public String getDtl20Last10Result(Model model) {
			return "" + redisTemplate.opsForValue().get("dtl20Result");
		}
		
		@Autowired
	    private RedisTemplate<String, String> redisTemplate;
}
