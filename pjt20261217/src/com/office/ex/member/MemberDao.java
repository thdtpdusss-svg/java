package com.office.ex.member;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class MemberDao extends DatabaseConnection {
	
	public int insertNewMember(MemberDto memberDto) {

		Connection conn = null;
		PreparedStatement pstmt = null;
		int result = 0;
		
		try {
			// 1. 드라이버 로딩 in 메모리
			Class.forName(DRIVER);
			
			// 2. app과 database 연결 - Connection
			// conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
			
			conn = getConnection();
			
			// 3. 작업지시서 - Query
			String sql =  "insert into tbl_member(memId, memPw, memMail) "
						+ "value(?, ?, ?)";
			
			// 4. 일꾼 구인 - PreparedStatement
			pstmt = conn.prepareStatement(sql);
			
			// 5. 일꾼한테 데이터를 주입
			pstmt.setString(1, memberDto.getMemId());
			pstmt.setString(2, memberDto.getMemPw());
			pstmt.setString(3, memberDto.getMemMail());
			
			// 6. 일꾼한테 업무 지시 한다.  | int -> 쿼리문이 영향을 끼친 행의 개수
			result = pstmt.executeUpdate();   // 0:실패 , 1:성공
			
			if (result <= 0) {
				System.out.println("FAIL");
			} else {
				System.out.println("SUCCESS");
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			
		} finally {
			
			// 7. 외부 자원 해제
			try {
				
				// 8. 외부 자원 객체가 null인지 아닌지 판단한다.
				// 9. 외부 자원 객체 해제 순서 정한다.
				if (pstmt != null) pstmt.close();
				if (conn != null) conn.close();
				
			} catch (Exception e2) {
				e2.printStackTrace();
				
			}
			
		}
		
		return result;
		
	}

	public MemberDto selectMemberByMemIdAndMemPw(MemberDto memberDto) {
		
		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		ArrayList<MemberDto> memberDtos = new ArrayList<MemberDto>();
		
		try {
			// 1. 드라이버 로딩 in 메모리
			Class.forName(DRIVER);
			
			// 2. app과 database 연결 - Connection
			// conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
			conn = getConnection();
			
			// 3. 작업지시서 - Query
			String sql =  "select * from tbl_member "
						+ "where memId = ? and memPw = ?";
			
			// 4. 일꾼 구인 - PreparedStatement
			pstmt = conn.prepareStatement(sql);
			
			// 5. 일꾼한테 데이터를 주입
			pstmt.setString(1, memberDto.getMemId());
			pstmt.setString(2, memberDto.getMemPw());
			
			// 6. 일꾼한테 업무 지시 한다.  | int -> 쿼리문이 영향을 끼친 행의 개수
			rs = pstmt.executeQuery();
			while (rs.next()) {
				
				MemberDto dto = new MemberDto();
				
				int memNo = rs.getInt("memNo");					// 4
				String memId = rs.getString("memId");			// chanho
				String memPw = rs.getString("memPw");			// 1234
				String memMail = rs.getString("memMail");		// chanho@gmail.com
				String memRegDate = rs.getString("memRegDate");	// 2026-12-17 11:23:27
				
				dto.setMemNo(memNo);
				dto.setMemId(memId);
				dto.setMemPw(memPw);
				dto.setMemMail(memMail);
				dto.setMemRegDate(memRegDate);
				
				memberDtos.add(dto);
				
			}
			
			if (memberDtos.size() > 0) {
				System.out.println("SELECT SUCCESE!!");
				
			} else {
				System.out.println("SELECT FAIL!!");
				
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			
		} finally {
			
			// 7. 외부 자원 해제
			try {
				
				// 8. 외부 자원 객체가 null인지 아닌지 판단한다.
				// 9. 외부 자원 객체 해제 순서 정한다.
				if (rs != null) rs.close();
				if (pstmt != null) pstmt.close();
				if (conn != null) conn.close();
				
			} catch (Exception e2) {
				e2.printStackTrace();
				
			}
			
		}
		
		return memberDtos.size() > 0 ? memberDtos.get(0) : null;
		
	}

	public int updateByMemId(MemberDto memberDto) {
		
		Connection conn = null;
		PreparedStatement pstmt = null;
		int result = 0;
		
		try {
			// 1. 드라이버 로딩 in 메모리
			Class.forName(DRIVER);
			
			// 2. app과 database 연결 - Connection
			// conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
			conn = getConnection();
			
			// 3. 작업지시서 - Query
			String sql =  "update tbl_member "
						+ "set memPw = ?, memMail = ? "
						+ "where memId = ?";
			
			// 4. 일꾼 구인 - PreparedStatement
			pstmt = conn.prepareStatement(sql);
			
			// 5. 일꾼한테 데이터를 주입
			pstmt.setString(1, memberDto.getMemPw());
			pstmt.setString(2, memberDto.getMemMail());
			pstmt.setString(3, memberDto.getMemId());
			
			// 6. 일꾼한테 업무 지시 한다.  | int -> 쿼리문이 영향을 끼친 행의 개수
			result = pstmt.executeUpdate();   // 0:실패 , 1:성공
			
			if (result <= 0) {
				System.out.println("FAIL");
			} else {
				System.out.println("SUCCESS");
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			
		} finally {
			
			// 7. 외부 자원 해제
			try {
				
				// 8. 외부 자원 객체가 null인지 아닌지 판단한다.
				// 9. 외부 자원 객체 해제 순서 정한다.
				if (pstmt != null) pstmt.close();
				if (conn != null) conn.close();
				
			} catch (Exception e2) {
				e2.printStackTrace();
				
			}
			
		}
		
		return result;
		
	}

	public int deleteMemberByMemId(String memId) {
		
		Connection conn = null;
		PreparedStatement pstmt = null;
		int result = 0;
		
		try {
			// 1. 드라이버 로딩 in 메모리
			Class.forName(DRIVER);
			
			// 2. app과 database 연결 - Connection
			// conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
			conn = getConnection();
			
			// 3. 작업지시서 - Query
			String sql =  "delete from tbl_member "
						+ "where memId = ?";
			
			// 4. 일꾼 구인 - PreparedStatement
			pstmt = conn.prepareStatement(sql);
			
			// 5. 일꾼한테 데이터를 주입
			pstmt.setString(1, memId);
			
			// 6. 일꾼한테 업무 지시 한다.  | int -> 쿼리문이 영향을 끼친 행의 개수
			result = pstmt.executeUpdate();   // 0:실패 , 1:성공
			
			if (result <= 0) {
				System.out.println("FAIL");
			} else {
				System.out.println("SUCCESS");
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			
		} finally {
			
			// 7. 외부 자원 해제
			try {
				
				// 8. 외부 자원 객체가 null인지 아닌지 판단한다.
				// 9. 외부 자원 객체 해제 순서 정한다.
				if (pstmt != null) pstmt.close();
				if (conn != null) conn.close();
				
			} catch (Exception e2) {
				e2.printStackTrace();
				
			}
			
		}
		
		return result;
		
	}

}













