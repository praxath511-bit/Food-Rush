package com.tapModel;

public class OrderItem {

	private int oderItemId;
	private int orerId;
	private int menuId;
	private int quantity;
	private int totalPrice;
	public OrderItem(int oderItemId, int orerId, int menuId, int quantity, int totalPrice) {
		super();
		this.oderItemId = oderItemId;
		this.orerId = orerId;
		this.menuId = menuId;
		this.quantity = quantity;
		this.totalPrice = totalPrice;
	}
	
	public OrderItem() {
		super();
		// TODO Auto-generated constructor stub
	}

	public int getOderItemId() {
		return oderItemId;
	}
	public void setOderItemId(int oderItemId) {
		this.oderItemId = oderItemId;
	}
	public int getOrerId() {
		return orerId;
	}
	public void setOrerId(int orerId) {
		this.orerId = orerId;
	}
	public int getMenuId() {
		return menuId;
	}
	public void setMenuId(int menuId) {
		this.menuId = menuId;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public int getTotalPrice() {
		return totalPrice;
	}
	public void setTotalPrice(int totalPrice) {
		this.totalPrice = totalPrice;
	}
	@Override
	public String toString() {
		return "OderItem [oderItemId=" + oderItemId + ", orerId=" + orerId + ", menuId=" + menuId + ", quantity="
				+ quantity + ", totalPrice=" + totalPrice + "]";
	}

	
}
