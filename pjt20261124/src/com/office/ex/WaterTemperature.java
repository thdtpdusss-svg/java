package com.office.ex;

import java.util.Scanner;

public class WaterTemperature {
	
	public static void main(String[] args) {
		
		int temperature = 20;
		float decrease = 0.7f;
		
		Scanner sc = new Scanner(System.in);
		System.out.println("수심을 입력하세요.");
		
		int depth = sc.nextInt();
		float count = depth / 10.0f;
		float down = count * decrease;
		float result = temperature - down;
		

		System.out.println(result);
		
		sc.close();
		

		
	}

}
