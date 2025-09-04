package com.in28minutes.springboot.myfirstwebapp.model;

import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;




//THIS IS AN EXAMPLE OF HOW MODEL MAP WORKS
//In this case we are sending a request in to use a actual word we pass in to the website at start from the url like http://localhost8080/usingmodelmap?name=Shivansh.

@Controller
public class Model {
	
	//we can use this to log and debug our code
//	private Logger logger=LoggerFactory.getLogger(getClass());

	@RequestMapping("usingmodelmap")
	public String sendingInParam(@RequestParam String name, ModelMap model) {
		model.put("name", name);
		System.out.println("Request Param is "+ name);
		return "usingmodelmap";
	}
}




