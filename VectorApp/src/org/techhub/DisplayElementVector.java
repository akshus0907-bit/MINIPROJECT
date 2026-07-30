/*Q1.Write a Java program to store 5 integer elements in a Vector and display all elements.
Description
Create a Vector of Integer type.
Accept 5 numbers from user.
Store them using add() method.
Display elements using loop.
Input
Enter 5 numbers:
10
20
30
40
50
Output
Vector elements are:
10
20
30
40
50*/


package org.techhub;
import java.util.*;

public class DisplayElementVector {
	public static void main(String[]args) {
		Scanner in=new Scanner(System.in);
		
		Vector v=new Vector(5);
		System.out.println("enter 5 element in vector");
		for(int i=0;i<5;i++) {
			int nums=in.nextInt();
			v.add(nums);
			
			
			
		}
		System.out.println("vector element are:");
		for(int j=0;j<v.size();j++) {
			System.out.println(v.get(j));
		}
	}
}
	
	
	


