package com.exchange.api.service;

import java.util.Optional;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.exchange.api.bean.BetModifier;
import com.exchange.api.bean.EXUser;
import com.exchange.api.repositiry.BetModifierRepository;
import com.exchange.api.repositiry.EXUserRepository;
import com.exchange.requestmodel.UpdateModifier;
import com.exchange.responsemodel.ObjectCommonResponseModel;

@Service
public class BetModifiedService {

    @Autowired
    private EXUserRepository dbUser;

    @Autowired
    private BetModifierRepository betModifierRepository;


    public ResponseEntity<Object> update_admin_Bet_value(UpdateModifier dto){
        ObjectCommonResponseModel responseModel = new ObjectCommonResponseModel();
        Optional<BetModifier> betModifier = betModifierRepository.findById(dto.getId());
        if(betModifier.isEmpty ()){
            responseModel.setStatus(false);
            responseModel.setMessage("Id Not Found..");
            return new ResponseEntity<>(responseModel, HttpStatus.BAD_REQUEST);
        }
        BetModifier updateData = betModifier.get();
        updateData.setAura(dto.getAura());
        betModifierRepository.save(updateData);
        responseModel.setStatus(true);
        responseModel.setMessage("Update bet value");
        responseModel.setData(updateData);
        return ResponseEntity.ok(responseModel);
    }

    public ResponseEntity<Object> getOneBet (String userId){
        ObjectCommonResponseModel responseModel = new ObjectCommonResponseModel();
        EXUser exUser = dbUser.findByUserid(userId);
//        if(dataFromSecurityContextHolder.getUserType()!=3){
//            responseModel.setStatus(true);
//            responseModel.setMessage("Unauthorized request");
//            return new ResponseEntity<>(responseModel, HttpStatus.BAD_REQUEST);
//        }
        Optional<BetModifier> betModifier = betModifierRepository.findBySubAdminId(Integer.parseInt(exUser.getSubadminid()));
        if(betModifier.isEmpty ()){
            BetModifier demBetData = new BetModifier();
            demBetData.setSubAdminId(Integer.parseInt(exUser.getSubadminid()));
            demBetData.setUserId(exUser.getUserid());
            demBetData.setAura(1);
            betModifierRepository.save(demBetData);
            responseModel.setStatus(true);
            responseModel.setData(demBetData);
            responseModel.setMessage("Get one user bet Result");
            return ResponseEntity.ok(responseModel);
        }
        BetModifier betModifier1 = betModifier.get();
        responseModel.setStatus(true);
        responseModel.setData(betModifier1);
        responseModel.setMessage("Get one user bet Result");
        return ResponseEntity.ok(responseModel);
    }






}