/*Q5. Write a Java program to find the maximum element in a Vector.
Description
Store integer values.
Assume first element as max.
Compare with remaining elements.
Print maximum value.
Input
Enter elements:
12
45
7
89
34
Output
Maximum element is 89*/



package org.techhub;
import java.util.*;

public class FindMax {
	public static void main(String[]args) {
		Vector v=new Vector();
		Scanner in=new Scanner(System.in);
		
		System.out.println("enter number of element in vector");
		int n=in.nextInt();
		
		System.out.println("enter element in vector");
		for(int i=0;i<n;i++) {
			int num=in.nextInt();
		   v.add(num);
		}
		
		int max=(int)v.get(0);
		for(int i=0;i<v.size();i++) {
			if((int)v.get(i)>max) {
				max=(int)v.get(i);
				
				
			}
		}
		System.out.println("max="+max);
	}

}
