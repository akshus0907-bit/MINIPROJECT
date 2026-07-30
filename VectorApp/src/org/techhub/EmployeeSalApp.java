/*Q12.Create an Employee POJO class with:
id
name
salary
Store employees in Vector and display employees having salary greater than 25000.
Description
Logical operation:
if(salary > 25000)
Input
1 Raj 20000
2 Simran 30000
3 Ajay 27000
4 Ramesh 18000
Output
Employees with salary above 25000:

2 Simran 30000
3 Ajay 27000*/



package org.techhub;
import java.util.*;

public class EmployeeSalApp {
	public static void main(String[]args) {
		Vector v=new Vector();
		Scanner in=new Scanner(System.in);
		System.out.println("enter number of element in vector");
		int n=in.nextInt();
		
		for(int i=0;i<n;i++) {
			System.out.println("enter id ,name,salary");
			int id=in.nextInt();
			String name=in.nextLine();
			in.nextLine();
			int salary=in.nextInt();
			EmployeeSal e=new EmployeeSal(id,name,salary);
			v.add(e);
			
		}
		System.out.println("Employee with salary above 25000");
		for(int i=0;i<v.size();i++) {
			
			EmployeeSal e1=(EmployeeSal)v.get(i);
			if(e1.getSalary()>25000) {
				
				System.out.println(e1.getId()+"\t"+e1.getName()+"\t"+e1.getSalary());
			}
		}
	}

}
