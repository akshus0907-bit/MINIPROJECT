package org.techhub.model;


 public class Developer extends Employee{
	private int bonus;

	public Developer(int EmpId ,String name ,int BasicSalary,int bonus) {
		super(EmpId,name, BasicSalary);
		this.bonus=bonus;
		
	}
	public  int CalculaterSalry() {
		int total= BasicSalary + bonus;
		return total;
	}
	public void submitReport() {
		System.out.println("Developer submit daily report");
		}
	

}
