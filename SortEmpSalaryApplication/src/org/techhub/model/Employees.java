/*Question 131: Write a Java program to sort employee data using interface and array.
Asked In Practice Assignment
Create a POJO class Employee with fields id, name, and salary.
Create an interface SortService with method sort(Employee e[]).
Sort employees based on salary in ascending order.

Input:
Enter number of employees: 3

Output:
Employees sorted by salary*/




package org.techhub.model;

public class Employees {
	private int id;
	private String name;
	private int salary;
	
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

	public int getSalary() {
		return salary;
	}

	public void setSalary(int salary) {
		this.salary = salary;
	}

	public Employees() {}
	
	public Employees(int id,String name,int salary) {
		this.id=id;
		this.name=name;
		this.salary=salary;
		
	}

}
