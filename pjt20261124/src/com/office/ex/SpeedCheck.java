package com.office.ex;

import java.util.Scanner;

public class SpeedCheck {
	public static void main(String[] args) {
		
		int limitSpeed = 50;
		
		Scanner sc = new Scanner(System.in);
		System.out.println("현재 속도를 입력하세요.");
		
		int speed = sc.nextInt();
		
		if (speed > limitSpeed) {
			System.out.println("속도위반입니다.");
		}	else {
				
			}
		
		sc.close();
	}

}
