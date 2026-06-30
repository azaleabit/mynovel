package com.example.mynovel.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.mynovel.entity.Authentication;
import com.example.mynovel.entity.LoginUser;
import com.example.mynovel.entity.Role;
import com.example.mynovel.repository.AuthenticationMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class LoginUserDetailsServiceImpl implements UserDetailsService{

   
	//DI
	private final AuthenticationMapper authenticationMapper;
	
	/*
	 private final AdminController adminController;
    LoginUserDetailsServiceImpl(AdminController adminController) {
        this.adminController = adminController;
    }
    */
	
	// 認証テーブルからデータを取得
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException{
	
		Authentication authentication = authenticationMapper.selectByUsername(username);
		
		if(authentication != null) {
			//対象データが存在する
			
			return new LoginUser( authentication.getUsername(),
					authentication.getPassword(),
					getAuthorityList(authentication.getAuthority()));
		} else {
			//対象データが存在しない
			throw new UsernameNotFoundException(
					username + " => 指定したユーザー名は存在しません");
		}
	}
	
	
	//権限情報をリストで取得する
	private List<GrantedAuthority> getAuthorityList(Role role){
		List<GrantedAuthority> authorities = new ArrayList<>();
		//列挙型からロールを取得
		authorities.add(new SimpleGrantedAuthority(role.name()));
		// ADMIN　ロールの場合　USER権限も付与
		if (role == Role.ADMIN) {
			authorities.add( new SimpleGrantedAuthority(Role.USER.toString()));
		}
		
		return authorities;
	}
	
}
