package org.techub.Anotation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component

public class InsuranceController {
	@Autowired
	@Qualifier("vehicalinsurance")
	private InsuranceService insuranceService;
	
	public void showPolicy() {
		insuranceService.displayPolicyDetails();
	}
	

}
