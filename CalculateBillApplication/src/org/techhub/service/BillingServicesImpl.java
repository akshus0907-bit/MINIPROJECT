package org.techhub.service;
import org.techhub.model.Orders;

public class BillingServicesImpl implements BillingServices{
	
	public void generateTotal(Orders o[]) {
		
		int total=0;
		for(int i=0;i<o.length;i++) {
			total=total+o[i].getAmount();		
	}
	int discount=0;
	if(total>10000) {
		discount= (total*10)/100;
	}
	int finalAmount =total - discount;
	
	System.out.println("total amount :"+total);
	System.out.println("Discount :"+discount);
	System.out.println("final amount:"+finalAmount);
}
}