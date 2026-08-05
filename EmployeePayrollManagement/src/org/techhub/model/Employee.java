/*3. Employee Payroll Management System
A company wants to automate salary calculation.
Requirements:
•	Create a superclass Employee. 
•	Create child classes Developer, Tester, and Manager. 
•	Every employee has different salary calculation logic. 
•	Every employee must submit a daily work report. 
•	Employee ID cannot be changed after assignment. 
•	Initialize common employee details using the parent constructor. 
•	HR should calculate salaries using a single Employee reference. 
•	Prevent modification of company policy method. 
Implement using:
•	Inheritance 
•	Abstract Class 
•	Interface 
•	Dynamic Polymorphism 
•	Overriding 
•	super() Constructor 
•	final Keyword 
•	Loose Coupling */



package org.techhub.model;

public class Employee {

	 protected final int EmpId;
	    protected String name;
	    protected int BasicSalary;
	public Employee(int EmpId ,String name,int BasicSalary ) {
		this.EmpId=EmpId;
		this.name=name;
		this.BasicSalary=BasicSalary;
	}
	void display() {
		System.out.println("Id ="+EmpId+"\nName:"+name+"\nbasicSalary:"+BasicSalary);
	}
	public int  CalculateSalary() {
		return BasicSalary;}
	
	public void CompanyPolicy() {
		
	}
	
	

}
