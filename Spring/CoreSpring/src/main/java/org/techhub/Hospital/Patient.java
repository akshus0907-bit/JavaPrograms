package org.techhub.Hospital;

public class Patient {
	private int pid;
	private String pname;
	private int age;
	private String gen;
	private String  mno;
	
	
	
	public int getPid() {
		return pid;
	}

	public void setPid(int pid) {
		this.pid = pid;
	}

	public String getPname() {
		return pname;
	}

	public void setPname(String pname) {
		this.pname = pname;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getGen() {
		return gen;
	}

	public void setGen(String gen) {
		this.gen = gen;
	}

	public String getMno() {
		return mno;
	}

	public void setMno(String mno) {
		this.mno = mno;
	}

	Patient(int pid, String pname, int age, String gender,String mno){
		this.pid=pid;
		this.pname=pname;
		this.age=age;
		this.gen=gender;
		this.mno=mno;
	}
	
	public void display() {
		System.out.println("patient details");
		System.out.println("----------------------------------------------------------------------");
		System.out.println(pid+"\n"+pname+"\n"+age+"\n"+gen+"\n"+mno);
	}

}
