package org.techhub;

public class Student {
	
	private int id;
	private String name;
	private String branch;
	private float percentage;
	
	
	public Student() {}
	public Student(int id,String name,String branch,float percentage) {
		this.id=id;
		this.name=name;
		this.branch=branch;
		this.percentage=percentage;
	}
	
	public void setid(int id) {
		this.id=id;
	}
	public int getid() {
		return id;
	}
	public void setname(String name){
		this.name=name;
		
	}
	public String getname() {
		return name;
	}
	public void setbranch(String branch) {
		this.branch=branch;
	}
	public String getbranch() {
		return branch;
	}
	public void setpercentage(float percentage) {
		this.percentage=percentage;
	}
	public float getpercentage() {
		return percentage;
	}
	

}
