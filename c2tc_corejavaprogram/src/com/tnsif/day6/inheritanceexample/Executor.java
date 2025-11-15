package com.tnsif.day6.inheritanceexample;

public class Executor {

	public static void main(String[] args) {
		Person p= new Person("Kaviyasri",19,"Neyveli");
		System.out.println(p);
		
		Student s = new Student("Kaviya",20,"Puducherry",101,"java");
        System.out.println(s);
        
        Teacher t = new Teacher("Ezhilarasi",21,"Villupuram",102,"HOD","am");
        System.out.println(t);

	}

}
