package com.office.ex.member;

import java.util.Scanner;

public class MemberController {
	
	public void execute() {
		
		Scanner scanner = new Scanner(System.in);
		boolean systemFlag= true;
		
		String memId = null;
		String memPw = null;
		String memMail = null;
		String memPhone = null;
		
		MemberService memberService = new MemberService();
		MemberDao memberDao = new MemberDao();
		
		while(systemFlag) {
		System.out.println("1.sign-up    2.sign-in    99.shutdown");
		int selectedMenuNumber = scanner.nextInt();

		switch(selectedMenuNumber) {
		case 1 : //회원가입
			
			System.out.println("Input new member ID");
			memId = scanner.next();
			
			System.out.println("Input new member PW");
			memPw = scanner.next();
			
			System.out.println("Input new member Mail");
			memMail = scanner.next();
			
			System.out.println("Input new member Phone");
			memPhone = scanner.next();
			
			MemberDto memberDto = new MemberDto(memId, memPw, memMail, memPhone);
			int resultForSignup = memberService.signup(memberDto, memberDao);
			
			if(resultForSignup > 0) {  //MMI: controller <-> service
				System.out.println("SIGNUP SUCCESS");
			} else {
				System.out.println("SIGNUP FAIL");
			}
			
			break;
			
		case 2 : //로그인
			
			System.out.println("Input member ID");
			memId = scanner.next();
			
			System.out.println("Input member PW");
			memPw = scanner.next();
			
			MemberDto memberDto2 = new MemberDto(memId, memPw, null, null);
			
			int resultForSignIn = memberService.signup(memberDto2, memberDao);
			
			if(resultForSingnIn > 0) {
				System.out.println("SIGNIN SUCCESS");
			} else {
				System.out.println("SIGNIN FAIL");
			}
			
			break;
			
		case 99 : //종료
			systemFlag = flase;
			break;
			
			}
		}
		
		scanner.close();
		
	}

}
