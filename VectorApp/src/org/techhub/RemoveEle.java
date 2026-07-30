/*Q4. Write a Java program to remove a specific element from a Vector.
Description
Store elements in Vector.
Take element to remove.
Use remove() method.
Display updated Vector.
Input
Enter elements:
10
20
30
40

Enter element to remove:
30
Output
Updated Vector:
10
20
40*/


package org.techhub;
import java.util.*;

public class RemoveEle {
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
		 System.out.println("enter elemnt to remove");
		 int removeele=in.nextInt();
		
		 
		 for(int j=0;j<v.size();j++) {
			 if(removeele==(int)v.get(j)) {
				 v.remove(j); 
			 }
		 }
		 
		 System.out.println("updated vector");
		 for(int i=0;i<v.size();i++) {
			 System.out.println(v.get(i));
		 }
	}
	

}
