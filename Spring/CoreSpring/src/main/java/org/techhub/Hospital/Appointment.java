package org.techhub.Hospital;

public class Appointment {
	private int appointmentId;
	private String appointmentDate;
	private String appointmentTime;
	
	private Patient patient;
	private Doctor doctor;
	
	
	
	
	
	
	
	Appointment(int id,String date,String time,Patient patient, Doctor doctor){
		appointmentId=id;
		appointmentDate=date;
		appointmentTime=time;
		this.patient=patient;
		this.doctor=doctor;
		
		
		
	}
	public void displayApp() {
		patient.display();
		doctor.displayDoctor();
		
		System.out.println("Appointment detail");
		System.out.println("----------------------------------------------------------------------");
		System.out.println(appointmentId+"\n"+appointmentDate+"\n"+appointmentTime);

	}


}
