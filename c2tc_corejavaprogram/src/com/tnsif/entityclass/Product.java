package com.tnsif.entityclass;

public class Product {
	
	    private int productId;
	    private String productName;
	    private double price;

	    @Override
	 
	    public String toString() {
	        return "Product [ID=" + productId + ", Name=" + productName + ", Price=" + price + "]";
	    }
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
	    public double getPrice() {
	        return price;
	    }
	    public void setPrice(double price) {
	        this.price = price;
	    }

	

}
