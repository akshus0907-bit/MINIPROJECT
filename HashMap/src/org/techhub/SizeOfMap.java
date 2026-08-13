/*Q8. Find the Size of Map
Question
Create a Map containing employee IDs and names. Display the total number of employees.
Explanation
Use the size() method to find the number of key-value pairs.
Input
101 = Rahul
102 = Amit
103 = Priya
104 = Neha
Output
Total Employees = 4*/




package org.techhub;
import java.util.*;

public class SizeOfMap {

	public static void main(String[] args) {
		Scanner in=new Scanner(System.in);
		HashMap<Integer , String>map =new HashMap<>();
		
		System.out.println("enter number of key");
		int n=in.nextInt();
		
		for(int i=0;i<n;i++) {
			System.out.println("enter id and name");
			int id=in.nextInt();
			in.nextLine();
			String str=in.nextLine();
			
			map.put(id, str);
		}
		System.out.println("Total employee"+map.size());
		

	}

}
