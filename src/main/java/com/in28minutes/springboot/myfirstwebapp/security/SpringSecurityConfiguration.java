package com.in28minutes.springboot.myfirstwebapp.security;

import static org.springframework.security.config.Customizer.withDefaults;

import java.util.function.Function;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SpringSecurityConfiguration {
//	//We will be using In Memory to set up custom user name and password
//	
//	/*
//	 * 
//	 * These lines import classes that help with user login and security:
//
//			1. User – to create a user.
//
//			2. UserDetails – to hold the user's information.
//
//			3. InMemoryUserDetailsManager – stores users in memory, not in a database.
//			
//			THE USER IS JUST STORED IN THE APPS MEMORY WHILE ITS RUNNING
//	 * 
//	 * */
//	
//	@Bean
//	public InMemoryUserDetailsManager createUserDetailsManager() {
//		//Here we are making use of the UserDetails class and setting up custom username and password for our application and assigning it roles such as user and admin.
//		
//		
//		UserDetails userDetails1 = createNewUser("shivansh", "pwd");
//		UserDetails userDetails2 = createNewUser("gupta", "pwd");
//
//		
//		return new InMemoryUserDetailsManager(userDetails1, userDetails2);
//	}
//
//
//	private UserDetails createNewUser(String username, String password) {
//		//Whatever input comes in this password encoder will encode it and then configure the user details to see if they are correct
//		Function<String, String> passwordEncoder = input -> passwordEncoder().encode(input);
//		UserDetails userDetails = User.builder().passwordEncoder(passwordEncoder).username(username).password(password).roles("USER","ADMIN").build();
//		return userDetails;
//	}
//	
//	
//	@Bean//Since we configured a new password encryptor, spring security starts using this now. 
//	public PasswordEncoder passwordEncoder() {
//		return new BCryptPasswordEncoder();//Implementation of PasswordEncoder that uses the BCrypt strong hashing function.
//	}
//	
////THINGS WE NEED TO DO IN-ORDER FOR SPRING SECURITY TO ALLOW US TO WORK WITH H2-CONSOLE:
//	//All URLs are protected 
//	//A login form is for unauthorized requests 
//	//CSRF(Cross Site Request Forgering) disabled
//	//Frames enabled 
//	
//	
//	//In Spring Security, a Security Filter Chain is a sequence of filters that check and protect every HTTP request before it reaches your app's controller.
////	@Bean 
////	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
////		http.authorizeHttpRequests(auth -> auth.anyRequest().authenticated());
////		
////		http.formLogin(withDefaults());
////		
////		http.csrf().disable();
////		http.headers().frameOptions().disable();
////		return http.build();
////		
////	}
//	
	
	
	//uncomment the previous stuff if needed but this bean below is enough for security of the API calls
	//we can uncomment the forst bean when we have multiple users and want verify them aswell.
	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		
		// 1. All Requests should be authenticated
		http.authorizeHttpRequests(auth -> auth.anyRequest().authenticated());
		
		// 2. If a request is not authenticated, a web page is shown
		http.httpBasic(withDefaults());
		
		//3. CSRF -> Post, PUT
//		http.csrf().disable();  //THIS WAS THE WAY TO DISABLE CSRF IN OLDER VERSIONS OF SPRING, THE NEW VERSION TO DO IT IS BELOW***
		http.csrf(csrf -> csrf.disable());

		
		
		return http.build();
	}

}
