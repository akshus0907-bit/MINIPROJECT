package org.techhub.payment;

public class UPI implements Payment{
	
    public void makePayment(double amount) {
    	System.out.println("payment using UPI:"+amount);
    }

}
