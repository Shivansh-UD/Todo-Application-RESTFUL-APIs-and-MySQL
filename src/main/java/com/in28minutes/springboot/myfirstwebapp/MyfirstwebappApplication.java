package com.in28minutes.springboot.myfirstwebapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@SpringBootApplication
public class MyfirstwebappApplication {

	public static void main(String[] args) {
		SpringApplication.run(MyfirstwebappApplication.class, args);
	}
	
	
	
	
	/**
	 * Configures CORS (Cross-Origin Resource Sharing) rules for the backend.
	 *
	 * Why this is needed:
	 * - Our React frontend runs on http://localhost:3000
	 * - Our Spring Boot backend runs on http://localhost:8080
	 * - Browsers block requests between different ports unless CORS rules are defined
	 *
	 * What each line does:
	 * 1) registry.addMapping("/**")
	 *    → Apply these CORS rules to ALL endpoints in the backend
	 *
	 * 2) .allowedOrigins("http://localhost:3000")
	 *    → Only allow requests from the React app at localhost:3000
	 *
	 * 3) .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
	 *    → Allow these types of HTTP requests
	 *
	 * 4) .allowedHeaders("*")
	 *    → Allow any request headers (like Content-Type, Authorization, etc.)
	 *
	 * 5) .allowCredentials(true)
	 *    → Allow cookies / login information to be included in requests
	 *
	 * ✅ In short: This makes it possible for the React app
	 * to safely communicate with the Spring Boot backend.
	 */	
	
	@Bean
	public WebMvcConfigurer corsConfigurer() {
	    return new WebMvcConfigurer() {
	        @Override
	        public void addCorsMappings(CorsRegistry registry) {
	            registry.addMapping("/**")
	                    .allowedOrigins("http://localhost:3000")
	                    .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
	                    .allowedHeaders("*")
	                    .allowCredentials(true);
	        }
	    };
	}

}
