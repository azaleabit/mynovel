package com.example.mynovel.service;

import java.util.List;

import org.springframework.transaction.annotation.Transactional;

import com.example.mynovel.dto.TopNovel;
import com.example.mynovel.entity.Detail;
import com.example.mynovel.entity.Emote;
import com.example.mynovel.entity.Novel;
@Transactional
public interface NovelService {
	//全ての小説（タイトル単位）を取得
		List<Novel> findAll();
		
		//指定したタイトル情報のみ取得
		Novel findTitle(Integer id);
		
		//指定されたIDに対応するタイトル単位の小説を取得（readも含む）
		Novel findById(Integer id);
		
		//指定された投稿単位の小説を取得
		Detail findByDetailId(Integer id);
		
		//指定された投稿単位の小説を編集
		void updateById(Novel novel);
		
		//指定された投稿単位の小説を編集
		void updateByDetail(Detail detail);
		
		//TOP用　タイトル、20字まで表示メソッド
		TopNovel topText();
		
		TopNovel editText();
		
		//タイトル投稿
		void insertTitle(Novel novel);
		
		//取得した続きを投稿
		void insertDetail(Detail detail);
		
		
		//指定されたタイトル単位の小説を削除
		void deleteById(Integer id);
		
		//投稿単位の小説を削除
		void deleteByDetailId(Integer id);
		
		//小説ごとにいいねできる
		void setEmotes(Emote emote);
			
		//小説ごとにいいね数を取得
		List<Emote> findByEmote(Integer id);
		
		///////////////
		Novel selectNovelWithDetails(Integer id);

}
