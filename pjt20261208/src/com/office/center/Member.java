package com.office.center;

public class Member {

	// 속성
	private String memId;
	private String memPw;
	private String memMail;
	private String memPhone;
	
	// 생성자
	public Member(String memId, String memPw, String memMail, String memPhone) {
		this.memId = memId;
		this.memPw = memPw;
		this.memMail = memMail;
		this.memPhone = memPhone;
	}
	
	// 기능
	public void printMemberInfo() {
		System.out.println("MemId: " + memId);
		System.out.println("MemPw: " + memPw);
		System.out.println("MemMail: " + memMail);
		System.out.println("MemPhone: " + memPhone);
	}

	// Getters & Setters
	public String getMemId() {
		return memId;
	}

	public void setMemId(String memId) {
		this.memId = memId;
	}

	public String getMemPw() {
		return memPw;
	}

	public void setMemPw(String memPw) {
		this.memPw = memPw;
	}

	public String getMemMail() {
		return memMail;
	}

	public void setMemMail(String memMail) {
		this.memMail = memMail;
	}

	public String getMemPhone() {
		return memPhone;
	}

	public void setMemPhone(String memPhone) {
		this.memPhone = memPhone;
	}
	
}






