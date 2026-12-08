package com.office.ex;

public class ArrayClass {
	public static void main(String[] args) {
		
//		int num = 10;
		
		/*여러개의 데이터를 묶음으로 관리하는 것을 컨테이너 자료형이라고 한다.
		 * 학급학생명단, 플레이리스트, 상품가격표 등.
		 * 컨테이너 자료형 : Array, ArrayList, Vector, 
		 * 
		 * Array(배열)
		 * 배열 선언 방법
		 */
//		1. 10, 20, 30, 40, 50
		
		int[] nums1 = {10,20,30,40,50};
		
//		2. 
		int[] nums2 = new int[5];
		nums2[0] = 10;
		nums2[1] = 20;
		nums2[2] = 30;
		nums2[3] = 40;
		nums2[4] = 50;
		
//		3.
		int[] num3 = new int[] {10,20,30,40,50};
		
//		인덱스를 이용한 데이터 조회 및 수정
		System.out.println(num3[0]);
		
		num3[0] = 100;
		System.out.println(num3[0]);
		
//		배열의 전체 데이터 조회
		String[] strs = {"A","B","C","D","E","F"};
		for(int i = 0; i < strs.length; i++) {
			System.out.println(i + strs[i]);			
		}
		
//		for ~ each
		for (String str : strs) {
			System.out.println(str);
		}

		int[] ns = new int[3];
		System.out.println(ns);
		
		int n = 10;
		System.out.println(n);
		
//		배열만 만들고 초기화하지 않으면 어떻게 될까??
		int[] classes = new int[5];
		for (int i = 0; i < classes.length; i++) {
			System.out.println(classes[i]);
		}
		
//		배열 복사
		int number1 = 10;
		int number2 = number1;
		
		System.out.println(number1);
		System.out.println(number2);
		
		int[] numbers1 = {10,20,30};
		int[] numbers2 = numbers1;
		
		for (int i = 0; i < numbers1.length; i++) {
			System.out.println(numbers1[i]);
		}
		
		/*
		 * 데이터 & 메모리, 변수
		 * 연산자
		 * 제어문(조건문, 반복문)
		 * 배열
		 * 
		 * java 핵심 
		 * 클래스, 인터페이스, 추상클래스
		 */
	}
}
