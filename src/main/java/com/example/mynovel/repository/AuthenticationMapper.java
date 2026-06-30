package com.example.mynovel.repository;

import org.apache.ibatis.annotations.Mapper;

import com.example.mynovel.entity.Authentication;

@Mapper
public interface AuthenticationMapper {
	Authentication selectByUsername(String username);
}
