package com.office.ex.member;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class MemberDao {

	// 회원가입
	public int insertNewMember(MemberDto memberDto) {

		final String DRIVER = "com.mysql.cj.jdbc.Driver";
		final String URL = "jdbc:mysql://localhost:3306/pjt_member";
		final String USERNAME = "root";
		final String PASSWORD = "1234";

		Connection conn = null;
		PreparedStatement pstmt = null;
		int result = 0;

		try {
			// 1. 드라이버 로딩 in 메모리
			Class.forName(DRIVER);

			// 2. app과 database 연결 - Connection
			conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);

			// 3. 작업지시서 - Query
			String sql = "insert into tbl_member(memId, memPw, memPhone, memMail) " + "value(?, ?, ?, ?)";

			// 4. 일꾼 구인 - PreparedStatement
			pstmt = conn.prepareStatement(sql);

			// 5. 일꾼한테 데이터를 주입
			pstmt.setString(1, memberDto.getMemId());
			pstmt.setString(2, memberDto.getMemPw());
			pstmt.setString(3, memberDto.getMemPhone());
			pstmt.setString(4, memberDto.getMemMail());

			// 6. 일꾼한테 업무 지시 한다. | int -> 쿼리문이 영향을 끼친 행의 개수
			result = pstmt.executeUpdate(); // 0:실패 , 1:성공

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
				if (pstmt != null)
					pstmt.close();
				if (conn != null)
					conn.close();

			} catch (Exception e2) {
				e2.printStackTrace();

			}

		}

		return result;

	}

	// 로그인
	public boolean selectMember(MemberDto memberLoginDto) {

		final String DRIVER = "com.mysql.cj.jdbc.Driver";
		final String URL = "jdbc:mysql://localhost:3306/pjt_member";
		final String USERNAME = "root";
		final String PASSWORD = "1234";

		Connection conn = null;
		PreparedStatement pstmt = null;
		ResultSet rs = null;
		boolean result = false;

		try {
			Class.forName(DRIVER);
			conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);

			String sql = "select * from tbl_member " + "where memId = ? and memPw = ?";

			pstmt = conn.prepareStatement(sql);

			pstmt.setString(1, memberLoginDto.getMemId());
			pstmt.setString(2, memberLoginDto.getMemPw());

			rs = pstmt.executeQuery();

			if (rs.next()) {
				result = true;
			}

		} catch (Exception e) {
			e.printStackTrace();

		} finally {
			try {
				if (rs != null)
					rs.close();
				if (pstmt != null)
					pstmt.close();
				if (conn != null)
					conn.close();
			} catch (Exception e2) {
				e2.printStackTrace();
			}
		}

		return result;
	}

	// 정보수정
	public int updateMember(MemberDto modifyDto) {

		final String DRIVER = "com.mysql.cj.jdbc.Driver";
		final String URL = "jdbc:mysql://localhost:3306/pjt_member";
		final String USERNAME = "root";
		final String PASSWORD = "1234";

		Connection conn = null;
		PreparedStatement pstmt = null;
		int result = 0;

		try {
			Class.forName(DRIVER);
			conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);

			String sql = "update tbl_member " 
						+ "set memPw = ?, memPhone = ?, memMail = ? " 
						+ "where memId = ?";

			pstmt = conn.prepareStatement(sql);

			pstmt.setString(1, modifyDto.getMemPw());
			pstmt.setString(2, modifyDto.getMemPhone());
			pstmt.setString(3, modifyDto.getMemMail());
			pstmt.setString(4, modifyDto.getMemId());

			result = pstmt.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();

		} finally {
			try {
				if (pstmt != null)
					pstmt.close();
				if (conn != null)
					conn.close();
			} catch (Exception e2) {
				e2.printStackTrace();
			}
		}
		return result;
	}

//	회원탈퇴
	public int deleteMember(MemberDto deleteDto) {
		
		final String DRIVER = "com.mysql.cj.jdbc.Driver";
		final String URL = "jdbc:mysql://localhost:3306/pjt_member";
		final String USERNAME = "root";
		final String PASSWORD = "1234";

		Connection conn = null;
		PreparedStatement pstmt = null;
		int result = 0;

		try {
			Class.forName(DRIVER);
			conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);

			String sql = "delete from tbl_member " 
						+ "where memId = ? and memPw = ?";

			pstmt = conn.prepareStatement(sql);

			pstmt.setString(1, deleteDto.getMemId());
			pstmt.setString(2, deleteDto.getMemPw());

			result = pstmt.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();

		} finally {
			try {
				if (pstmt != null)
					pstmt.close();
				if (conn != null)
					conn.close();
			} catch (Exception e2) {
				e2.printStackTrace();
			}
		}
		return result;
	}
	

	
}
