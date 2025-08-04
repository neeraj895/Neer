package com.js.sb_mvc_rest_security.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

	@GetMapping("/public")
	public String publicEndpoint() {
		return "This is a publicendpoint";
	}

	@GetMapping("/Private")
	public String privateEndpoint() {
		return "This is Secured endpoint";
	}

	@GetMapping("/Admin")
	public String publicAdminEndpoint() {
		return "Admin bhai zinda bhad";
	}

}
