package com.office.ex.member;

import java.util.Scanner;

public class MemberController {

	public void execute() {

		Scanner scanner = new Scanner(System.in);
		boolean systemFlag = true;

		while (systemFlag) {
			System.out.println("1. SIGN UP    2. SIGN IN    99. SHUTDOWN");
			
			int menu = scanner.nextInt();
			
			String memId;
			String memPw;

			switch (menu) {
			case 1 : //SIGN UP
				System.out.println("Input new member ID!!");
				memId = scanner.next();

				memPw = null;
				while (true) {
					System.out.println("Input new member PW!!");
					memPw = scanner.next();

					if (memPw.length() >= 4 && memPw.length() <= 12) {
						break;
					} else { 
						System.out.println("비밀번호는 4~12자리로 입력해주세요.");
					}
				}
				//System.out.println("Input new member PW!!");
				//String memPw = scanner.next();

				System.out.println("Input new member Phone!!");
				String memPhone = scanner.next();

				System.out.println("Input new member MAIL!!");
				String memMail = scanner.next();

				MemberDto memberDto = new MemberDto(memId, memPw, memPhone, memMail);
				MemberService memberService = new MemberService();
				int result = memberService.sinup(memberDto);

				if (result > 0) {
					System.out.println("NEW MEMBER INSERT SUCCESS!!");

				} else {
					System.out.println("NEW MEMBER INSERT FAIL!!");

				}
				break;
				
			case 2 : //SIGN IN
				System.out.println("Input member ID!!");
				memId = scanner.next();
				
				System.out.println("Input member PW!!");
				memPw = scanner.next();
				
				MemberDto memberLoginDto = new MemberDto(memId, memPw);
				MemberService memberLoginService = new MemberService();
				
			    boolean loginFlag = memberLoginService.signin(memberLoginDto);

			    if (loginFlag == true) {
			        System.out.println("SIGN IN SUCCESS!!");
			    } else {
			        System.out.println("SIGN IN FAIL!!");
			    }
				
				break;
				
			case 99 : //SHUTDOWN
				System.out.println("Good bye~");
				systemFlag = false;
				
				break;
				
			}
		}

		scanner.close();

	}

}
