package com.exchange.util;


public class UtilMethods {

	public static String isPasswordValid(String inputPassword) {
		if (null == inputPassword || inputPassword.length() < 8) return "Minimum 8 character password required";
		if (inputPassword.length() > 12) return "Password must be less than 13 character";
		if (!inputPassword.matches(".*\\d.*")) return "Password must Contain atleast 1 Number";
		if (!inputPassword.matches(".*[a-zA-Z].*")) return "Password must Contain atleast 1 Alphabet";
		return null;
	}
	
	public static String getSportNameById(int sportId) {
		if (4 == sportId) return "Cricket";
		if (2 == sportId) return "Tennis";
		if (1 == sportId) return "Soccer";
		if (3 == sportId) return "Golf";
		if (1477 == sportId) return "Rugby League";
		if (6 == sportId) return "Boxing";
		if (7 == sportId) return "Horse Racing";
		if (8 == sportId) return "Motor Sport";
		if (5014 == sportId) return "Virtual Casino";
		if (5015 == sportId) return "Our Casino";
		if (27454571 == sportId) return "Esports";
		if(323334 == sportId) return "Aura Casino";
		if(323337 == sportId) return "Q_TECH";
		if(323338 == sportId) return "Super Nova";
		return "";
	}
}
