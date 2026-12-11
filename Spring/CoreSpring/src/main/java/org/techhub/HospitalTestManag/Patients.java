package org.techhub.HospitalTestManag;

public class Patients {
	 private int patientid;
	    private String patientname;
	    private int age;
	    private String bloodgroup;
	    private String number;
	
	
	public int getPatientid() {
			return patientid;
		}


		public void setPatientid(int patientid) {
			this.patientid = patientid;
		}


		public String getPatientname() {
			return patientname;
		}


		public void setPatientname(String patientname) {
			this.patientname = patientname;
		}


		public int getAge() {
			return age;
		}


		public void setAge(int age) {
			this.age = age;
		}


		public String getBloodgroup() {
			return bloodgroup;
		}


		public void setBloodgroup(String bloodgroup) {
			this.bloodgroup = bloodgroup;
		}


		public String getNumber() {
			return number;
		}


		public void setNumber(String number) {
			this.number = number;
		}


	Patients(int id, String name,int age,String bg,String num){
		patientid=id;
		patientname=name;
		this.age=age;
		bloodgroup=bg;
		number=num;
		
		
	}
	
	public void display() {
		System.out.println("patients details ");
		System.out.println("-----------------------------------------------------------------------");
		System.out.println(patientid+"\n"+patientname+"\n"+age+"\n"+bloodgroup+"\n"+number);
	}
	

}
