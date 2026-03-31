package com.exchange.util;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.amazonaws.auth.AWSStaticCredentialsProvider;
import com.amazonaws.auth.BasicAWSCredentials;
import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.AmazonS3ClientBuilder;

@Configuration
public class AwsS3Config {

    private static final String REGION = "blr1"; // e.g., "nyc3"
    private static final String ACCESS_KEY = "DO00BL7UX9UTD42BHZ23";
    private static final String SECRET_KEY = "y8YmMOYj9mvXXjLHjPeccoUZgV5ROyrCUBvSP2T4yvI";

    @Bean
    public AmazonS3 s3Client() {
        BasicAWSCredentials credentials = new BasicAWSCredentials(ACCESS_KEY, SECRET_KEY);
        return AmazonS3ClientBuilder.standard()
                .withEndpointConfiguration(new AmazonS3ClientBuilder.EndpointConfiguration(REGION + ".digitaloceanspaces.com", REGION))
                .withCredentials(new AWSStaticCredentialsProvider(credentials))
                .build();
    }
}