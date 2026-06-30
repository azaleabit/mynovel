package com.example.mynovel.entity;

import java.time.LocalDateTime;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Novel {
	private Integer id ;
	private String title; 
	private String named;
	private String main;
	private LocalDateTime create_date;
	private LocalDateTime updated;
	private String pass;
	private boolean monopory;
	private List<Detail> details;
	private Integer emoteCnt;
	
}
