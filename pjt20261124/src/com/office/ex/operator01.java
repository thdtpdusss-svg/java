package com.office.ex;

public class operator01 {
	
	public static void main(String[] args) {
		/*
		 * java연산자 종류
		 * 산술 연산자 : +, -, *, /, %, ++, --
		 * 할당 연산자 : =, +=, -=, *=, /=, %=
		 * 비교 연산자 : ==, !=, >, <, >=, <= ->결과값은 boolean(true or false)
		 * 논리 연산자 : &&, ||, !
		 * 삼항 연산자 : (조건식 연산자) 조건식 ? true이면 실행 : false이면 실행
		 */
		
		/*
		 * 1. 산술 연산자
		 * 1-1. 덧셈 연산자(+)
		 */
		int n1 = 10;
		int n2 = 20;
		System.out.println("n1 + n2 =" + (n1 + n2));
		
//		1-2. 뺄셈 연산자(-)
		System.out.println("n1 - n2 =" + (n1 - n2));
		
//		1-3 곱셈 연산자(*)
		System.out.println("n1 * n2 =" + (n1 * n2));
		
//		1-4 나눗셈 연산자(/)
		System.out.println("n1 / n2 =" + ((double)n1 / n2));
		
// 		1-5. 나머지 연산자(%)
		System.out.println("n1 % n2 = " + (n1 % n2));
		
		
		}

}
