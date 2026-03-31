package com.exchange.sheduler;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;

import org.apache.commons.beanutils.BeanUtils;
import org.apache.commons.beanutils.BeanUtilsBean;
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.exchange.api.bean.EXUser;
import com.exchange.api.bean.EXUserMongo;
import com.exchange.api.bean.ExFancyResult;
import com.exchange.api.bean.ExMatchOddsBet;
import com.exchange.api.bean.MatchFancy;
import com.exchange.api.bean.UserLiability;
import com.exchange.api.repositiry.BetRepository;
import com.exchange.api.repositiry.EXUserMongoRepository;
import com.exchange.api.repositiry.EXUserRepository;
import com.exchange.api.repositiry.EventRepository;
import com.exchange.api.repositiry.FancyRepository;
import com.exchange.api.repositiry.FancyResultRepository;
import com.exchange.api.repositiry.LiabilityRepository;
import com.exchange.api.repositiry.MarketRepository;
import com.exchange.config.EXSetResultService;

@Component
@Configuration
@EnableScheduling
@RestController
@RequestMapping("/api")
public class EXFancySheduler  {

	
	@Autowired
	LiabilityRepository userLibRepo;
	
	@Autowired
    private EXSetResultService matchresultservice;
	
	
	@Autowired
	FancyResultRepository fancyresultRepository;

	@Autowired
	FancyRepository fancyRepo;
	
	
	@Autowired
	BetRepository placebetrepository;
	
	@Autowired
	EXUserRepository  userRepo;;

	
	@Autowired
	EXUserMongoRepository userMongoRepo;


	private static org.apache.log4j.Logger log = Logger.getLogger(EXFancySheduler.class);
	
	
  // @Scheduled(fixedDelay = 20000)
	private void jobSetFancyResult() {
		ArrayList<UserLiability> userlib = new ArrayList<UserLiability>();
		ArrayList<ExFancyResult> fancyList =	fancyresultRepository.findByresultStatusCron(false);

		//System.out.println("ok");
		if(fancyList.size()>0) {
			for(ExFancyResult bean:fancyList) {

				
					bean.setResultStatusCron(true);
					bean.setIsprofitlossclear(true);
					fancyresultRepository.save(bean);

					
					userlib = userLibRepo.findByMatchidAndMarketidAndIsactive(bean.getMatchid(),bean.getFancyid(),true);
					matchresultservice.setFancyResultsCron(userlib, bean);

					MatchFancy mfbean = new MatchFancy();
					mfbean = fancyRepo.findByFancyid(bean.getFancyid());
					mfbean.setIsresultFinished(true);
					mfbean.setStatus("CLOSE");
					mfbean.setIsActive(false);
					fancyRepo.save(mfbean);
				
				



			}
		}
	}

	
	//  @Scheduled(fixedDelay = 20000)
		private void Mongo() {
			
			ArrayList<EXUser> usrlist = (ArrayList<EXUser>) userRepo.findAll();
			//System.out.println("ok");
			if(usrlist.size()>0) {
				for(EXUser bean:usrlist) {
					
					System.out.println(bean.getUserid());
					EXUserMongo userbeanMongo = new EXUserMongo();
					BeanUtilsBean.getInstance().getConvertUtils().register(false, false, 0);
					try {
						BeanUtils.copyProperties(userbeanMongo, bean);
						userMongoRepo.save(userbeanMongo);
					} catch (IllegalAccessException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					} catch (InvocationTargetException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}

				}
			}
		}


		
		

	
	}

		


