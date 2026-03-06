package com.sztancsik.demo.controllers;

import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.sztancsik.demo.CoffeeMachineRepository;
import com.sztancsik.demo.Fix;

@RestController
@RequestMapping("/api/fixes")
public class CoffeeMachineController
{
	private CoffeeMachineRepository machineRepository;
	
	CoffeeMachineController(CoffeeMachineRepository machineRepository)
	{
		this.machineRepository = machineRepository;
	}
	
	@GetMapping
	public Iterable<Fix> GetAllFixes()
	{
		return machineRepository.findAll();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Fix> GetFixById(@PathVariable Long id)
	{
		try 
		{
			Optional<Fix> result = machineRepository.findById(id);
			if (!result.isEmpty()) return ResponseEntity.ok(result.get());
			else return ResponseEntity.notFound().build(); 
			
		} 
		catch (IllegalArgumentException e)
		{
			return ResponseEntity.badRequest().build();
		}
	}
	
	@PostMapping
	public Fix PostFix(@RequestBody Fix fix)
	{
		machineRepository.save(fix);
		return fix;
	}
}
