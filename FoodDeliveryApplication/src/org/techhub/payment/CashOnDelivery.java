package org.techhub.payment;

public class CashOnDelivery implements Payment {

	public void makePayment(double amount) {
		System.out.println("payment on cash on delivery:"+amount);
	}

}
