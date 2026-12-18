package org.techhub.EducationManagSystem;
import org.springframework.stereotype.Component;
@Component("Offline")

public class OfflineTeaching implements TeachingService {
	public void TeachingMode() {
		System.out.println("online teaching");
	}

}
