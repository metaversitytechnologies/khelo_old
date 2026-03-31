package com.exchange.api.controller;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.exchange.api.bean.BetModifier;
import com.exchange.api.bean.EXUser;
import com.exchange.api.repositiry.BetModifierRepository;
import com.exchange.api.repositiry.EXUserRepository;
import com.exchange.api.service.BetModifiedService;
import com.exchange.requestmodel.BetModifierDTO;
import com.exchange.requestmodel.UpdateModifier;
import com.exchange.responsemodel.ObjectCommonResponseModel;

@RestController
@ResponseBody
@RequestMapping("/api")
public class BetModifiersController {

    @Autowired
    private EXUserRepository dbUser;

    @Autowired
    private BetModifierRepository betModifierRepository;

    @Autowired
    private BetModifiedService betModifiersService;


    @Autowired
    private MongoTemplate mongoTemplate;


    @PostMapping("/update_admin_Bet_value/{id}/{updatedvalue}")
    public ResponseEntity<Object> updateValue(@PathVariable("id") String id, @PathVariable("updatedvalue") Integer updatedvalue){
    	UpdateModifier dto = new UpdateModifier();
    	dto.setAura(updatedvalue);
    	dto.setId(id);
        ObjectCommonResponseModel responseModel = new ObjectCommonResponseModel();
        HttpSession session = request.getSession(true);
        EXUser usersession = (EXUser) session.getAttribute("user");
        if (usersession.getUsertype() != 4) {
            responseModel.setStatus(false);
            responseModel.setMessage("Unauthorized request");
            return new ResponseEntity<Object>(responseModel, HttpStatus.BAD_REQUEST);
        }
        return betModifiersService.update_admin_Bet_value(dto);
    }

    @PostMapping("/getallBetValue")
    public ResponseEntity<Object> getallBetValue() {
//    	@RequestBody BetModifierDTO dto
    	BetModifierDTO dto = null;
        ObjectCommonResponseModel responseModel = new ObjectCommonResponseModel();
        HttpSession session = request.getSession(true);
        EXUser usersession = (EXUser) session.getAttribute("user");
        if (usersession.getUsertype() != 4) {
            responseModel.setStatus(false);
            responseModel.setMessage("Unauthorized request");
            return new ResponseEntity<>(responseModel, HttpStatus.BAD_REQUEST);
        }
//        if(null == dto || dto.getUserId()==null){
            List<BetModifier> betModifierList = betModifierRepository.findAll ();
            responseModel.setStatus(true);
            responseModel.setData(betModifierList);
            responseModel.setMessage("Get all subAdmin betModifier Value");
            return ResponseEntity.ok(responseModel);
//        }else{
//            BetModifier betModifierList = betModifierRepository.findByUserId(dto.getUserId ());
//            responseModel.setStatus(true);
//            responseModel.setData(betModifierList);
//            responseModel.setMessage("Get all subAdmin betModifier Value");
//            return ResponseEntity.ok(responseModel);
//        }

    }
    
    @PostMapping("/getOneUserBetResult1")
    public ResponseEntity<Object> getOneBet (){
    	ObjectCommonResponseModel responseModel = new ObjectCommonResponseModel();
        HttpSession session = request.getSession(true);
        EXUser usersession = (EXUser) session.getAttribute("user");
        return betModifiersService.getOneBet(usersession.getUserid());
    }

    @Autowired
	HttpServletRequest request;
}