package com.office.ex.member;

public class MemberDto {
	
	private String memId;
	private String memPw;
	private String memPhone;
	private String memMail;
	
	
	public MemberDto(String memId, String memPw, String memPhone, String memMail) {
		this.memId = memId;
		this.memPw = memPw;
		this.memPhone = memPhone;
		this.memMail = memMail;
	}
	
	public MemberDto(String memId, String memPw) {
		this.memId = memId;
		this.memPw = memPw;
	}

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

	public String getMemPhone() {
		return memPhone;
	}

	public void setMemPhone(String memPhone) {
		this.memPhone = memPhone;
	}

	public String getMemMail() {
		return memMail;
	}

	public void setMemMail(String memMail) {
		this.memMail = memMail;
	}
	
	
	

}
