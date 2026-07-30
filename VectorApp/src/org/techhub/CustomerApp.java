/*Q16.Create Customer class:
id
name
age
Store customers in Vector and display customers eligible for voting (age ≥18).
Description
Logical condition:
age >= 18
Input
1 Ravi 17
2 Meena 22
3 Arjun 19
4 Tina 15
Output
Eligible customers:

2 Meena 22
3 Arjun 19*/


package org.techhub;
import java.util.*;

public class CustomerApp {
	
	public static void main(String[]args) {
		Scanner in=new Scanner(System.in);
		Vector v=new Vector();
		System.out.println("enter number of customer");
		int n=in.nextInt();
		
		for(int i=0;i<n;i++) {
			System.out.println("enter id, name ,age");
			int id=in.nextInt();
			String name=in.next();
			int age=in.nextInt();
			
			Customer c=new Customer(id,name ,age);
			v.add(c);
		}
		
		System.out.println("Eligible Customer");
		for(int i=0;i<v.size();i++) {
			Customer c1=(Customer)v.get(i);
			
			if(c1.getAge()>=18) {
				System.out.println(c1.getId()+"\t"+c1.getName()+"\t"+c1.getAge());
			}
		}
	}

}
