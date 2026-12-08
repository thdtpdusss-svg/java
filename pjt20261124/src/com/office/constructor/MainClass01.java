package com.office.constructor;

public class MainClass01 {
	
	public static void main(String[] args) {
		
		Student01 student1 = new Student01("홍길동", 1, 20, "computer");
		Student01 student2 = new Student01("박찬호", 1, 20, "baseball");
		
		
		student1.printInfo();
		student2.printInfo();
		
		Student01 student3 = new Student01("박세리", 1, 20);
		student3.printInfo();
		

		System.out.println(student2.name);//o
		System.out.println(student2.grade);//o
//		System.out.println(student2.age);  //x
//		System.out.println(student2.major);//x
		
		System.out.println(student2.getAge());
		System.out.println(student2.getMajor());
		
		student2.setAge(21);
		System.out.println(student2.setAge());
	}

}
