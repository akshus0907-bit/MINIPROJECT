/*Q13.Create Product class:
productId
productName
price
Store products in Vector and display products with price less than 500.
Description
Check condition:
price < 500
Input
P1 Mouse 450
P2 Keyboard 700
P3 PenDrive 350
P4 Monitor 9000
Output
Products below 500:

P1 Mouse 450
P3 PenDrive 350*/


package org.techhub;

public class Product {
	private int productId;
	private String productName;
	private int price;
	
	public int getProductId() {
		return productId;
	}

	public void setProductId(int productId) {
		this.productId = productId;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public Product() {}
	
	public Product(int productId,String productName,int price){
		this.productId=productId;
		this.productName=productName;
		this.price=price;
	}

}
