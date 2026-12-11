package org.techhub.HospitalTestManag;

public class MedicalTest {
	private int testid;
	private String testname;
	private String testDate;
	private double testCharge;
	
	private Patients patients;
	private Laboratory laboratory;
	
	
	public int getTestid() {
		return testid;
	}

	public void setTestid(int testid) {
		this.testid = testid;
	}

	public String getTestname() {
		return testname;
	}

	public void setTestname(String testname) {
		this.testname = testname;
	}

	public String getTestDate() {
		return testDate;
	}

	public void setTestDate(String testDate) {
		this.testDate = testDate;
	}

	public double getTestCharge() {
		return testCharge;
	}

	public void setTestCharge(double testCharge) {
		this.testCharge = testCharge;
	}

	public Patients getPatients() {
		return patients;
	}

	public void setPatients(Patients patients) {
		this.patients = patients;
	}

	public Laboratory getLaboratory() {
		return laboratory;
	}

	public void setLaboratory(Laboratory laboratory) {
		this.laboratory = laboratory;
	}

	MedicalTest(int id,String name,String date,double charge,Patients patients, Laboratory laboratory){
		testid=id;
		testname=name;
		testDate=date;
		testCharge=charge;
		this.patients=patients;
		this.laboratory=laboratory;
	}
	
	public void displaymec() {
		patients.display();
		laboratory.displaylab();
		System.out.println("Test Details");
		System.out.println("-----------------------------------------------------------");
		System.out.println(testid+"\n"+testname+"\n"+testDate+"\n"+testCharge);
	}

}
