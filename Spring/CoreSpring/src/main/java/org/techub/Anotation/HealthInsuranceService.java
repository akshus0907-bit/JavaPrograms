package org.techub.Anotation;
import org.springframework.stereotype.Component;
@Component("healthinsurance")

public class HealthInsuranceService  implements InsuranceService{
	public void displayPolicyDetails() {
		
			System.out.println("Health Insurance");
			System.out.println("Policy :health protection");
			System.out.println("preminum:4000");
			
		}
	}
	
	


