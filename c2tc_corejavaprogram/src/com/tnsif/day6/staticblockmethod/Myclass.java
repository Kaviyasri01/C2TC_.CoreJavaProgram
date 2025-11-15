package com.tnsif.day6.staticblockmethod;

public class Myclass {
	private int section;
	private static int regNo;
	
	
	static
	{
		System.out.println("-----------Within Static Block---------");
		
		regNo=1000;
	}
	
	Myclass(){
		
		System.out.println("within the default constructor");
		
		regNo++;
		section++;
	}

	@Override
	public String toString() {
		return "Myclass [section=" + section + "regNo=" + regNo +" ]";
	}
	
	static void display() 
	{
	//	System.out.println("Section : "+section); //can't access non static members	
		System.out.println("Serial No. "+regNo); 
	}

}
