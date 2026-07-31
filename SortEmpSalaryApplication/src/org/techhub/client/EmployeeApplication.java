package org.techhub.client;
import java.util.*;
import org.techhub.model.*;
import org.techhub.service.*;


public class EmployeeApplication {
	
	public static void main(String[]args) {
		Scanner in=new Scanner(System.in);
		
		System.out.println("enter number of employee:");
		int n=in.nextInt();
		
		Employees e[]=new Employees[n];
		for(int i=0;i<n;i++) {
			e[i]=new  Employees();
			
			System.out.println("enter order id");
			e[i].setId(in.nextInt());
			
			System.out.println("enter name");
			e[i].setName(in.next());
			
			System.out.println("salary");
			e[i].setSalary(in.nextInt());
			
			
			
		}
		SortService bs = new SortServiceImpl();
		bs.sort(e);
		
	}
	
	

}



