package com.example.demo.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;

@Configuration
@EnableWebSecurity
public class SpringSecurity{
	@Override
	protectted void configure(Httpsecurity hhtp) throws Exception{
		http.authorizeRequest()
		.antmatcher("/journal/**").authenticated()
		.anyrequest().permitAll()
		.and()
		.httpbasic()
	}
}
