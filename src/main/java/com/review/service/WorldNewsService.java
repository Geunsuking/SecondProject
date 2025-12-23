package com.review.service;

import org.springframework.stereotype.Service;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

@Service
public class WorldNewsService {

    // 🚨 실제 발급받은 World News API 키로 변경하세요!
    private final String apiKey = "YOUR_ACTUAL_WORLD_NEWS_API_KEY";

    public String getKoreanMovieNews() {
        // World News API 검색 URL (영화 키워드, 한국어, 한국 발행 기사 10개)
        // "%EC%98%81%ED%99%94"는 "영화"를 URL 인코딩한 값입니다.
        String apiURL = "https://api.worldnewsapi.com/search-news?text=%EC%98%81%ED%99%94&language=ko&source-countries=kr&number=10";

        try {
            URL url = new URL(apiURL);
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("GET");

            // World News API 인증 헤더 설정
            con.setRequestProperty("x-api-key", apiKey);

            int responseCode = con.getResponseCode();

            BufferedReader br;
            if (responseCode == HttpURLConnection.HTTP_OK) { // 200 성공
                br = new BufferedReader(new InputStreamReader(con.getInputStream(), StandardCharsets.UTF_8));
            } else { // 오류 발생
                br = new BufferedReader(new InputStreamReader(con.getErrorStream(), StandardCharsets.UTF_8));
            }

            StringBuilder response = new StringBuilder();
            String inputLine;
            while ((inputLine = br.readLine()) != null) {
                response.append(inputLine);
            }
            br.close();

            // World News API에서 받은 JSON 문자열 그대로 반환
            return response.toString();

        } catch (Exception e) {
            e.printStackTrace();
            // 오류 발생 시 클라이언트에게 JSON 형태로 오류 메시지 반환
            return "{\"error\": \"API 통신 오류 발생: " + e.getMessage() + "\"}";
        }
    }
}