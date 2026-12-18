package org.techhub.EducationManagSystem;
import org.springframework.stereotype.Component;
@Component("Hybrid")

public class HybridTeaching implements TeachingService{
	public void TeachingMode() 
	{
		System.out.println("Hybrid Teaching");
	}

}
