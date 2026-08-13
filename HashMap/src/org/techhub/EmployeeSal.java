/*Q5. Store Employee Salary
Question
Create a Map containing employee names and salaries. Display all employees whose salary is greater than 50,000.
Explanation
Iterate through entrySet() and apply a condition on the Map value.
Input
Rahul 45000
Amit 60000
Priya 75000
Neha 48000
Output
Amit = 60000
Priya = 75000*/





package org.techhub;

import java.util.*;

public class EmployeeSal {

	public static void main(String[] args) {
		Scanner in=new Scanner(System.in);
		
		HashMap<String , Integer>map=new HashMap<>();
		
		System.out.println("enter number of employee");
		int n=in.nextInt();
		
		for(int i=0;i<n;i++) {
		
		System.out.println("enter employee name and salary");
		String name=in.next();
		int sal=in.nextInt();
		
		map.put(name, sal);
		}
		
		for(Map.Entry<String, Integer> entry: map.entrySet()) {
			if(entry.getValue()>5000) {
				System.out.println(entry.getKey()+" "+entry.getValue());
			}
		}
		}
	}

		
		
		
		
	


