package org.techhub.Hospital;

public class Doctor {
	private int doctorId; 
	private  String doctorName;
	private String specialization;
	private double consultationFees;
	
	
	
	Doctor(int id, String name,String spz,double con){
		doctorId=id;
		doctorName=name;
		specialization=spz;
		consultationFees=con;
		
	}
	
	

	public void displayDoctor() {
		System.out.println("doctor details");
		System.out.println("----------------------------------------------------------------------");
		System.out.println(doctorId+"\n"+doctorName+"\n"+specialization+"\n"+consultationFees);
		
	}


}
