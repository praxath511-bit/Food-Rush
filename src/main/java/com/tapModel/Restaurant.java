package com.tapModel;

public class Restaurant {

    private int restaurantId;
    private String restaurantName;
    private String discription;
    private String address;
    private String rating;
    private String ETD;
    private String img;

    public Restaurant() {
    }

    public Restaurant(int restaurantId, String restaurantName, String discription,
                      String address, String rating, String ETD, String img) {

        this.restaurantId = restaurantId;
        this.restaurantName = restaurantName;
        this.discription = discription;   // ✅ fixed
        this.address = address;
        this.rating = rating;
        this.ETD = ETD;
        this.img = img;
    }

    public int getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(int restaurantId) {
        this.restaurantId = restaurantId;
    }

    public String getRestaurantName() {
        return restaurantName;
    }

    public void setRestaurantName(String restaurantName) {
        this.restaurantName = restaurantName;
    }

    // ✅ Correct getter name for JSP
    public String getDiscription() {
        return discription;
    }

    public void setDiscription(String discription) {
        this.discription = discription;
    }

    // ✅ Correct getter name for JSP
    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getRating() {
        return rating;
    }

    public void setRating(String rating) {
        this.rating = rating;
    }

    public String getETD() {
        return ETD;
    }

    public void setETD(String ETD) {
        this.ETD = ETD;
    }

    public String getImg() {
        return img;
    }

    public void setImg(String img) {
        this.img = img;
    }
}
