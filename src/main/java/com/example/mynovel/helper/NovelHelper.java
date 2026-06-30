package com.example.mynovel.helper;

import java.util.ArrayList;
import java.util.List;

import com.example.mynovel.entity.Detail;
import com.example.mynovel.entity.Novel;
import com.example.mynovel.form.NovelForm;

/////////////////////////
///実装するもの
///☆Novel（タイトル）新規投稿
///　　　　　　　　　編集処理用
///★Detail（小説本文）　新規投稿
///　　　　　　　　　　　編集処理用
///
public class NovelHelper {
	
	/////////////////////////////////////////////////////
	///　ここからNovel
	/////////////////////////////////////////////////////
	
	public static Novel convertNovel(NovelForm form) {
		//先に本文を格納
		Detail detail = new Detail();
		detail.setNovels_id(form.getId()); //nobelsのid = detailsのnovells_id
		
		//名無し処理
		if (form.getNamed().length() == 0) {
			form.setNamed("名無し");
		} else {
				form.setTitle(form.getTitle());
		}
		detail.setNamed(form.getNamed());
		// 名前処理ここまで
		
		if( form.getTxt() != null) { 
			detail.setTxt(form.getTxt().replaceAll("(\r\n|\n)", "<br>"));
		}
		
		detail.setPass(form.getPass());
		
		Novel novel = new Novel();
		novel.setId(form.getId());
		
		//タイトル未入力：noo title　を挿入
		if (form.getTitle().length() == 0) {
			form.setTitle("no title");
		} else {
				form.setTitle(form.getTitle());
		}
		novel.setTitle(form.getTitle());
		//　タイトル処理ここまで
		
		novel.setNamed(detail.getNamed());
		
		if( form.getMain() != null ) { 
			novel.setMain(form.getMain().replaceAll("(\r\n|\n)", "<br>"));
		}
		
		novel.setPass(detail.getPass());
		
		
		//thymeleafでのラジオボタンcheked処理が面倒なので人力処理
		//monoporyがnullの場合trueを入れる
		if(form.getMonopory() == null) {
			novel.setMonopory(true);
		}else if(form.getMonopory() == 0) {
			//第三者による投稿可否の値をintで受け取っているので
			//boolean用にt/fで返す処理
			//FALSE
			novel.setMonopory(false);
		}else {
			novel.setMonopory(true);
		}
		

		
		List<Detail> det = new ArrayList<>();
		det.add(detail);
		novel.setDetails(det);

		return novel;
	} 
	
	//novelsテーブルの内容だけ取得します（編集用の為）
	public static NovelForm convertNovelForm(Novel novel) {
		NovelForm form = new NovelForm();
		form.setId(novel.getId());
		form.setTitle(novel.getTitle());
		form.setNamed(novel.getNamed());
		form.setMain(novel.getMain());
		form.setPass(novel.getPass());
		
		if(novel.isMonopory()) {
			//TRUE
			form.setMonopory(1);
		}else {
			form.setMonopory(0);
		}
		
		return form;
	}
	
	/////////////////////////////////////////////////////
	///　ここからDetail
	/////////////////////////////////////////////////////
	
	public static Detail convertDetail(NovelForm form) {
		//先に本文を格納
		Detail detail = new Detail();
		detail.setId(form.getId());
		detail.setNovels_id(form.getNId()); //nobelsのid = detailsのnovells_id
		
		//名無し処理
		if (form.getNamed().length() == 0) {
			form.setNamed("名無し");
		} else {
				form.setTitle(form.getTitle());
		}
		// 名前処理ここまで
		detail.setNamed(form.getNamed());
		
		
		if(form.getTxt() != null) {
			detail.setTxt(form.getTxt().replaceAll("(\r\n|\n)", "<br>"));
		}
		
		detail.setPass(form.getPass());

			System.out.println(detail);


		return detail;
	} 
	
	//novelsテーブルの内容だけ取得します（編集用の為）
	public static NovelForm convertDetailForm(Detail detail) {
		NovelForm form = new NovelForm();
		form.setId(detail.getId());
		form.setNId(detail.getNovels_id());
		form.setNamed(detail.getNamed());
		form.setTxt(detail.getTxt());
		form.setPass(detail.getPass());
		
		
		return form;
	}
}
