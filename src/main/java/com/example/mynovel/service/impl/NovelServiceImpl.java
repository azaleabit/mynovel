package com.example.mynovel.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.mynovel.dto.TopNovel;
import com.example.mynovel.entity.Detail;
import com.example.mynovel.entity.Emote;
import com.example.mynovel.entity.Novel;
import com.example.mynovel.repository.NovelMapper;
import com.example.mynovel.service.NovelService;

import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class NovelServiceImpl implements NovelService {

	//DI
	private final NovelMapper novelMapper;
	@Override
	public List<Novel> findAll() {
		return novelMapper.selectAll();
	}

	@Override
	public Novel findTitle(Integer id) {
		return novelMapper.selectTitle(id);
	}

	@Override
	public Novel findById(Integer id) {
		return novelMapper.selectById(id);
	}

	@Override
	public Detail findByDetailId(Integer id) {
		return novelMapper.selectByDetailId(id);
	}

	@Override
	public void updateById(Novel novel) {
		novelMapper.updateById(novel);
	}

	@Override
	public void updateByDetail(Detail detail) {
		novelMapper.updateByDetail(detail);
	}

	@Override
	public TopNovel topText() {
		return novelMapper.topText();
	}
	
	@Override
	public TopNovel editText() {
		return novelMapper.editText();
	}

	@Override
	public void insertDetail(Detail detail) {
		novelMapper.insertDetail(detail);
	}

	@Override
	public void deleteById(Integer id) {
		novelMapper.deleteById(id);
	}

	@Override
	public void deleteByDetailId(Integer id) {
		novelMapper.deleteByDetailId(id);
	}

	@Override
	public void setEmotes(Emote emote) {
		novelMapper.setEmotes(emote);
	}

	@Override
	public List<Emote> findByEmote(Integer id) {
		return novelMapper.selectByEmote(id);
	}
	
	///////////////////////
	@Override
	public Novel selectNovelWithDetails(Integer id) {
		return novelMapper.selectNovelWithDetails(id);
	}
	
	@Override
	public void insertTitle(Novel novel) {
	    // 1. novelsテーブルに挿入 (ここで novel.getId() にIDがセットされる)
	    novelMapper.insertTitle(novel); 
	    
	    // 2. IDを取得し、Detailにセット
	    Integer generatedNovelId = novel.getId();
	    Detail detail = novel.getDetails().get(0);
	    detail.setNovels_id(generatedNovelId); 
	    
	    // 3. detailsテーブルに挿入
	    novelMapper.insertDetail(detail); 
	}
}
