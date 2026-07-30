/*Q3. Write a Java program to search a given number in a Vector.
Description
Store integer values in Vector.
Accept a number to search.
Check using loop or contains() method.
Print found or not found.
Input
Enter number of elements:
5

Enter elements:
10
22
35
48
50

Enter number to search:
35
Output
Element found in vector*/

package org.techhub;

import java.util.*;
public class SearchNum {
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
	
		System.out.println("enter number to search");
		int searchNo=in.nextInt();
		boolean flag=false;
		for(int j=0;j<v.size();j++) {
			if(searchNo==(int)v.get(j)) {
				System.out.println("element found");
				flag=true;
				break;
				
			}
			}
			if(flag==false) {
				System.out.println("element not found");
			}
		}
		
	}


