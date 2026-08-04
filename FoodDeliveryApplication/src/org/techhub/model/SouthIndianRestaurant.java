package org.techhub.model;

public class SouthIndianRestaurant extends Restaurant{

	public SouthIndianRestaurant(String name,String address) {
		
		super(name,address);
	}
	public void prepareFood() {
		System.out.println("prepare dosa");
	}
	public void calculateDeliveryCharge() {
		System.out.println("delivery charge 60$");
	}
}
