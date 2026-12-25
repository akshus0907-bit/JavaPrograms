package org.techhub.BankMana;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component

public class UPIPaymentService implements PaymentService{
	public void payment() {
		System.out.println("UPI payment system");
	}

}
