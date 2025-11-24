package com.model;

import java.util.Objects;

public class Order {
	private int order_id;
	private String customer_name;
	private String product_name;
	private int quantity;
	
	public Order(int order_id, String customer_name, String product_name, int quantity) {
		super();
		this.order_id = order_id;
		this.customer_name = customer_name;
		this.product_name = product_name;
		this.quantity = quantity;
	}

	public int getOrder_id() {
		return order_id;
	}

	public void setOrder_id(int order_id) {
		this.order_id = order_id;
	}

	public String getCustomer_name() {
		return customer_name;
	}

	public void setCustomer_name(String customer_name) {
		this.customer_name = customer_name;
	}

	public String getProduct_name() {
		return product_name;
	}

	public void setProduct_name(String product_name) {
		this.product_name = product_name;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	@Override
	public int hashCode() {
		return Objects.hash(customer_name, order_id, product_name, quantity);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Order other = (Order) obj;
		return Objects.equals(customer_name, other.customer_name) && order_id == other.order_id
				&& Objects.equals(product_name, other.product_name) && quantity == other.quantity;
	}

	@Override
	public String toString() {
		return "Order [order_id=" + order_id + ", customer_name=" + customer_name + ", product_name=" + product_name
				+ ", quantity=" + quantity + "]";
	}
	
	
	

}
