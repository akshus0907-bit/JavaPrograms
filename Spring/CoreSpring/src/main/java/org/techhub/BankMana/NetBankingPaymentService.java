package org.techhub.BankMana;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class NetBankingPaymentService implements PaymentService{
	public void payment() {
		System.out.println("net banking payment sayatem");
	}

}
