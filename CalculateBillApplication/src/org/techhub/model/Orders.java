package org.techhub.model;

public class Orders {
	private int orderId;
	private int amount;

	
	public int getOrderId() {
		return orderId;
	}

	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}

	public int getAmount() {
		return amount;
	}

	public void setAmount(int amount) {
		this.amount = amount;
	}

	public Orders() {}
	 
	
	public Orders(int orderId, int amount) {
		this.orderId=orderId;
		this.amount=amount;
	}
}
	
