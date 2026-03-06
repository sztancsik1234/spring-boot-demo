package com.sztancsik.demo;

public class VizaPaymentService implements PaymentService {

	@Override
	public void Charge(float amount) {
		System.out.println("Viza card charged with: " + amount);		
	}

}
