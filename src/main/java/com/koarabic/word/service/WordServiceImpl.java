package com.koarabic.word.service;

import org.springframework.stereotype.Service;

import com.koarabic.word.mapper.WordMapper;


import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class WordServiceImpl implements WordService {

	private final WordMapper wordMapper;
	
}
