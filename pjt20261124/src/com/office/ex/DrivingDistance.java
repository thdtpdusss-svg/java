package com.office.ex;

import java.util.Scanner;

public class DrivingDistance {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("속도를 입력하세요.");
		float speed = sc.nextFloat();
		
		System.out.println("시간을 입력하세요.");
		float time = sc.nextFloat();
		float distance = speed * time;
		
		System.out.println(distance);
		
		sc.close();
		
	}

}
