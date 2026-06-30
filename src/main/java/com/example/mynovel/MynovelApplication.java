package com.example.mynovel;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import lombok.RequiredArgsConstructor;

@SpringBootApplication
@RequiredArgsConstructor
public class MynovelApplication {

	public static void main(String[] args) {
		SpringApplication.run(MynovelApplication.class, args);
		//.getBean(MynovelApplication.class).exe();
	}
	
	//DI
	//private final NovelService service;
	
	public void exe() {
		
		/*
		Detail detail = new Detail();
		detail.setId(2);
		detail = service.findByDetailId(detail);
		System.out.println(detail.getTxt() + "を「あんぶれら～～ぽっ！」に変更します");
		detail.setTxt("あんぶれら～～ぽっ！");
		System.out.println(detail);
		service.updateByDetail(detail);
		System.out.println("更新完了");
		System.out.println(service.findByDetailId(detail));
		System.out.println("===　全件検索　===");
		for(Novel row : service.findAll()) {
			System.out.println(row);
		}
		
		
		
		System.out.println("=======　タイトル1の2こめ検索　=======");
		detail.setId(2);
		//detail.setNovels_id(1);
		System.out.println(detail);
		System.out.println(service.findByDetailId(detail));

		System.out.println("=============最新投稿の見出し２０字取得=============");
		TopNovel txt = service.topText();
		System.out.println("【結果】" + txt);
		
		//タイトル投稿
		Novel novel = new Novel();
		novel.setTitle("４つ目の小説！");
		novel.setNamed("show yo");
		novel.setMain("ああああーーーーーーーおおおーーーーううおお");
		service.insertTitle(novel);
		System.out.println("===　4tu小説が登録されてるかCK　===");
		for(Novel row : service.findAll()) {
			System.out.println(row);
		}
		
		//確認取れたので下記コメントアウト

		Detail target = new Detail();
		//target.setId(1);
		target.setNovels_id(1);
		target.setTxt("5番目の季節");
		service.insertDetail(target);
		System.out.println(target);
		System.out.println("========1件目の小説投稿一覧全部出す=========");
		for(Detail row : service.findById(1)) {
			System.out.println(row);
		}
		*/

		/*
		novel = service.findTitle(2);
		System.out.println(novel.getTitle() + "を「ワカチコ★物語」、作者名を「必殺昇竜拳」に改名します");
		novel.setTitle("ワカチコ★物語");
		novel.setNamed("必殺昇竜拳");
		service.updateById(novel);
		System.out.println(service.findTitle(2));
		System.out.println("======　全件検索　=======");
		for(Novel row : service.findAll()) {
			System.out.println(row);
		}

		 
		
		System.out.println("========1県目に　いいね付与=========");
		Emote emote = new Emote();
		emote.setId(1);
		emote.setEmote(2);
		emote.setCnt(22);
		service.setEmotes(emote);
		
		System.out.println("=====1件目のいいねを全取得======");
		for(Emote row : service.findByEmote(1)) {
		System.out.println(row);
		}
		
		
		//投稿単位の小説を削除
		service.deleteByDetailId(1);
		System.out.println("===投稿一件(ももたろん１行目)消す===");
		for(Detail row : service.findById(1)) {
			System.out.println(row);
		}
		
		//タイトルごと消す
		service.deleteById(1);
		System.out.println("===ももたろ～ん消える===");
		for(Novel row : service.findAll()) {
			System.out.println(row);
		}
		*/
	}

}
