package org.techhub.HospitalTestManag;

public class Laboratory {
	private int labid;
	public int getLabid() {
		return labid;
	}

	public void setLabid(int labid) {
		this.labid = labid;
	}

	public String getLabname() {
		return labname;
	}

	public void setLabname(String labname) {
		this.labname = labname;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getContactnumber() {
		return contactnumber;
	}

	public void setContactnumber(String contactnumber) {
		this.contactnumber = contactnumber;
	}

	private String labname;
	private String location;
	private String contactnumber;
	
	Laboratory(int id,String name,String l,String loc){
		labid=id;
		labname=name;
		location=l;
		contactnumber=loc;
	}
	
	

	public void displaylab() {
		System.out.println("LAboratory details");
		System.out.println("--------------------------------------------------------------");
		System.out.println(labid+"\n"+labname+"\n"+location+"\n"+contactnumber);
	}
	}



