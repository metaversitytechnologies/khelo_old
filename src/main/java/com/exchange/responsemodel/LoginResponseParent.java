package com.exchange.responsemodel;

import lombok.Data;

@Data
public class LoginResponseParent {
	public String type;
    public LoginDataResponseModel data;
    public String token;
    public Object mdsToken;
    public int responseCode;
    public String message;
    private String scoreUrl;
	private String liveTvUrl;
}
