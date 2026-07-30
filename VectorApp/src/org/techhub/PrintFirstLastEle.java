/*Q6. Write a Java program to store integer elements in a Vector and display the first and last element.
Description
Create a Vector.
Store elements using add() method.
Use firstElement() and lastElement() methods.
Print both values.
Input
Enter number of elements:
5

Enter elements:
11
22
33
44
55
Output
First element = 11
Last element = 55*/


package org.techhub;
import java.util.*;

public class PrintFirstLastEle {

	public static void main(String[]args) {
		Scanner in=new Scanner(System.in);
		Vector v=new Vector();
		
		System.out.println("enter number of element in vector");
		int n=in.nextInt();
		
		System.out.println("enter element in vector");
		for(int i=0;i<n;i++) {
			int num=in.nextInt();
			v.add(num);
		}
		
		  System.out.println((int)v.firstElement());
		  System.out.println((int)v.lastElement());
		
	}
	}

