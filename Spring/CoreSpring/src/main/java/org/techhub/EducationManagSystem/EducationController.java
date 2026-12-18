package org.techhub.EducationManagSystem;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
@Component

public class EducationController {
	
	@Autowired
	@Qualifier("Online")
	private TeachingService teachingservice;
	
	public void showEdu() {
		teachingservice.TeachingMode();
	}

}




