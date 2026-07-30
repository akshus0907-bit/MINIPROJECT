/*Q9. Write a Java program to copy all elements from one Vector into another Vector.
Description
Create two Vectors.
Store elements in first Vector.
Copy using addAll() method.
Display second Vector.
Input
Enter elements:
5
10
15
20
Output
Second Vector elements:
5
10
15
20*/




package org.techhub;
import java.util.*;

public class CopyVector {
	public static void main(String[]args) {
		Scanner in=new Scanner(System.in);
		Vector v=new Vector();
		
		System.out.println("enter number of element in vector");
		int n=in.nextInt();
		
		System.out.println("enter elemetn in vector");
		for(int i=0;i<n;i++) {
			int num=in.nextInt();
			v.add(num);
		}
		Vector v1=new Vector();
		
		
		v1.addAll(v);
		System.out.println("second vector element");
			for(int i=0;i<v1.size();i++) {
				System.out.println(v1.get(i));
		}
	}
}
