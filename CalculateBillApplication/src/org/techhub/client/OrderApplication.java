package org.techhub.client;

import java.util.*;
import org.techhub.model.Orders;
import org.techhub.service.*;

public class OrderApplication {
	public static void main(String[]args) {
		Scanner in=new Scanner(System.in);
		
		System.out.println("enter number of orders:");
		int n=in.nextInt();
		
		Orders o[]=new Orders[n];
		for(int i=0;i<n;i++) {
			o[i]=new  Orders();
			
			System.out.println("enter order id");
			o[i].setOrderId(in.nextInt());
			
			System.out.println("enter amount");
			o[i].setAmount(in.nextInt());
			
		}
		BillingServices bs = new BillingServicesImpl();
		bs.generateTotal(o);
		
	}
	
	

}
