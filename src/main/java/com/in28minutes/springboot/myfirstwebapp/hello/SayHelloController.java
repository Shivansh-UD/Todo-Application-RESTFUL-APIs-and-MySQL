package com.in28minutes.springboot.myfirstwebapp.hello;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;



@Controller
public class SayHelloController {
	
	
	
	@RequestMapping("say-hello")//this configures a URL for this specific method
	@ResponseBody
	public String sayHello() {
		return "Hello! what are you learning today?";	
	}
	
	
	
	
	@RequestMapping("say-hello-html")//this configures a URL for this specific method
	@ResponseBody
	public String sayHelloHtml() {
		
		//Think of StringBuffer like a whiteboard where you can erase and rewrite text easily
		StringBuffer sb=new StringBuffer();
		sb.append("<html>");
		sb.append("<head>");
		sb.append("<title>My First HTML page</title>"); //name of the tab we are on currently
		sb.append("</head>");
		sb.append("<body>");
		sb.append("My first HTML page with body");//stuff displayed on the page upon start
		sb.append("</body>");
		sb.append("</html>");
		
		return sb.toString();	
	}
	
	
	//this is the function where we use the view files we created (jsp)

	@RequestMapping("say-hello-jsp")
	public String sayHelloJsp() {
		return "sayHello";
	}
}
