package com.tnsif.constructorAssignment;

import com.tnsif.constructorexample.Student;

public class CustomerDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Customer c1= new Customer();
		Customer c2= new Customer();
		
		c1.setSid(101);
		c1.setSname("Ezhilarasi");
		c1.setScity("cuddalore");
		
		
		
		System.out.println(c1);
		System.out.println(c2);
		Customer c3= new Customer(105,"keertheghaa","Villupuram"); // invoke parameterized constructor
		System.out.println(c3);
		


	}

}
