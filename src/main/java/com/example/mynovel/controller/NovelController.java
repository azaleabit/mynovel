package com.example.mynovel.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.mynovel.entity.Detail;
import com.example.mynovel.entity.Novel;
import com.example.mynovel.form.NovelForm;
import com.example.mynovel.helper.NovelHelper;
import com.example.mynovel.service.NovelService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
@RequestMapping("/")
public class NovelController {
	// DI
	private final NovelService novelService;
	
	
	@GetMapping
	public String index(Model model) {
		model.addAttribute("top", novelService.topText());
		return "index";
	}
	
	@GetMapping("/list")
	public String list(Model model) {
		model.addAttribute("novels",novelService.findAll());
		return "list";
	}
	
	//全文読みたい
	@GetMapping("/read/{id}")
	public String read(@PathVariable Integer id, Model model, RedirectAttributes attributes) {
		//Novel　idに対応するタイトルを取得
		Novel novel =  novelService.selectNovelWithDetails(id);
		if(novel != null) {
			//対象データがある場合はモデルに格納
			model.addAttribute("novel",novel);
			return "read";
		} else {
			//対象データがない場合はフラッシュメッセージを設定
			attributes.addAttribute("errorMessage","対象となる小説がありません");
			return "redirect:/list";
		}
	}
	
	@GetMapping("/form")
	public String newwrite(@ModelAttribute NovelForm form) {
		return "form/form";
	}

	
	@PostMapping("/save")
	public String save(NovelForm form, RedirectAttributes attributes) {
		Novel novel = NovelHelper.convertNovel(form);

		//　他人の書き込みを許可しないのにパス未入力の場合はエラー処理
		if( (novel.isMonopory() == false) && (novel.getPass().isEmpty()) ) {
			attributes.addFlashAttribute("error","許可しない場合はパスワードを入力してください");
			return "redirect:/form";
		} else {
			//登録処理
			// Service層の insertTitle が ID 生成、ID設定、両方のテーブルへの挿入をすべて行う
			novelService.insertTitle(novel);
			attributes.addFlashAttribute("message","投稿できました");
			return "redirect:list";
		}
	}
	
	//編集リストページへ
	@GetMapping("/editlist/{id}")
	public String editList(@PathVariable Integer id, Model model){
		model.addAttribute("novellist",novelService.findById(id));
		return "editlist";
	}
	
	
	//タイトル編集入力の画面へ遷移
	@GetMapping("/editform/{id}")
	public String editForm(@PathVariable Integer id, Model model, RedirectAttributes attributes) {
		Novel target = novelService.findById(id);
		
		if(target != null) {
			NovelForm form = NovelHelper.convertNovelForm(target);
			form.setTitleDetail(true); //タイトル編集ですか？の判定 true == タイトルです
			model.addAttribute("novelForm", form);
			return "form/editform";
		} else {
			attributes.addFlashAttribute("message","対象データがありません");
			return "redirect:/list";
		}
	}
	
	
	//小説編集入力の画面へ遷移
	@GetMapping("/editform/detail/{id}")
	public String editDetailForm(@PathVariable Integer id, Model model, RedirectAttributes attributes) {
		Detail target = novelService.findByDetailId(id);
		
		if(target != null) {
			NovelForm form = NovelHelper.convertDetailForm(target);
			form.setTitleDetail(false); //タイトル編集ですか？の判定 true == タイトルです
			model.addAttribute("novelForm", form);
			return "form/editform";
		} else {
			attributes.addFlashAttribute("message","対象データがありません");
			return "redirect:/list";
		}
	}
	
	
	//タイトル更新実行
	@PostMapping("/update/title/{id}")
	public String editTitle(NovelForm form, RedirectAttributes attributes) {
		//エンティティへの変換
		Novel novel = NovelHelper.convertNovel(form);
		
		//pass未入力の場合、serviceでUPDATEする前に元のpass情報を取得し再セット
		if( form.getPass().isEmpty() ) {
			Novel target = novelService.findById(form.getId());
			novel.setPass(target.getPass());
		}
			
		//　他人の書き込みを許可しないのにパス未入力の場合はエラー処理
		if( (novel.isMonopory() == false) && (novel.getPass().isEmpty()) ) {
			attributes.addFlashAttribute("error","許可しない場合はパスワードを入力してください");
			return "redirect:/editform/{id}";
		}else {
			//登録処理
			// Service層の insertTitle が ID 生成、ID設定、両方のテーブルへの挿入をすべて行う
			novelService.updateById(novel);
			attributes.addFlashAttribute("message","タイトル編集出来ました");
			return "redirect:/list";
		}
	}
	
	//Detail更新実行
	@PostMapping("/update/detail/{id}")
	public String editDetail(NovelForm form, RedirectAttributes attributes) {
		//エンティティへの変換
		Detail detail = NovelHelper.convertDetail(form);
		
		//pass未入力の場合、serviceでUPDATEする前に元のpass情報を取得し再セット
		if( form.getPass().isEmpty() ) {
			Detail target = novelService.findByDetailId(form.getId());
			detail.setPass(target.getPass());
		}
		
		novelService.updateByDetail(detail);
		attributes.addFlashAttribute("message","編集されました");
		//PRG パターン
		return "redirect:/list";
	}
	

	//続きを書く画面遷移
	@GetMapping("/write/detail/{id}")
	public String insertDetail(@PathVariable Integer id, Model model) {
		NovelForm form = new NovelForm();
		form.setNId(id);
		model.addAttribute("novelForm",form);
		//PRG パターン
		return "form/nextwrite";
	}
	
	//続きを書く実行
	@PostMapping("/save/detail")
	public String saveDetail(NovelForm form, RedirectAttributes attributes) {
		Detail detal = NovelHelper.convertDetail(form);
		
		//本文がない場合エラーを返す
		if(detal.getTxt().isEmpty()) {
			
			attributes.addFlashAttribute("error","本文を入力してください");
			return "redirect:/write/detail/" + form.getNId();
			
		}else {
			novelService.insertDetail(detal);
			attributes.addFlashAttribute("message","続きが投稿されました");
			//PRG パターン
			return "redirect:/list";
		}

	}


	//タイトル削除
	@GetMapping("/delete/{id}")
	public String deleteTitle(@PathVariable Integer id, RedirectAttributes attributes) {
		novelService.deleteById(id);
		attributes.addFlashAttribute("message","小説が削除されました");
		return "redirect:/list";
	}
	
	
	//投稿した小説を削除
	@GetMapping("/delete/detail/{id}")
	public String deleteDetail(@PathVariable Integer id, RedirectAttributes attributes) {
		novelService.deleteByDetailId(id);
		attributes.addFlashAttribute("message", "指定された本文が削除されました");
		return "redirect:/list";
	}
	
	
	
	//本人が続きを書く際のパスチェック
	@GetMapping("/write/check/{id}")
	public String writeCheck(@PathVariable Integer id, Model model, RedirectAttributes attributes) {
		Novel target = novelService.findById(id);
		
		if(target != null) {
			NovelForm form = NovelHelper.convertNovelForm(target);
			form.setTitleDetail(true); //タイトル編集ですか？の判定 true == タイトルです
			model.addAttribute("novelUpCK", form);
			return "ck/nextwrite";
				
		} else { //対象データなし
			attributes.addFlashAttribute("message","対象データがありません");
			return "redirect:/list";
		}
	}
	
	
	
	//本人が続きを書く際のパス認証
	@PostMapping("/write/checked/{id}")
	public String writePass(@PathVariable Integer id, NovelForm form, RedirectAttributes attributes) {
		Novel target = novelService.findById(id);
		if( java.util.Objects.equals( target.getPass(), form.getPass() ) ) {
			return "redirect:/write/detail/" + id ;
		}else {
			attributes.addFlashAttribute("error", "パスワードが違います");
			return "redirect:/write/check/" + id;
		}
	}
	
	//タイトル編集パスチェック
	@GetMapping("/update/check/{id}")
	public String checkUpdatePass(@PathVariable Integer id, Model model, RedirectAttributes attributes) {
		Novel target = novelService.findById(id);
		
		if(target != null) {
			NovelForm form = NovelHelper.convertNovelForm(target);
			form.setTitleDetail(true); //タイトル編集ですか？の判定 true == タイトルです
			model.addAttribute("novelUpCK", form);
			return "ck/check";
				
		} else { //対象データなし
			attributes.addFlashAttribute("message","対象データがありません");
			return "redirect:/list";
		}

	}
	
	//タイトル編集パス認証
	@PostMapping("/update/checked/{id}")
	public String updatePass(@PathVariable Integer id, NovelForm form, RedirectAttributes attributes) {
		Novel target = novelService.findById(id);
		if( java.util.Objects.equals( target.getPass(), form.getPass() ) ) {
			return "redirect:/editform/" + id ;
		}else {
			attributes.addFlashAttribute("error", "パスワードが違います");
			return "redirect:/update/check/" + id;
		}
	}
	
	//タイトル削除パスチェック
	@GetMapping("/delete/check/{id}")
	public String checkDeletePass(@PathVariable Integer id, Model model, RedirectAttributes attributes) {
		Novel target = novelService.findById(id);
		
		if(target != null) {
			NovelForm form = NovelHelper.convertNovelForm(target);
			form.setTitleDetail(true); //タイトル編集ですか？の判定 true == タイトルです
			model.addAttribute("novelUpCK", form);
			return "ck/check_d";
				
		} else { //対象データなし
			attributes.addFlashAttribute("message","対象データがありません");
			return "redirect:/list";
		}

	}
	
	//タイトル削除パス認証
	@PostMapping("/delete/checked/{id}")
	public String deletePass(@PathVariable Integer id, NovelForm form, RedirectAttributes attributes) {
		Novel target = novelService.findById(id);
		if( java.util.Objects.equals( target.getPass(), form.getPass() ) ) {
			return "redirect:/delete/" + id ;
		}else {
			attributes.addFlashAttribute("error", "パスワードが違います");
			return "redirect:/delete/check/" + id;
		}
	}
	
	//本文編集パスチェック
	@GetMapping("/update/check/detail/{id}")
	public String checkUpdateDetailPass(@PathVariable Integer id, Model model, RedirectAttributes attributes) {
		Detail target = novelService.findByDetailId(id);
		
		if(target != null) {
			NovelForm form = NovelHelper.convertDetailForm(target);
			form.setTitleDetail(false); //タイトル編集ですか？の判定 true == タイトルです
			model.addAttribute("novelUpCK", form);
			return "ck/check";
		} else {
			attributes.addFlashAttribute("message","対象データがありません");
			return "redirect:/list";
		}
	}
	
	//本文編集パス認証
	@PostMapping("/update/checked/detail/{id}")
	public String checkUpdateDetailPass(@PathVariable Integer id, NovelForm form, RedirectAttributes attributes) {
		Detail target = novelService.findByDetailId(id);
		if( java.util.Objects.equals( target.getPass(), form.getPass() ) ) {
			return "redirect:/editform/detail/" + id ;
		}else {
			attributes.addFlashAttribute("error", "パスワードが違います");
			return "redirect:/update/check/detail/" + id;
		}
	}
	
	
	
	
	
	//本文削除パスチェック
	@GetMapping("/delete/check/detail/{id}")
	public String checkDeleteDetailPass(@PathVariable Integer id, Model model, RedirectAttributes attributes) {
		Detail target = novelService.findByDetailId(id);
		
		if(target != null) {
			NovelForm form = NovelHelper.convertDetailForm(target);
			form.setTitleDetail(false); //タイトル編集ですか？の判定 true == タイトルです
			model.addAttribute("novelUpCK", form);
			return "ck/check_d";
		} else {
			attributes.addFlashAttribute("message","対象データがありません");
			return "redirect:/list";
		}
	}
	
	//本文削除パス認証
	@PostMapping("/delete/checked/detail/{id}")
	public String checkDeletedDetailPass(@PathVariable Integer id, NovelForm form, RedirectAttributes attributes) {
		Detail target = novelService.findByDetailId(id);
		
			System.out.println("=======================\n" + target);
		
		if( java.util.Objects.equals( target.getPass(), form.getPass() ) ) {
			return "redirect:/delete/detail/" + id ;
		}else {
			attributes.addFlashAttribute("error", "パスワードが違います");
			return "redirect:/delete/check/detail/" + id;
		}
	}

}