package org.techhub;

public class Employee {

	private String name;
	private int id;
	private int sal;
	
	public Employee() {}
	
	public Employee(String name,int id,int sal) {
		this.name=name;
		this.id=id;
		this.sal=sal;
	}
	public void setname(String name) {
		this.name=name;
	}
	public String getname() {
		return name;
	}
	public void setid(int id) {
		this.id=id;
		
	}
	public int  getid() {
		return id;
	}
	public void setsal(int sal) {
		this.sal=sal;
	}
	public int getsal() {
		return sal;
	}
}