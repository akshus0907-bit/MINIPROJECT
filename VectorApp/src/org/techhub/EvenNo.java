/*Q8. Write a Java program to count how many even numbers are present in a Vector.
Description
Store integer values.
Traverse using loop.
Check number % 2 == 0.
Count even numbers.
Input
Enter elements:
10
15
20
25
30
Output
Total even numbers = 3*/




package org.techhub;
import java.util.*;

public class EvenNo {
	public static void main(String[]args) {
		Scanner in=new Scanner(System.in);
		Vector v=new Vector();
		
		System.out.println("enter number of element");
		int n=in.nextInt();
		
		System.out.println("enter element in vector");
		for(int i=0;i<n;i++) {
			int num=in.nextInt();
			v.add(num);
			
		}
		int evencount=0;
		for(int j=0;j<v.size();j++) {
			if((int)v.get(j)%2==0) {
				
				evencount++;
			}
		}
			System.out.println("total even number="+evencount);
		}
	}


