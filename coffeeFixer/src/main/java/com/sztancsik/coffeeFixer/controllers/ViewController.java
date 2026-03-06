package com.sztancsik.coffeeFixer.controllers;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;


@Controller
@RequestMapping("/")
public class ViewController {
	
	@Value("${spring.application.name}")
	private String name;
	
	// private WebApplicationTemplateResolver templateResolver;
		
	ViewController()
	{
		
	}
	
	@RequestMapping
	public String index()
	{
		System.out.println("Homepage requested");
		return "index.html";
	}
}
