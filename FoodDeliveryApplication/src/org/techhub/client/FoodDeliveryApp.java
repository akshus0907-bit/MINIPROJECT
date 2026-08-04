package org.techhub.client;

import org.techhub.model.*;
import org.techhub.payment.*;

public class FoodDeliveryApp {

	public static void main(String[] args) {

		Restaurant r;
		Payment p;

		// Pizza Restaurant
		r =  new PizzaRestaurant("Pizza Hut", "Jalgaon");

		r.companyLogo();          
		r.displayRestaurant();
		r.prepareFood();
		r.calculateDeliveryCharge();

		p = new UPI();
		p.makePayment(500);

		System.out.println("-------------------------");

		// Chinese Restaurant
		r = new ChinesRestaurant("China Town", "Pune");

		r.displayRestaurant();
		r.prepareFood();
		r.calculateDeliveryCharge();

		p = new CreditCard();
		p.makePayment(700);

		System.out.println("-------------------------");

		// South Indian Restaurant
		r = new SouthIndianRestaurant("Anna Hotel", "Nashik");

		r.displayRestaurant();
		r.prepareFood();
		r.calculateDeliveryCharge();

		p = new CashOnDelivery();
		p.makePayment(300);
	}
}