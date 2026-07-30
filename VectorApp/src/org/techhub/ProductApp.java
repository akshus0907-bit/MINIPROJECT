/*Q13.Create Product class:
productId
productName
price
Store products in Vector and display products with price less than 500.
Description
Check condition:
price < 500
Input
P1 Mouse 450
P2 Keyboard 700
P3 PenDrive 350
P4 Monitor 9000
Output
Products below 500:

P1 Mouse 450
P3 PenDrive 350*/



package org.techhub;
import java.util.*;

public class ProductApp {
	public static void main(String[]args) {
		Scanner in=new Scanner(System.in);
		
		Vector v=new Vector();
		System.out.println("enter number of element in vector");
		int n=in.nextInt();
		
		for(int i=0;i<n;i++) {
			System.out.println("enter productId ,productName,price");
			int productId=in.nextInt();
			String productName=in.nextLine();
			in.nextLine();
			int price=in.nextInt();
			
			Product p=new Product(productId ,productName,price);
			v.add(p);
			
		}
		System.out.println("product below 500");
		for(int i=0;i<v.size();i++) {
			Product p1=(Product)v.get(i);
			if(p1.getPrice()<500) {
				System.out.println(p1.getProductId()+"\t"+p1.getProductName()+"\t"+p1.getPrice());
			}
		}
	}

}
