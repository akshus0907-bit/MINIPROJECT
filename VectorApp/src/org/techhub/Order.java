/*Q19.Create Order class:
orderId
customerName
amount
Store orders in Vector and find highest order amount.
Description
Logic:
if(amount > max)
max = amount;
Input
1 Ram 2500
2 Sita 4200
3 Mohan 3100
Output
Highest Order Amount = 4200*/


package org.techhub;

public class Order {
	
	private int orderId;
	private String customerName;
	private int amount;
	
	public int getOrderId() {
		return orderId;
	}

	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public int getAmount() {
		return amount;
	}

	public void setAmount(int amount) {
		this.amount = amount;
	}

	public Order() {}
	
	public Order(int orderId,String customerName,int amount) {
		this.orderId=orderId;
		this.customerName=customerName;
		this.amount=amount;
	}

}
