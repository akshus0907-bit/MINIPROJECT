package org.techhub.model;

public class Manager extends Employee {
	private int incentive;

	public Manager(int EmpId,String name ,int BasicSalary ,int incentive) {
		super(EmpId,name,BasicSalary);
	    this.incentive=incentive;
		
	}
	public int calculateSalary() {
		int total= BasicSalary+incentive;
		
		return total;
	}
	public void submitReport() {
		System.out.println("manager submit daaily task");
		
	}

}
