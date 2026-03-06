package com.sztancsik.demo;

import org.springframework.stereotype.Service;

@Service
public class OrderService {
	private PaymentService paymentService;
	
	OrderService(PaymentService paymentService)
	{
		this.paymentService = paymentService;
	}
	
	public void placeOrder(Item item)
	{
		paymentService.Charge(item.price);
		
		// make delivery request
	}
}
