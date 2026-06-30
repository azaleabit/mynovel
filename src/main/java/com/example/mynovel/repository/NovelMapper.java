package com.example.mynovel.repository;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.example.mynovel.dto.TopNovel;
import com.example.mynovel.entity.Detail;
import com.example.mynovel.entity.Emote;
import com.example.mynovel.entity.Novel;

@Mapper
public interface NovelMapper {

	
	//全ての小説（タイトル単位）を取得
	List<Novel> selectAll();
	
	//指定したタイトル情報のみ取得
	Novel selectTitle(@Param("id") Integer id);
	
	//指定されたIDに対応するタイトル単位の小説を取得（readも含む）
	Novel selectById(@Param("id") Integer id);
	
	//指定された投稿単位の小説を取得
	Detail selectByDetailId(Integer id);
	//Detail selectByDetailId(@Param("id") Integer id);
	
	//指定された投稿単位の小説を編集
	void updateById(Novel novel);
	
	//指定された投稿単位の小説を編集
	void updateByDetail(Detail detail);
	
	//TOP用　タイトル、20字まで表示メソッド
	TopNovel topText();
	
	//投稿本文編集用に表示するためのメソッド（１００文字）
	TopNovel editText();
	
	//タイトル投稿
	void insertTitle(Novel novel);
	
	//取得した続きを投稿
	void insertDetail(Detail detail);
	
	
	//指定されたタイトル単位の小説を削除
	void deleteById(@Param("id") Integer id);
	
	//投稿単位の小説を削除
	void deleteByDetailId(@Param("id") Integer id);
	
	//小説ごとにいいねできる
	void setEmotes(Emote emote);
		
	//小説ごとにいいね数を取得
	List<Emote> selectByEmote(@Param("id") Integer id);
	
	///////
	//////
	//修正後
	Novel selectNovelWithDetails(@Param("id") Integer id);
}