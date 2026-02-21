package com.tapModel;

public class Menu {
private int menuId;
private int restaurantId;
private String itemName;
private int price;
private String category;
private String img;

public Menu() {
	super();
	// TODO Auto-generated constructor stub
}
public Menu(int menuId, int restaurantId, String itemName, int price, String category, String img) {
	super();
	this.menuId = menuId;
	this.restaurantId = restaurantId;
	this.itemName = itemName;
	this.price = price;
	this.category = category;
	this.img = img;
}
public int getMenuId() {
	return menuId;
}
public void setMenuId(int menuId) {
	this.menuId = menuId;
}
public int getRestaurantId() {
	return restaurantId;
}
public void setRestaurantId(int restaurantId) {
	this.restaurantId = restaurantId;
}
public String getItemName() {
	return itemName;
}
public void setItemName(String itemName) {
	this.itemName = itemName;
}
public int getPrice() {
	return price;
}
public void setPrice(int price) {
	this.price = price;
}
public String getCategory() {
	return category;
}
public void setCategory(String category) {
	this.category = category;
}
public String getImg() {
	return img;
}
public void setImg(String img) {
	this.img = img;
}
}
