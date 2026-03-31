package com.exchange.api.bean;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;

@Data
@Document(value = "client_banner")
public class ClientLoginBanner {

	@Id
    private String id;
    private String imagetype;
    private String imagepath;
}
