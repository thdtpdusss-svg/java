package com.office.center;

import java.util.ArrayList;

public class CenterDB {

	private ArrayList<Member> members = new ArrayList<Member>();

	// 신규 회원 가입 메서드
	public void addNewMember(Member member) {
		this.members.add(member);
		
		for (int i = 0; i < members.size(); i++) {
			System.out.println(members.get(i).getMemId());
			System.out.println(members.get(i).getMemPw());
			System.out.println(members.get(i).getMemMail());
			System.out.println(members.get(i).getMemPhone());
		}
		
	}
	
	// 회원 정보 조회 메서드
	public void searchMember(Member member) {
		
		for (int i = 0; i < members.size(); i++) {
			
			if (
			members.get(i).getMemId().equals(member.getMemId())
			&&
			members.get(i).getMemPw().equals(member.getMemPw())
				) {
				System.out.println("회원 찾았다!!");
				
				System.out.println(members.get(i).getMemMail());
				System.out.println(members.get(i).getMemPhone());
				
			} else {
				System.out.println("회원 못찾았다!!");
			}
			
		}
		
	}

	
	/*
	public static void main(String[] args) {
		
		ArrayList<String> list = new ArrayList<String>();
		// 추가
		list.add("hello");
		list.add("good");
		// ["hello", "good"]
		list.add("morning");
		// ["hello", "good", "morning"]
		
		for (int i = 0; i < list.size(); i++) {
			System.out.println(list.get(i));
		}
		
		list.add("afternoon");
		// ["hello", "good", "morning", "afternoon"]
		for (int i = 0; i < list.size(); i++) {
			System.out.println(list.get(i));
		}
		
		// 삭제
		list.remove(1);
		// ["hello", "morning", "afternoon"]
		
		list.remove(2);
		// ["hello", "morning"]
		
		list.remove(list.size() - 1);  // 마지막 아이템 삭제
		// ["hello"]
		
	}
	*/
		
	
}
