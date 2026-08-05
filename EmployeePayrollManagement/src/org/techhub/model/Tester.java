package org.techhub.model;

public class Tester extends Employee {
	private int testingAllownce;

	public Tester(int EmpId ,String name , int BasicSalary ,int testingAllownce) {
		super(EmpId , name, BasicSalary);
		this.testingAllownce=testingAllownce;
	}
	public  int  CalculateSalary() {
		int total=BasicSalary +testingAllownce;
		return total;
	}
	public void submitReport() {
		System.out.println("Tester submit daily task");
		
	}
	

}
