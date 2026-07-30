/*Q20.Create Laptop class:
id
brand
price
Store laptops in Vector and display laptops of brand Dell.
Description
Logical condition:
brand.equals("Dell")
Input
1 Dell 55000
2 HP 60000
3 Dell 72000
4 Lenovo 50000
Output
Dell Laptops:

1 Dell 55000
3 Dell 72000
*/



package org.techhub;
import java.util.*;

public class LaptopApp {
	public static void main(String[]args) {
		Scanner in=new Scanner(System.in);
		Vector v=new Vector();
		
		
		System.out.println("enter  number of laptop");
		int n=in.nextInt();
		
		for(int i=0;i<n;i++) {
			System.out.println("enter id,brand ,price");
			int id=in.nextInt();
			String brand=in.next();
			int price=in.nextInt();
			
			Laptop l=new Laptop(id,brand ,price);
			v.add(l);
			
		}
		System.out.println("dell band laptop ");
		for(int i=0;i<v.size();i++) {
			Laptop l1=(Laptop)v.get(i);
			if(l1.getBrand().equals("dell")) {
				System.out.println(l1.getId()+"\t"+l1.getBrand()+"\t"+l1.getPrice());
			}
		}
	}

}
