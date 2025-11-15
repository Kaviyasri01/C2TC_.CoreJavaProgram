package com.tnsif.entityclass;

public class StudentDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student s1 = new Student();
        s1.setRollNo(1);
        s1.setName("Sushmitha");
        s1.setDepartment("Computer Science");

        
        Student s2 = new Student();
        s2.setRollNo(2);
        s2.setName("Kaviyasri");
        s2.setDepartment("Electronics");

        
        Student s3 = new Student();
        s3.setRollNo(3);
        s3.setName("Ramya");
        s3.setDepartment("IT");

      
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
    


	}

}
