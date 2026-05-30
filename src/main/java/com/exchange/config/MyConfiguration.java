package com.exchange.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import com.exchange.security.CsrfProtectionInterceptor;
import com.exchange.security.JwtAuthenticationInterceptor;

import org.springframework.beans.factory.annotation.Autowired;

@Configuration
public  class MyConfiguration  implements WebMvcConfigurer  {

	@Autowired
	private CsrfProtectionInterceptor csrfProtectionInterceptor;

	@Autowired
	private JwtAuthenticationInterceptor jwtAuthenticationInterceptor;

	 @Override
	    public void addCorsMappings(CorsRegistry registry) {
	        registry.addMapping("/**").allowedMethods("*");
	    }

	 @Override
	 public void addInterceptors(InterceptorRegistry registry) {
	 	registry.addInterceptor(csrfProtectionInterceptor)
	 			.addPathPatterns("/api/**")
	 			.excludePathPatterns("/api/loginadmin", "/api/health-check", "/api/results/**", "/api/score-proxy/**", "/api/demo-user-login", "/api/casino-proxy");

	 	registry.addInterceptor(jwtAuthenticationInterceptor)
	 			.addPathPatterns("/**")
	 			.excludePathPatterns("/api/loginadmin", "/api/auth/refresh", "/api/auth/encryption/public-key", "/api/health-check", "/api/results/**", "/api/score-proxy/**", "/api/demo-user-login", "/api/casino-proxy", "/casino-ws/**", "/score-ws/**", "/socket-iframe-*/**", "/", "/error", "/favicon.ico", "/**/*.css", "/**/*.js", "/**/*.png", "/**/*.jpg", "/**/*.jpeg", "/**/*.gif", "/**/*.svg", "/webjars/**");
	 }
	}

