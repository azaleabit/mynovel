package com.example.mynovel.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class TopNovel {
		private Integer id;
	    private String title;
	    private String ss; // ssはSELECT句のエイリアスと一致させる
	    private LocalDateTime updated;


}
