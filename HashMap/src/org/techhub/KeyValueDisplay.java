/*Q10. Display Keys and Values Separately
Question
Create a Map of student IDs and names. Display all keys and values separately.
Explanation
Use keySet() to retrieve keys and values() to retrieve values.
Input
101 = Rahul
102 = Amit
103 = Priya
Output
Keys:
101
102
103

Values:
Rahul
Amit
Priya*/





package org.techhub;

import java.util.*;

public class KeyValueDisplay {

	public static void main(String[] args) {
		
		Scanner in=new Scanner(System.in);
		HashMap<Integer,String>map=new HashMap<>();
		System.out.println("enter number of key");
		
		int n=in.nextInt();
		for(int i=0;i<n;i++) {
			System.out.println("enter id and name");
			int id=in.nextInt();
			
			String name =in.nextLine();
			map.put(id,name);
		}
		
		for(Map.Entry<Integer,String >map=new Hashwhite);
		

	}

}
