package com.jhj.member.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.jhj.member.dto.MemberDto;

@Repository
public class MemberDao {

	@Autowired // DI 주입 -> 컨테이너에 생성된 bean(객체)를 자동 주입
	JdbcTemplate jdbcTemplate;
	
	//INSERT (회원 추가)
	public void insertMember(String memberid, String memberpw, String membername, int memberage) {
		String sql = "INSERT INTO membertbl VALUES(?,?,?,?)";
		jdbcTemplate.update(sql, memberid,memberpw,membername,memberage);
	}
	
	//DELETE
	public void deleteMember(String memberid) {
		String sql = "DELETE FROM membertbl WHERE memberid=?";
		jdbcTemplate.update(sql, memberid);
	}
	
	//UPDATE
	public void updateMember(String memberid, String memberpw, String membername, int memberage) {
		String sql = "UPDATE membertbl SET memberpw = ?, membername = ?, memberage = ? WHERE memberid=?";
		jdbcTemplate.update(sql, memberid,memberpw,membername,memberage);
	}
	
	//SELECT (회원 한명만 가져오기)
	public MemberDto searchMember(String memberid) {
		String sql = "SELECT * FROM membertbl WHERE memberid=?";
		MemberDto memberDto = jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<MemberDto>(MemberDto.class), memberid);
		
		return memberDto;
	}
	
	
	//SELECT (전체 회원 가져오기)
	public List<MemberDto> searchMembers() {
		String sql = "SELECT * FROM membertbl";
		List<MemberDto> memberDtos = jdbcTemplate.query(sql, new BeanPropertyRowMapper<MemberDto>(MemberDto.class));
		
		return memberDtos;
	}
}
