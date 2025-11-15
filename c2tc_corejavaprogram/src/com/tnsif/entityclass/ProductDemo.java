package com.tnsif.entityclass;

public class ProductDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Product p1 = new Product();
        p1.setProductId(201);
        p1.setProductName("Laptop");
        p1.setPrice(55000);

        
        Product p2 = new Product();
        p2.setProductId(202);
        p2.setProductName("Smartphone");
        p2.setPrice(25000);

  
        Product p3 = new Product();
        p3.setProductId(203);
        p3.setProductName("Headphones");
        p3.setPrice(3000);

        
        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);



	}

}
