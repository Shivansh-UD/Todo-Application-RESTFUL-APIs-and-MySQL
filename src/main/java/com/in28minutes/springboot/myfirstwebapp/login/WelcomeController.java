package com.in28minutes.springboot.myfirstwebapp.login;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;

@Controller
@SessionAttributes("name")
public class WelcomeController {

	// we can use this to log and debug our code
//	private Logger logger=LoggerFactory.getLogger(getClass());

	// this is used for authentication of the user (HARDCODED). Look at the the
	// Authentication service class too see how this works.
	// We have created an object of that class right here and we can use the method
	// in it by passing in our parameters below.
//	private AuthenticationService authenticationservice;
//	
//	
//	
//	//Without this constructor the application woulkd not work.
//	//another way to do this is to initialize the class as we do normally in java such as....
//	//private AuthenticationService as= new AuthenticationService. THIS IS NOT RECOMMENDED BECAUSE WE ARE WORKING WITH SPRING SO LET SPRING HANDLE THIS PART AS SHOWN BELOW WITH THE CONSTRUCTOR.  
//	public LoginController(AuthenticationService authenticationservice) {
//		super();
//		this.authenticationservice = authenticationservice;
//	}

	// Here we are using the get method. We are making it so that ONLY FOR GET
	// REQUESTS we are making use this method.
	// We can also change it to POST request as per our need.
	// LOOK AT THE NOTES TO DIFFERENTIATE WITHING THE TWO DIFFERENT KINDS OF
	// REQUESTS.
	@RequestMapping(value = "/", method = RequestMethod.GET)
	public String goToWelcomePage(ModelMap model) {
//		model.put("name", name);
//		System.out.println("Request param is "+name);//NOT RECOMMENDED FOR PRODUCTION
//		logger.debug("Request param is {}",name); // in this line the {} will get replaced by name
		model.put("name", getLoggedinUsername());
		return "welcome"; // in the return statement we must put the name of the .jsp file. In this case
						// the name is the login.jsp so we put login.
	}
	
	
	//this is a helper function used to help not have to hardcore username everytime and we can just call this function where we need
	//such as in the function above we use this. 
	//This method checks who is currently logged in, and returns their username.
	private String getLoggedinUsername() {
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		
		return authentication.getName();
		
	}
	
	

//	@RequestMapping(value = "login", method = RequestMethod.POST)
//	public String goToWelcomePage(@RequestParam String name, @RequestParam String password, ModelMap model) {
//		// make sure we put "name" rather than just name, otherwise it wont display on
//		// the webpage. This applies to everything not just name. that is used an
//		// example here.
//		// We're adding values to the model using key-value pairs (like a HashMap).
//		// The key must be in quotes (e.g., "name") so the web page can access it using
//		// ${name}.
//
//		if (authenticationservice.authenticate(name, password)) {
//			model.put("name", name);
//			model.put("password", password);
//
//			return "welcome";
//		}
//		model.put("errorMessage", "Not a valid user found. Please try again!");//THIS IS A IMPORTANT LINE**
//		//through this we are able to show the error message when the credentials are wrong. 
//		//IMPORTANT=> ONCE SOMETHING IS IN THE MODEL("errorMessage" or anything else) WE CAN MAKE USE OF IT IN THE JSP FILES. 
//		return "login";
//	}

}
