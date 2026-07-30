/*Q19.Create Order class:
orderId
customerName
amount
Store orders in Vector and find highest order amount.
Description
Logic:
if(amount > max)
max = amount;
Input
1 Ram 2500
2 Sita 4200
3 Mohan 3100
Output
Highest Order Amount = 4200*/



package org.techhub;
import java.util.*;

public class OrderApp {
	public static void main(String[]args) {
		Scanner in=new Scanner(System.in);
		
		Vector v=new Vector();
		System.out.println("enter number of order");
		int n=in.nextInt();
		
		for(int i=0;i<n;i++) {
			System.out.println("enter orderId,customerName,amount");
			int orderId=in.nextInt();
			String customerName=in.next();
			int amount =in.nextInt();
			
			Order o=new Order(orderId ,customerName,amount);
			v.add(o);
		}
		System.out.println("highest order amount");
		int max = ((Order)v.get(0)).getAmount();
		for(int i=0;i<v.size();i++) {
			Order o2=(Order)v.get(i);
			
			if(o2.getAmount()>max) {
				max=o2.getAmount();
				
				
			}
			}
		System.out.println(max);
		
		
	}

}
