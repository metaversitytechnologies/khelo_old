package com.exchange.constants;

public class RouteConstants {

	public static final String HEALTH_CHECK = "/health-check";
	
	public static final String LOGIN_ADMIN = "loginadmin";
	public static final String ADMIN_LOGIN = "adminlogin";
	
	public static final String ACCOUNT_LOCK = "/accountLock";
	public static final String ACCOUNT_UNLOCK = "/accountUnLock";
	public static final String BET_LOCK_BYPARENT = "/betLockByParent";
	public static final String BET_UNLOCK_BYPARENT = "/betUnLockByParent";
	public static final String ACCOUNT_LOCK_BYPARENT = "/accouCloseByParent";
	public static final String ACCOUNT_UNLOCK_BYPARENT = "/accountOpenByParent";
	
	public static final String CASINO_BET_LOCK = "/casinoBetLock"; 
	public static final String CASINO_BET_UNLOCK = "/casinoBetUnLock";
	
	public static final String AURA_BET_LOCK_UNLOCK = "/auraBetLockUnLock"; 
//	public static final String AURA_BET_UNLOCK = "/auraBetUnLock"; 
	public static final String UPDATE_USER_NETEXPOSURE = "/update-netexpsore"; 
	
	public static final String CREATE_USER = "masterSignup";
	public static final String DEMO_USER_SIGNUP = "demo-user-login";
	
	public static final String CHANGE_PASSWORD_BYPARENT = "/changePassword";
	public static final String CHANGE_PASSWORD_SELF = "/selfChangePassword";
	
	public static final String UPDATE_MINMAX_BET_DELAY_EVENT = "/updateMinMaxBetdelayEvent";
	
	public static final String API = "/api";
	public static final String ADMIN_CONTROLLER = "/admin";
	public static final String GET_USER_VISIT_AND_BET_COUNT = "/user-visit-bet-count";
	public static final String GET_FUNTING_USER_LIST = "/funting-user-list";
	public static final String UPDATE_ALLFANCY_MAXBET = "/updateallfancymaxbeet";
	
	public static final String CASINO_CONTROLLER = "/casino";
	public static final String AURA_CASINO_TABLE_LIST = "/aura-table-list";
	public static final String WINNER_PNL_FOR_ADMINS = "/get-winner-pnl-admins";
			
	
}
