/*Q10. Write a Java program to check whether a Vector is empty or not.
Description
Create a Vector.
Check using isEmpty() method.
Print appropriate message.
Input
Enter number of elements:
0
Output
Vector is empty*/



package org.techhub;
import java.util.*;

public class VectorIsEmptyOrNot {
	public static void main(String[]args) {
		Scanner in=new Scanner(System.in);
		
		Vector v=new Vector();
		System.out.println("enter number of element");
		int n=in.nextInt();
		
		/*System.out.println("enter element in vector");*/
		for(int i=0;i<n;i++) {
			int num=in.nextInt();
			v.add(num);
		}
		
		if(v.isEmpty()) {
			System.out.println("vector is empty");
		}
		else {
			System.out.println("vector is not empty");
		}
		
		}

}
