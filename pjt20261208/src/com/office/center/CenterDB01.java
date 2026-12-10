package com.office.center;

import java.util.ArrayList;

public class CenterDB01 {
	
	private ArrayList<Member> members = new ArrayList<Member>();
	
//	신규 회원 가입 메서드
	public void addNewMember(Member member) {
		this.members.add(member);
		
		for (int i = 0; i < members.size(); i++) {
			System.out.println(members.get(i).getMemId());
			System.out.println(members.get(i).getMemPw());
			System.out.println(members.get(i).getMemMail());
			System.out.println(members.get(i).getMemPhone());
		}
	}
		
//		회원 정보 조회 메서드
	public void searchMember(Member member) {
		
		for (int i = 0; i < members.size(); i++) {
			
			if(
			members.get(i).getMemId().equals(member.getMemId())
			&&
			members.get(i).getMemPw().equals(member.getMemPw())
			) {
				System.out.println("회원입니다.");
				
				System.out.println(members.get(i).getMemMail());
				System.out.println(members.get(i).getMemPhone());
				
			} else {
				System.out.println("회원이 아닙니다.");
			}
		}
		
	}
}
