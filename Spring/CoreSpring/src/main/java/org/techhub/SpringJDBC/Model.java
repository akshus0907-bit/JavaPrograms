package org.techhub.SpringJDBC;

public class Model {
	private int id;
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public float getPer() {
		return per;
	}

	public void setPer(float per) {
		this.per = per;
	}

	private String name;
	private float per;
	public Model() {}
	
	public Model( int id,String name,float per) {
		
		this.id=id;
		this.name=name;
		this.per=per;
	}
}
