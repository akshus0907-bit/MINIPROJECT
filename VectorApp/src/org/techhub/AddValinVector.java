/*Q7. Write a Java program to update an element at a specific position in a Vector.
Description
Store elements in Vector.
Ask user for position.
Accept new value.
Update using set(index,value) method.
Display updated Vector.
Input
Enter elements:
10
20
30
40

Enter position to update:
2

Enter new value:
99
Output
Updated Vector:
10
20
99
40*/

package org.techhub;
import java.util.*;

public class AddValinVector {
	public static void main(String[]args) {
		Scanner in=new Scanner(System.in);
		Vector v=new Vector();
		System.out.println("enter number of elemetn");
		int n=in.nextInt();
		
		System.out.println("enter element in vector");
		for(int i=0;i<n;i++) {
			int num=in.nextInt();
			v.add(num);
		}
		System.out.println("enter index to insert the value");
		int index=in.nextInt();
		
		System.out.println("enter value ");
		int value=in.nextInt();
		
		System.out.println(v.set(index, value));
		System.out.println("updated vector");
		
		for(int i=0;i<v.size();i++) {
			System.out.println((int)v.get(i));
				
				
			}
		}
		
		
	}
	


