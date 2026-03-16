package com.koarabic.common.controller;

import com.koarabic.word.mapper.TestMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class HealthController {

    private final TestMapper testMapper;

    @GetMapping("/test/db")
    public String testDb() {
        return "DB 시간 : " + testMapper.getNow();
    }
}