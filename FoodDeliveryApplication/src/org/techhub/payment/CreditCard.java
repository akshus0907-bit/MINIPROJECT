package org.techhub.payment;

public class CreditCard implements Payment {

	 public void makePayment(double amount) {
		 System.out.println("payment using creaditcard:"+amount);
	 }
}
