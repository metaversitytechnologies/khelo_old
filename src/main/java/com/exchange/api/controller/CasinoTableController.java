package com.exchange.api.controller;

import java.util.ArrayList;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.exchange.api.bean.CasinoTable;
import com.exchange.api.bean.EXUser;
import com.exchange.api.repositiry.CasinoTableRepository;

@ControllerAdvice
@RestController
@RequestMapping("/api")
public class CasinoTableController {

	@Autowired
	CasinoTableRepository casinoTableRepository;
	
	@Autowired
	HttpServletRequest request;
	
	@RequestMapping(value = "/getActiveDiamondCasinoList", method = RequestMethod.GET)
	public ResponseEntity<Object> getActiveDiamondCasinoList() {
		
		HttpSession session = request.getSession(true);
		EXUser usersession = (EXUser) session.getAttribute("user");
		if(usersession!=null) {
			ArrayList<CasinoTable> list = casinoTableRepository.findByIsActiveAndIsLive(true, true);
			
			try {
				if (list.size() > 0) {

					return new ResponseEntity<Object>(list, HttpStatus.OK);
				} else {
					return new ResponseEntity<Object>(list, HttpStatus.NO_CONTENT);
				}

			} catch (Exception e) {
				return new ResponseEntity<Object>(list, HttpStatus.NO_CONTENT);
			}
		}
		
		return new ResponseEntity<Object>(HttpStatus.BAD_REQUEST);
		
	}
	
	
	@RequestMapping(value = "/getActiveVirtualCasinoList", method = RequestMethod.GET)
	public ResponseEntity<Object> getActiveVirtualCasinoList() {
		
		HttpSession session = request.getSession(true);
		EXUser usersession = (EXUser) session.getAttribute("user");
		if(usersession!=null) {
			ArrayList<CasinoTable> list = casinoTableRepository.findByIsActiveAndIsLive(true, false);
			
			try {
				if (list.size() > 0) {

					return new ResponseEntity<Object>(list, HttpStatus.OK);
				} else {
					return new ResponseEntity<Object>(list, HttpStatus.NO_CONTENT);
				}

			} catch (Exception e) {
				return new ResponseEntity<Object>(list, HttpStatus.NO_CONTENT);
			}
		}
		
		return new ResponseEntity<Object>(HttpStatus.BAD_REQUEST);
		
	}
	
}
