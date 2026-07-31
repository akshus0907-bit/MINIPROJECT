/*Question 132: Write a Java program to search product by name using interface and array.
Asked In Practice Assignment
Create a POJO class Product with fields id, name, and price.
Create an interface SearchService with method search(Product p[], String name).
Return product details if found.

Input:
Enter product name: Laptop

Output:
Product Found : Laptop - 50000

lightbulb Take a Help*/



package org.techhub.model;

public class Product {
	
	private int id;
	private String name;
	private int price;
	
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public Product() {}
	
	public Product(int id,String name ,int price) {
		this.id=id;
		this.name=name;
		this.price=price;
	}

}
