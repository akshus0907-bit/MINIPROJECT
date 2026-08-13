/*Q7. Check Key Existence
Question
Create a Map of country and capital names. Check whether a particular country exists in the Map.
Explanation
Use containsKey() to check whether the given country is available.
Input
India = Delhi
Japan = Tokyo
France = Paris

Search: India
Output
India is present in the Map.*/

package org.techhub;
import java.util.*;


public class CheckKeyExistence {

	public static void main(String[] args) {
		Scanner in=new Scanner(System.in);
		
		HashMap<String ,String>map=new HashMap<>();
		
		System.out.println("enter number of county");
		int n=in.nextInt();
		
		for(int i=0;i<n;i++) {
		
		System.out.println("enter country name and capital name");
		String str1=in.nextLine();
		String str2=in.nextLine();
		
		map.put(str1, str2);
		}
		
		
		System.out.println("enter country name ");
		String name=in.next();
		if(map.containsKey(name)) {
			System.out.println(name+" is present in map");
			}
		
		else {
			System.out.println(name+" not present in map");
			
		}
		
		

	}

}
