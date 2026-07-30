/*Q17.Create Mobile class:
id
brand
quantity
Store mobiles in Vector and display mobiles with stock less than 10.
Description
Condition:
quantity < 10
Input
1 Samsung 15
2 Vivo 8
3 Oppo 5
4 Apple 20
Output
Low Stock Mobiles:

2 Vivo 8
3 Oppo 5*/



package org.techhub;

public class Mobile {
	private int id;
	private String brand;
	private int quantity;
	
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public Mobile() {}
	
	public Mobile(int id, String brand ,int quantity) {
		this.id=id;
		this.brand=brand;
		this.quantity=quantity;
	}

}
