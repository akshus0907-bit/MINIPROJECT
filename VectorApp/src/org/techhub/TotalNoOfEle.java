/*Q2. Write a Java program to store N elements in a Vector and print the total number of elements.
Description
Create Vector.
Take number of elements from user.
Store values.
Use size() method to find total elements.
Input
Enter number of elements:
4

Enter elements:
5
15
25
35
Output
Total elements in vector = 4*/

package org.techhub;
import java.util.*;

public class TotalNoOfEle {
	public static void main(String[]args) {
		Scanner in=new Scanner(System.in);
		
		Vector v=new Vector();
		System.out.println("enter number of element in vector");
		int n=in.nextInt();
		
		System.out.println("enter element in vector");
		for(int i=0;i<n;i++) {
			int nums=in.nextInt();
			v.add(nums);
		}
		System.out.println("output");
		System.out.println(v.size());
		
	}

}
