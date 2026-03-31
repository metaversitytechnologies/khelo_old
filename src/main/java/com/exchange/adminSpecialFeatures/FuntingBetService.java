package com.exchange.adminSpecialFeatures;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.aggregation.Aggregation;
import org.springframework.data.mongodb.core.aggregation.AggregationResults;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.exchange.api.bean.ExMatchOddsBetMongo;
import com.exchange.api.bean.MatchFancy;
import com.exchange.api.repositiry.EXMatchFancyRepository;
import com.exchange.api.repositiry.MarketRepository;
import com.exchange.constants.RouteConstants;
import com.exchange.responsemodel.FuntingUserResponseModel;

@RestController
@RequestMapping(RouteConstants.API + RouteConstants.ADMIN_CONTROLLER)
public class FuntingBetService {

	@PostMapping(value = RouteConstants.GET_FUNTING_USER_LIST)
	public ResponseEntity<Object> getUserFuntingBets() {
		List<FuntingUserResponseModel> responseModel = new ArrayList<>();
		List<MatchFancy> fancyListCommissionType = matchFancyRepository.findByMtypeAndIsActive("session", true);
		List<String> marketIds = new ArrayList<>();
		
		marketIds.addAll(fancyListCommissionType.stream().map(fancy -> fancy.getFancyid()).collect(Collectors.toList()));
		List<ExMatchOddsBetMongo> userWithBetDetail = getUsersWithStakeGreaterThan(30000, marketIds);
		
		for (ExMatchOddsBetMongo useDetail : userWithBetDetail) {
//			System.out.println(useDetail.getUserid() + "  "+useDetail.getStake());
			responseModel.add(new FuntingUserResponseModel(useDetail.getUserid(), useDetail.getStake(), useDetail.getSelectionid(), useDetail.getSelectionname(), useDetail.getMatchname()));
		}
		
		return new ResponseEntity<Object>(responseModel, HttpStatus.OK);
	}
	
	
	public List<ExMatchOddsBetMongo> getUsersWithStakeGreaterThan(double minStake, List<String> marketIds) {
        Aggregation aggregation = Aggregation.newAggregation(
            Aggregation.match(Criteria.where("marketid").in(marketIds)),

            Aggregation.group("userid")
                .sum("stake").as("stake")
                .first("marketid").as("marketid")
                .first("selectionname").as("selectionname")
                .first("matchname").as("matchname")
                .first("matchname").as("matchname")
                .first("userid").as("userid")
                .count().as("selectionid"),
//                .addToSet("userid").as("userid"),

            Aggregation.match(Criteria.where("stake").gte(minStake))
        );

        AggregationResults<ExMatchOddsBetMongo> results = mongoTemplate.aggregate(aggregation, "t_betlist", ExMatchOddsBetMongo.class);

        return results.getMappedResults();
    }
	
	@Autowired
    private MongoTemplate mongoTemplate;
	@Autowired
	EXMatchFancyRepository matchFancyRepository;
	@Autowired
	MarketRepository marketRepository;
	
}
