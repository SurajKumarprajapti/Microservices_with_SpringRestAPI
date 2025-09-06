package com.springboot.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springboot.client.WelcomeClient;

@RestController
public class GreetRestController {
	
	@Autowired
	private WelcomeClient client;
	
	@GetMapping("/greet")
	public String GetGreetMsg() {
		String welcomeMsg = client.invokeWelcomeMsg();
		String msg="Good Morning, ";
		return msg.concat(welcomeMsg);
	}
}
