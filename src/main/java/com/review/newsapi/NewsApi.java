package com.review.newsapi;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class NewsApi {
    public static void main(String[] args) {
        // 🚨 주의: "myapikey"를 실제 발급받은 World News API 키로 변경해야 합니다.
        String urlString = "\"https://api.worldnewsapi.com/search-news?text=%EC%98%81%ED%99%94&language=ko&source-countries=kr&number=10\"";
        String apiKey = "b6d282e50e8a425fbf954bc76ac770f8";

        try {
            // 1. URL 객체 생성
            URL url = new URL(urlString);

            // 2. HttpURLConnection 연결 설정
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");

            // 3. API 키를 헤더에 설정
            // World News API는 'x-api-key' 헤더를 사용합니다.
            connection.setRequestProperty("x-api-key", apiKey);

            // 4. 응답 코드 확인
            int responseCode = connection.getResponseCode();
            System.out.println("Response Code: " + responseCode);

            // 5. 요청 성공 시 (HTTP 200 OK) 데이터 읽기
            if (responseCode == HttpURLConnection.HTTP_OK) {
                BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
                String inputLine;
                StringBuffer response = new StringBuffer();

                while ((inputLine = in.readLine()) != null) {
                    response.append(inputLine);
                }
                in.close();

                // 6. 결과 출력 (JSON 형태의 뉴스 데이터)
                System.out.println(response.toString());
            } else {
                // 요청 실패 시
                System.out.println("GET request not worked. Check your API Key or URL.");

                // 에러 발생 시 에러 스트림을 읽는 로직을 추가하면 디버깅에 도움이 됩니다.
                try (BufferedReader errorReader = new BufferedReader(new InputStreamReader(connection.getErrorStream()))) {
                    String errorLine;
                    StringBuffer errorResponse = new StringBuffer();
                    while ((errorLine = errorReader.readLine()) != null) {
                        errorResponse.append(errorLine);
                    }
                    System.out.println("Error Detail: " + errorResponse.toString());
                } catch (Exception ignore) {
                    // 에러 스트림이 없는 경우 무시
                }
            }
        } catch (IOException e) {
            // 네트워크 오류 또는 URL 형식 오류 등의 예외 처리
            e.printStackTrace();
        }
    }
}