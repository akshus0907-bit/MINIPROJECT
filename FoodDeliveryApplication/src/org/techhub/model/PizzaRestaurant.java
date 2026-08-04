package org.techhub.model;

public class PizzaRestaurant extends Restaurant {

	public PizzaRestaurant(String name,String address) {
		
		super(name,address);
	}
	
	public void prepareFood() {
		System.out.println("prepare pizza");
	}
	public void calculateDeliveryCharge() {
		System.out.println("delivery charger=300$");
	}

}
