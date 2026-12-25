package org.techhub.BankMana;

import org.springframework.stereotype.Component;

@Component
public class DebitCardPaymentService implements PaymentService{
	public void payment() {
		System.out.println("debit card payment service");
		}

}
