package com.mohan.newSpringpro.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Mohan1 {
	@Autowired
	manu m;
	@GetMapping("/")
	public String manu() {
		System.out.println("hello this is mohan");
		return "this is spring boot application";
	}
	@GetMapping("/mm")
	public String mm() {
		System.out.println("hiii");
		return "Here you have to give the url as /mm ";
	}
	@GetMapping("/mm1/{s}")
	public String m(@PathVariable String s) {
		System.out.println("hiii"+m.c()+s);
		return "Here you have  called manu class "+s;
	}
	
	
	
}
