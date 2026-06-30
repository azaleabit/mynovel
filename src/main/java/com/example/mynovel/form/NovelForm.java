package com.example.mynovel.form;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class NovelForm {
	private Integer id ;
	private Integer novels_id;
	
	@Size(max=20,message="20文字までです")
	private String title; 
	
	@Size(max=10,message="10文字までです")
	private String named;
	
	@NotBlank(message = "あらすじは必須です")
	private String main;
	
	private String txt;
	
	private LocalDateTime create_date;
	private LocalDateTime updated;
	
	@Size(max=10,message="10文字までです")
	private String pass;
	private Integer monopory; //formの値を0か1かで取得します
	
	private boolean titleDetail; //編集の対象がタイトルか本文か判定用 TRUE = title
	private Integer nId; //Detail編集時に使う、novels_idへ　n.idからの主キーをバインドさせる為の受け皿
}
