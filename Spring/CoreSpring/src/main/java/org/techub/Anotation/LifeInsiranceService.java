package org.techub.Anotation;
import org.springframework.stereotype.Component;
@Component("lifeInsurance")

public class LifeInsiranceService  implements InsuranceService{
	
	
	public void displayPolicyDetails() {
		System.out.println("life insurance policy");
		System.out.println("policy:life protection");
		System.out.println("premium:5000");
	}

}
