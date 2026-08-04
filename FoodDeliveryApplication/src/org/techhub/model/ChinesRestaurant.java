package org.techhub.model;

public class ChinesRestaurant extends Restaurant{

	public ChinesRestaurant(String name ,String address) {
		super(name,address);
		
	}
	
	public void prepareFood() {
		System.out.println("preparing chinesss");
	}
	
	public void calculateDeliveryCharge() {
		System.out.println("delivery charge is 40$");
	}

}
