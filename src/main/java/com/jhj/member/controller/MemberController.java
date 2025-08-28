package com.jhj.member.controller;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import com.jhj.member.command.MCommand;
import com.jhj.member.dao.MemberDao;
import com.jhj.member.dto.MemberDto;

@Controller
public class MemberController {
	MCommand command = null;
	
	@Autowired
	private MemberDao memberDao;
	
	@RequestMapping (value = "/join")
	public String join() {
		return "join";
	}
	
	@RequestMapping (value = "/joinOk")
	public String joinOk(Model model, HttpServletRequest request) {
		String memberid = request.getParameter("memberid");
		String memberpw = request.getParameter("memberpw");
		String membername = request.getParameter("membername");
		int memberage = Integer.parseInt(request.getParameter("memberage"));
		
		//MemberDao memberDao = new MemberDao();
		//memberDao.insertMember(memberid, memberpw, membername, memberage);
		
		memberDao.insertMember(memberid, memberpw, membername, memberage);
		
		return "redirect:memberlist";
	}
	
	@RequestMapping (value = "/memberlist")
	public String memberlist(Model model, HttpServletRequest request) {
		List<MemberDto> memberDtos = memberDao.searchMembers();
		model.addAttribute("memberDtos", memberDtos);
		
		return "memberlist";
	}
}

