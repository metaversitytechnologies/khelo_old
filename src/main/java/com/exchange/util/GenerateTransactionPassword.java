package com.exchange.util;

import java.util.Random;

public class GenerateTransactionPassword {

	public static String generateTransactionPassword() {
		Random rand = new Random();
		return (rand.nextInt(900000) + 100000) + "";
	}
}
