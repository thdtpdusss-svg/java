package com.office.ex.member;

public class MemberService {
	
//	회원가입	
	public int sinup(MemberDto memberDto) {

		MemberDao memberDao = new MemberDao();
		int result = memberDao.insertNewMember(memberDto);
		
		return result;
		
	}
	
//	로그인
	public boolean signin(MemberDto memberLoginDto) {
		
		MemberDao memberDao = new MemberDao();
		boolean result = memberDao.selectMember(memberLoginDto);
		
		return result;
		
	}

}
