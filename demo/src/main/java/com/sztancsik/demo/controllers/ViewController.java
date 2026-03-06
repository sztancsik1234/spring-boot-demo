package com.sztancsik.demo.controllers;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.sztancsik.demo.*;


@Controller
@RequestMapping("/")
public class ViewController {
	
	@Value("${spring.application.name}")
	private String name;
	private OrderService orderService;
	private CoffeeMachineRepository fixRepository;
	
	// private WebApplicationTemplateResolver templateResolver;
		
	ViewController(OrderService orderService, CoffeeMachineRepository coffeeMachineRepository)
	{
		this.fixRepository = coffeeMachineRepository;
		this.orderService = orderService;
	}
	
	@RequestMapping
	public String index()
	{
		orderService.placeOrder(new Item("Home page", 10));
		return "index.html";
	}
	
	@RequestMapping("fixes")
	public String listAllFixes(Model model)
	{
		model.addAttribute("fixList", fixRepository.findAll());
		return "fixes";
	}
	
	@RequestMapping("login")
	public String login()
	{
		return "login";
	}
}
