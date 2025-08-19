package com.leavemanagement.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class MyAppSecurity 
{
    @Bean
    PasswordEncoder pwdEncoder()
	{
		return new BCryptPasswordEncoder();
	}

    @Bean
    SecurityFilterChain securityChain(HttpSecurity http) throws Exception
	{
		return http.csrf(csrf -> csrf.disable())
		.authorizeHttpRequests(auth -> auth.anyRequest().permitAll())
		.build();
//		auth.requestMatchers("/admin/**", "/employee**").permitAll().anyRequest().authenticated())
	}
	
}
