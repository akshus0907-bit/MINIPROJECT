package org.techhub.model;

public abstract class Restaurant {
	private String restaurantName;
	private String  address;

	public Restaurant(String resturantName, String address) {
		this.restaurantName=resturantName;
		this.address=address;
	}
	

    public void displayRestaurant() {
        System.out.println("Restaurant Name : " + restaurantName);
        System.out.println("Address : " + address);
    }
	public abstract void prepareFood();
	
	public abstract void calculateDeliveryCharge();
	
	public final void companyLogo(){
		System.out.println("Food express");
			
	}

}
