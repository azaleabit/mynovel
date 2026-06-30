package com.example.mynovel.entity;

import java.util.List;

import lombok.Data;

@Data
public class Emote {
	private Integer id;
	private Integer emote;
	private Integer cnt;
	private List<EmoteData> emoteData;
}
