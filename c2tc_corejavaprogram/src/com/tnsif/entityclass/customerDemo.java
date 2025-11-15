package com.tnsif.entityclass;

public class customerDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		customer c1= new customer();
		c1.setId(101);
		c1.setCname("Raja");
		c1.setCity("villupuram");
		System.out.println(c1);
		
		customer c2= new customer();
		c2.setId(102);
		c2.setCname("priya");
		c2.setCity("puducherry");
		
		System.out.println(c2);
 
	}

}
