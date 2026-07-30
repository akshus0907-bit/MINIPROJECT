/*Q20.Create Laptop class:
id
brand
price
Store laptops in Vector and display laptops of brand Dell.
Description
Logical condition:
brand.equals("Dell")
Input
1 Dell 55000
2 HP 60000
3 Dell 72000
4 Lenovo 50000
Output
Dell Laptops:

1 Dell 55000
3 Dell 72000*/

package org.techhub;

public class Laptop {
	private int id;
	private String brand;
	private int price;
	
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

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public Laptop() {}
	
	public Laptop(int id, String brand ,int price) {
		this.id=id;
		this.brand=brand;
		this.price=price;
	}

}
