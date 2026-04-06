package com.yosiachrst.learn.security.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WebController {

	@GetMapping("/welcome")
	public String welcome() {
		return "Hello World!";
	}
}
