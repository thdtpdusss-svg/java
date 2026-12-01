package com.office.ex;

public class Operator03 {
	public static void main(String[] args) {
		/*
		 * 3.비교연산자 : 크다 작다 같다 같지않다 등을 연산하는 연산자입니다.
		 */				 
//	                     	>, >=, <, <=, ==, !=
				 
		int num1 = 10;
		int num2 = 20;
		
		System.out.println("num1 > num2:" + (num1 > num2));
		
//		문자열 비교
		String str1 = "Hello";
		String str2 = "Hello";
		System.out.println("str1 == str2 :" + (str1 == str2));
		
//		==
		System.out.println(str1.equals(str2));
//		!=
		System.out.println(!str1.equals(str2));

		}

}
