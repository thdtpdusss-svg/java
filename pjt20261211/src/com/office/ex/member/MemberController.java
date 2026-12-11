package com.office.ex.member;

import java.util.Scanner;

public class MemberController {
	
	public void execute() {
		
		Scanner scanner = new Scanner(System.in);
		boolean systemFlag = true;
		
		String memId = null;
		String memPw = null;
		String memName = null;
		String memPhone = null;
		
		while (systemFlag) {
			System.out.println("1.sign-up    2.sign-in    99.shutdowm");
		int selectedMenuNumber = scanner.nextInt();
		
		switch (selectedMenuNumber) {
		case 1: //회원가입
			
			System.out.println("Input new member ID");
			memId = scanner.next();
			
			System.out.println("Input new member PW");
			memPw = scanner.next();
			
			System.out.println("Input new member NAME");
			memName = scanner.next();
			
			System.out.println("Input new member PHONE");
			memPhone = scanner.next();
			break;
			
		case 2: // 로그인
			
			break;
			
		case 99: //종료
			systemFlag = false;
			System.out.println("Good bye~");

			break;
		}
		}
		
		scanner.close();
		
	}

}
