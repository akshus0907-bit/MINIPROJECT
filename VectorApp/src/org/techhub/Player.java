package org.techhub;

public class Player {
	
	private int id;
	private String name;
	private int run;
	
	public Player() {}
	public Player(int id,String name,int run){
		this.id=id;
		this.name=name;
		this.run=run;
		
		
	}
	public void setid(int id) {
		this.id=id;
	}
	public int getid() {
		return id;
		
	}
	public void setname(String name) {
		this.name=name;
	}
	public String getname() {
		return name;
	}
	public void setrun(int run) {
		this.run=run;
	}
	public int getrun() {
		return run;
	}
	

}
