package com.office.ex.member;

import java.util.Scanner;

public class MemberService {
	
	public void execute() {
		
		Scanner scanner = new Scanner(System.in);
		boolean loginFlag = true;
		
		String memId = null;
		String memPw = null;
		String memMail = null;
		String memPhone = null;
		
		System.out.println("회원관리 기능");
		
		if (loginFlag) {
			System.out.println("1.로그아웃");
			System.out.println("2.정보수정");
			System.out.println("3.회원탈퇴");
			System.out.println("4.메모관리");
			
		} else {
			System.out.println("1.회원가입");
			System.out.println("2.로그인");
		}
		
	}
	
	

}
