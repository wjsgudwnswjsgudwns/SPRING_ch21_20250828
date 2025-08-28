package com.jhj.member.command;

import javax.servlet.http.HttpServletRequest;

import org.springframework.ui.Model;

public interface MCommand {

	public void execute(Model model,HttpServletRequest request);
}
