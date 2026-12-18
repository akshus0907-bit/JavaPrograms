package org.techub.Anotation;
import org.springframework.stereotype.Component;

@Component("vehicalinsurance")

public class VehicleInsuranceService implements InsuranceService{
	public void displayPolicyDetails() {
		System.out.println("Vehicle insurance");
		System.out.println("policy:protect vehicle");
		System.out.println("premium:1000");
		
	}
	

}
