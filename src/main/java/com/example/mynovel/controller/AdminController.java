package com.example.mynovel.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.mynovel.form.LoginForm;

@Controller
@RequestMapping("/admin")
public class AdminController {

	@GetMapping	//　/adminアクセス時
	public String login(@ModelAttribute LoginForm form) {
		return "admin/login";
	}
	
}
