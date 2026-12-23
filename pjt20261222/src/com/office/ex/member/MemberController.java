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
			case 1 : //회원가입-SIGN UP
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

			case 2 : // 로그인-SIGN IN
				System.out.println("Input member ID!!");
				memId = scanner.next();

				System.out.println("Input member PW!!");
				memPw = scanner.next();

				MemberDto memberLoginDto = new MemberDto(memId, memPw);
				MemberService memberLoginService = new MemberService();

				boolean loginFlag = memberLoginService.signin(memberLoginDto);

				if (loginFlag == true) {
					System.out.println("SIGN IN SUCCESS!!");

					// 로그인 후 메뉴 추가
					boolean loginMenuFlag = true;

					while(loginMenuFlag) {
						System.out.println("1.MODIFY");	//정보수정
						System.out.println("2.DELETE");	//회원탈퇴
						System.out.println("3.MEMO");	//메모관리
						System.out.println("99.LOGOUT");//로그아웃
						
						int loginMenu = scanner.nextInt();
						
						switch (loginMenu) {
						case 1: //정보수정
							System.out.println("Input current Pw");
							String currentPw = scanner.next();
							
							if (memPw.equals(currentPw)) {
								System.out.println("Input new PW!");
								String newPw = scanner.next();
								
								System.out.println("Input new Phone!");
								String newPhone = scanner.next();
								
								System.out.println("Input new Mail!");
								String newMail = scanner.next();
								
								MemberDto modifyDto = new MemberDto(memId, newPw, newPhone, newMail);
								MemberService modifyService = new MemberService();
								int modifyResult = modifyService.modify(modifyDto);
							
							} else {
								System.out.println("비밀번호가 일치하지 않습니다.");
							}
							break;
							
						case 2: //회원탈퇴
							System.out.println("Input current Pw");
							String deletePw = scanner.next();
							
							if (memPw.equals(deletePw)) {
								MemberDto deleteDto = new MemberDto(memId, deletePw);
								
								MemberService deleteService = new MemberService();
								int deleteResult = deleteService.delete(deleteDto);
								
								if (deleteResult > 0) {
									System.out.println("DELETE SUCCESS!");
									loginMenuFlag = false;
								} else {
									System.out.println("DELETE FAIL");
								}
							}
							
							break;	
							
						case 3: //메모관리
							System.out.println("메모 관리");
							
							break;
							
						case 99: //로그아웃
							System.out.println("LOGOUT!!");
							loginMenuFlag = false;
							
							break;
						}
					}
				} else {
					System.out.println("SIGN IN FAIL!!");
				}

				break;

			case 99 : // 프로그램 종료-SHUTDOWN
				System.out.println("Good bye~");
				systemFlag = false;

				break;

			}
		}

		scanner.close();

	}

}
