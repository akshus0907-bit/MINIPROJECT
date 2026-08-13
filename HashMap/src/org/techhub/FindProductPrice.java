/*Q6. Find a Product Price
Question
Create a Map containing product names and prices. Accept a product name and display its price.
Explanation
Use get() to retrieve the value associated with the product key.
Input
Laptop = 55000
Mobile = 25000
Tablet = 18000

Search: Mobile
Output
Mobile Price = 25000
________________________________________
*/


package org.techhub;
import java.util.*;

public class FindProductPrice {

	public static void main(String[] args) {
		Scanner in=new Scanner(System.in);
		
		HashMap<String , Integer>map=new HashMap<>();
		
		System.out.println("enter number of products");
		int n=in.nextInt();
		
		for(int i=0;i<n;i++) {
			System.out.println("enter product name and price");
			String name=in.next();
			int price=in.nextInt();
			map.put(name, price);
			
		}
		
		System.out.println("enter product for search");
		String search = in.next();

		Integer price = map.get(search);

		if(price != null) {
		    System.out.println(search + " Price = " + price);
		} else {
		    System.out.println("Product not found");
		}
		/*for(Map.Entry<String, Integer>entry:map.entrySet()) {
			if(entry.getKey().equals(search)) {
				System.out.println(entry.getKey()+ " price "+entry.getValue());*/
			}
			
		
		
		

	}


