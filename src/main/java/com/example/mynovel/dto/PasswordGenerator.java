package com.example.mynovel.dto;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordGenerator {
	public static void main(String[] args) {
		BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
		
		String pass = "pass";
		String encoded = encoder.encode(pass);
		System.out.println(encoded);
	}
}
