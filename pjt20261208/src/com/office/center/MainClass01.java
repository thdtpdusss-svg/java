package com.office.center;

import java.util.Scanner;

public class MainClass01 {
	
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("1.회원등록    2.회원조회    99.시스템종료");
		int selectedMenuNum = scanner.nextInt();
		
		String memId;
		String memPw;
		
		switch (selectedMenuNum) {
		case 1 :
//			회원등록
			System.out.println("Input new member ID");
			memId = scanner.next();
			
			System.out.println("Input new member PW");
			memPw = scanner.next();
			
			System.out.println("Input new member MAIL");
			String memMail = scanner.next();
			
			System.out.println("Input new member PHONE");
			String memPHONE = scanner.next();
			
		}
		
		scanner.close();
		
	}

}
