package com.koarabic.word.controller;


import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.koarabic.word.service.WordService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/words")
@RequiredArgsConstructor
public class WordController {
	
	private final WordService wordService;
	
}