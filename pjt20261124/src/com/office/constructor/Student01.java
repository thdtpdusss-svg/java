package com.office.constructor;

public class Student01 {
	
//	속성
	public String name;
	public int grade;
	private int age;
	private String major;
	
//	생성자
	public Student01(String name,int grade, int age,String major){
		this.name = name;
		this.grade = grade;
		this.age = age;
		this.major = major;
	}
	
	public Student01(String name,int grade, int age){
		this.name = name;
		this.grade = grade;
		this.age = age;
	}
	
//	기능
	public void printInfo() {
		System.out.println("Name:" + name);
		System.out.println("Grade:" + grade);
		System.out.println("Age:" + age);
		System.out.println("Major:" + major);
		
	}
	
//	Getter method 
//	age라는 속성의 값을 외부에서 조회하는 메서드: 
//	get + 속성명, 속성명의 첫 글자는 대문자로 변경
	public int getAge() {
		return age;
	}
	
	public String getMajor() {
		return major;
	}
	
//	Setter method 
//	age라는 속성의 값을 외부에서 설정하는 메서드
//	set + 속성명, 속성명의 첫 글자는 대문자로 변경
	public void setAge(int age, String key) {
		if (key.equals("1234"))
		this.age = age;
	} else {
		System.out.println("권한 문제로 접근할 수 없음");
	}
	

}
