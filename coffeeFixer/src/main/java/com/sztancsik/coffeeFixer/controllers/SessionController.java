package com.sztancsik.coffeeFixer.controllers;


import com.sztancsik.coffeeFixer.DTOs.RegistrationDto;

import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.UserDetailsManager;


@Controller
public class SessionController {
	
	UserDetailsManager userDetailManager;
	PasswordEncoder passwordEncoder;
	
	@Autowired
	public SessionController(UserDetailsManager userDetailManager, PasswordEncoder passwordEncoder)
	{
		this.userDetailManager = userDetailManager;
		this.passwordEncoder = passwordEncoder;
		
		System.out.println("SessionController created by Spring");
	}
	
	public SessionController() {
		// TODO Auto-generated constructor stub
	}
	

	@GetMapping("login")
	public String login()
	{
		// TODO: This:
		System.out.println("login requested");
		return "login";
	}
	
	@GetMapping("register")
	public String register(Model model)
	{
		System.out.println("register requested");
		
		model.addAttribute("registrationDto", new RegistrationDto());
		return "register";
	}
	
	@PostMapping("register")
	public String postRegister(	@Valid
								@ModelAttribute("registrationDto")
								RegistrationDto dto,
					            BindingResult bindingResult,
					            Model model)
	{
		System.out.println("registration data posted");
		
		

		if (userDetailManager.userExists(dto.getUsername()))
		{
			System.out.println("Username already in use");
			bindingResult.rejectValue("username", "409", "username already in use");
			return "/register";
		}
		
        if (bindingResult.hasErrors()) {
        	System.out.println("bindingResult has errors");
            return "/register";
        }
		
		UserDetails userdetails = User.builder()
				.username(dto.getUsername())
				.password(dto.getPassword())
				.passwordEncoder(passwordEncoder::encode)
				.build();
		try {
			userDetailManager.createUser(userdetails);
		}
		catch (DuplicateKeyException e) {
			System.out.println("Attempted to create user with name that already exists!");
			return "register?usernameInvalid";
		}
		System.out.println("registration done");
		return "redirect:/login?registered";
	}
}
