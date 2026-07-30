/*Q17.Create Mobile class:
id
brand
quantity
Store mobiles in Vector and display mobiles with stock less than 10.
Description
Condition:
quantity < 10
Input
1 Samsung 15
2 Vivo 8
3 Oppo 5
4 Apple 20
Output
Low Stock Mobiles:

2 Vivo 8
3 Oppo 5*/




package org.techhub;
import java.util.*;

public class MobileApp {
	
	public static void main(String[]args) {
		Scanner in=new Scanner (System.in);
		Vector v=new Vector();
		
		System.out.println("enter number of mobile");
		int n=in.nextInt();
		
		for(int i=0;i<n;i++) {
			System.out.println("enter id,brand and quantity");
			int id=in.nextInt();
			String brand =in.next();
			int quantity=in.nextInt();
			
			Mobile b=new Mobile(id,brand,quantity);
			v.add(b);
		}
		System.out.println("low stock mobile");
		for(int i=0;i<v.size();i++) {
			Mobile b2=(Mobile)v.get(i);
			if(b2.getQuantity()<10) {
				System.out.println(b2.getId()+"\t"+b2.getBrand()+"\t"+b2.getQuantity());	
				}
		}
		
		
	}

}
