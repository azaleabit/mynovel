package com.example.mynovel.entity;

import java.time.LocalDateTime;
import java.util.List;

import lombok.Data;

@Data
public class Detail {
	private Integer id;
	private Integer novels_id;
	private String named;
	private String txt;
	private LocalDateTime create_date;
	private LocalDateTime updated;
	private String pass;
	private Novel novel;
	private List<Emote> emotes;
	
	private Integer nId;
}
