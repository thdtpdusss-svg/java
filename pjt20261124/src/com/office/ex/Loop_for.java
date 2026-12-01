package com.office.ex;

public class Loop_for {
	public static void main(String[] args) {
		
		/*
		 * 제어문 -> 반복문 -> for문 : 횟수에 의한 반복 실행
		 * 제어문 -> 반복문 -> while문 : 조건에 의한 반복 실행
		 */
		
		/*
		 * for문 문법구조
		 * for (초기값; 조건식; 단계) {
		 * 반복 실행문
		 * }
		 * 1~10까지의 정수를 출력하자
		 */
		/*
		for (int i = 1; i <= 10; i++) {
			System.out.println("i:"+ i);
		}
		
//		사용자가 원하는 구구단을 출력하자
		int userData = 7;
		for (int i = 1; i < 10; i++) {
			System.out.printf("%d * %d = %d\n", userData, i, (userData * i) );
		}
		
//		중첩 for문
		for (int i = 2; i < 10; i++) {
			for (int j = 1; j<10; j++) {
				System.out.printf("%d * %d = %d\n", i, j, (i*j));
			}
		}
		*/
//		구구단 가로로 출력
		for (int i = 1; i < 10; i++) {
			for (int j = 2; j<10; j++) {
				System.out.printf("%d * %d = %d\t", j, i, (i*j));
			}
			System.out.println();
		}
	}

}
