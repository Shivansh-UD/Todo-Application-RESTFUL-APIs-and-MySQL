package com.in28minutes.springboot.myfirstwebapp.review;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class Review {
	
	//we can use this to log and debug our code
//	private Logger logger=LoggerFactory.getLogger(getClass());

	@RequestMapping("review")
	public String showReviewPage() {
//		model.put("name", name);
//		System.out.println("Request param is "+name);//NOT RECOMMENDED FOR PRODUCTION
//		logger.debug("Request param is {}",name); // in this line the {} will get replaced by name
		return "review"; // in the return statement we must put the name of the .jsp file. In this case the name is the login.jsp so we put login.
	}
}




