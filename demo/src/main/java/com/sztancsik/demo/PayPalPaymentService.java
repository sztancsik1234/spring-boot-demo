package com.sztancsik.demo;

import org.springframework.stereotype.Service;

@Service
public class PayPalPaymentService implements PaymentService {

	@Override
	public void Charge(float amount) {
		System.out.println("Paypal card charged with: " + amount);	
	}

}
