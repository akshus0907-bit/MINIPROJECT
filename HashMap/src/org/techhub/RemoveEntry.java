/*Q9. Remove an Entry
Question
Create a Map containing product IDs and product names. Remove a product based on its ID.
Explanation
Use the remove() method with the required key.
Input
101 = Laptop
102 = Mouse
103 = Keyboard

Remove: 102
Output
101 = Laptop
103 = Keyboard*/

package org.techhub;

import java.util.*;

public class RemoveEntry {

	public static void main(String[] args) {
		
		Scanner in=new Scanner(System.in);
		
		HashMap<Integer , String>map= new HashMap<>();
		System.out.println("enter number of key");
		int n=in.nextInt();
		
		for(int i=0;i<n;i++) {
			
		System.out.println("Enter id and product name");
		
		int id=in.nextInt();
		String str=in.next();
		
		map.put(id,str);
		
	}
		System.out.println("enter id for remove");
		
		int removeId=in.nextInt();
		map.remove(removeId);
		
		for(Map.Entry<Integer, String>entry:map.entrySet()) {
			
				
				
				System.out.println("After removing id"+entry.getKey()+"="+entry.getValue());		
				}
			
		}
			
		}
		
		
		
		


