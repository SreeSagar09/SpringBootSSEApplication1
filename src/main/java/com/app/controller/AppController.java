package com.app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping(path = "/app")
public class AppController {
	
	@GetMapping(path = "/homePage")
	public String getHomePage() {
		
		String pageName = null;
		try {
			pageName = "home";
		} catch (Exception e) {
			e.printStackTrace();
			pageName = "error";
		}
		return pageName;
	}
}
