package com.exchange.api.service;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.util.List;

import javax.annotation.PostConstruct;
import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BatchPreparedStatementSetter;
import org.springframework.jdbc.core.support.JdbcDaoSupport;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

import com.exchange.api.bean.ExMatchOddsBet;
import com.exchange.api.bean.UserLiability;
import com.exchange.api.repositiry.BetRepository;
import com.exchange.api.repositiry.LiabilityRepository;

@Service
public class BetDeleteTransactionalService extends JdbcDaoSupport {

	@Transactional(rollbackFor = {SQLException.class, RuntimeException.class, Exception.class}, isolation = Isolation.READ_UNCOMMITTED)
	public void deleteBetById(ExMatchOddsBet bet, UserLiability libility) {
		betRepository.save(bet);
		if (null != libility) 
			liabilityRepository.save(libility);
		else {
			liabilityRepository.deleteByUseridAndMarketidAndIsactive(bet.getUserid(), bet.getMarketid(), true);
		}
	}
	
	@Transactional(rollbackFor = {SQLException.class, RuntimeException.class, Exception.class}, isolation = Isolation.READ_UNCOMMITTED)
	public void deleteBetInBulk(List<Integer> betIdsToDelete, List<UserLiability> liabilitiesToUpdate, List<String> userIdsToDeleteLiabilites, String marketId) {
//		betRepository.save(bet);
//		if (null != libility) 
//			libilityRepository.save(libility);
//		else {
//			libilityRepository.deleteByUseridAndMarketidAndIsactive(bet.getUserId(), bet.getMarketId(), true);
//		}
		
		getJdbcTemplate().execute("UPDATE t_betlist SET isactive = false, ismongodbupdated = false, isdeleted = true WHERE id in ("+ betIdsToDelete.toString().substring(1).replace("]", "") +")");
		
		String updateUplineInuserTable = "update t_libility SET pnl1 = ?, pnl2 = ?, pnl3 = ?, liability = ?, ismongodbupdated = false WHERE marketid = '"+marketId+"' AND isactive = TRUE and userid = ?"; 
 		
        getJdbcTemplate().batchUpdate(updateUplineInuserTable ,new BatchPreparedStatementSetter() {

            @Override
            public void setValues(PreparedStatement ps, int i) throws SQLException {
           	 
                ps.setDouble(1, Double.parseDouble(decimalFormat2Places.format(liabilitiesToUpdate.get(i).getPnl1())));
                ps.setDouble(2, Double.parseDouble(decimalFormat2Places.format(liabilitiesToUpdate.get(i).getPnl2())));
                ps.setDouble(3, Double.parseDouble(decimalFormat2Places.format(liabilitiesToUpdate.get(i).getPnl3())));
                ps.setDouble(4, Double.parseDouble(decimalFormat2Places.format(liabilitiesToUpdate.get(i).getLiability())));
           	 	ps.setString(5, liabilitiesToUpdate.get(i).getUserid());
            }

            @Override
            public int getBatchSize() {
                return liabilitiesToUpdate.size();
            }
        });
        
		if (userIdsToDeleteLiabilites.size() > 0) {
			getJdbcTemplate().execute("DELETE FROM t_libility WHERE marketid = '"+marketId+"' AND isactive = TRUE AND userid IN ('"+String.join("','", userIdsToDeleteLiabilites)+"')");
//			if (marketId.endsWith("-F2") || marketId.endsWith("-F3") || marketId.endsWith("-OE")) {
//				getJdbcTemplate().execute("DELETE FROM fancy_exposure_betplace WHERE fancyid = '"+marketId+"' AND userid IN ('"+String.join("','", userIdsToDeleteLiabilites)+"')");
//			}
		}
	}
	
	@Transactional(rollbackFor = {SQLException.class, RuntimeException.class, Exception.class}, isolation = Isolation.READ_UNCOMMITTED)
	public void rollbackDeletedBets(List<Integer> betIdsToRollback, List<UserLiability> liabilitiesToUpdate, String marketId) {
		
	}
	DecimalFormat decimalFormat2Places = new DecimalFormat("#.##");
	@Autowired
	LiabilityRepository liabilityRepository;
	@Autowired
	BetRepository betRepository;
	
	@Autowired
	DataSource dataSource;

	@PostConstruct
	private void initialize() {
		setDataSource(dataSource);
	}
}
