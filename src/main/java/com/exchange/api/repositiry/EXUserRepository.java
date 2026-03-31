package com.exchange.api.repositiry;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.exchange.api.bean.EXUser;

@Repository
public interface EXUserRepository extends JpaRepository<EXUser, Integer> {
	
	public EXUser findByAuthapptoken(String appToken);

	public EXUser findByUseridAndPassword(String userid,String password);

	public ArrayList<EXUser> findByParentidAndUsertype(String parentid, Integer usertype);
	

	public EXUser findByUserid(String userid);

	public EXUser findByUsername(String username);

	public ArrayList<EXUser> findByparentid(String parentid);


	public ArrayList<EXUser> findByAppid(Integer appid);

	public ArrayList<EXUser> findByAdminid(String adminid);
	
	public ArrayList<EXUser> findBySubadminid(String subadminid);

	public ArrayList<EXUser> findByparentidAndUsertype(String parentid,Integer usertype);

	public ArrayList<EXUser> findByMasteridAndUsertype(String masterid,Integer usertype);

	public EXUser findByParentidAndUsertypeAndUserid(String parentid, Integer usertype,String userid);

	public ArrayList<EXUser> findByParentid(String parentid);
	
	
	
	public EXUser findByParentidAndId(String parentid,String id);
	
	public ArrayList<EXUser> findBySubadminidAndUsertype(String subadminid,Integer usertype);
	
	public ArrayList<EXUser> findBySupermasteridAndUsertype(String supermasterid,Integer usertype);
	
	
	public ArrayList<EXUser> findByDealeridAndUsertype(String dealerid,Integer usertype);
	
	public EXUser findByid(Integer id);
	

	public ArrayList<EXUser> findBySupermasterid(String Supermasterid);
	
	public ArrayList<EXUser> findByMasterid(String Masterid);
	
	public ArrayList<EXUser> findByDealerid(String DealerId);
	
	

	public ArrayList<EXUser> findByUsertype(Integer usertype);
	
	@Query("SELECT tu.userid FROM EXUser tu WHERE id IN (:id)")
	public List<String> findByIds(ArrayList<Integer> id);

	@Query(nativeQuery = true, value = "SELECT * FROM t_user mf WHERE mf.iscasinobetlock = :iscasinobetlock ORDER BY id DESC ")
	public ArrayList<EXUser> findByIsCasinoBetlock(@Param("iscasinobetlock") Boolean iscasinobetlock);
	
	
	public ArrayList<EXUser> findByBetCount(Boolean betcount);
	
	@Query(value = "SELECT "
			+ "    CASE "
			+ "        WHEN sba.accountlock = 1 OR sm.accountlock = 1 OR m.accountlock = 1 OR d.accountlock = 1 OR u1.accountlock = 1 "
			+ "        THEN true"
			+ "        ELSE false"
			+ "    END AS accountlock, "
//			+ "    CASE "
//			+ "        WHEN sba.betlock = 1 OR sm.betlock = 1 OR m.betlock = 1 OR d.betlock = 1 OR u1.betlock = 1 "
//			+ "        THEN true"
//			+ "        ELSE false"
//			+ "    END AS betlock, "
			+ "    CASE "
			+ "        WHEN sba.isaccountclosed = 1 OR sm.isaccountclosed = 1 OR m.isaccountclosed = 1 OR d.isaccountclosed = 1 OR u1.isaccountclosed = 1 "
			+ "        THEN true"
			+ "        ELSE false"
			+ "    END AS isaccountclosed "
			+ "FROM "
			+ "    t_user u1 "
			+ "INNER JOIN "
			+ "    t_user sba ON u1.subadminid = sba.id "
			+ "INNER JOIN "
			+ "    t_user sm ON u1.supermasterid = sm.id "
			+ "INNER JOIN "
			+ "    t_user m ON u1.masterid = m.id "
			+ "INNER JOIN "
			+ "    t_user d ON u1.dealerid = d.id "
			+ "WHERE "
			+ "    u1.userid = :userid", nativeQuery = true)
	public List<Map<String, Object>> verifyUserAndParentLockAccountLock(@Param("userid") String userid);
	
	public List<EXUser> findAllByUsertypeAndSubadminidIn(int usertype, List<String> userIds);

}
