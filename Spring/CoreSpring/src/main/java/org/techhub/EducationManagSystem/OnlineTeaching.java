package org.techhub.EducationManagSystem;
import org.springframework.stereotype.Component;
@Component("Online")
public class OnlineTeaching implements TeachingService{
	public void  TeachingMode() {
		System.out.println("online teaching");
	}

}
