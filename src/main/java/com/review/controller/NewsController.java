package com.review.controller;

import com.review.service.WorldNewsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class NewsController {

    private final WorldNewsService worldNewsService;

    @Autowired
    public NewsController(WorldNewsService worldNewsService) {
        this.worldNewsService = worldNewsService;
    }

    // CORS 정책을 피하기 위해 @CrossOrigin을 추가할 수 있으나,
    // 여기서는 동일 도메인(localhost:8080)으로 가정하고 생략합니다.
    @GetMapping("/api/news")
    public String getNewsData() {
        return worldNewsService.getKoreanMovieNews();
    }
}