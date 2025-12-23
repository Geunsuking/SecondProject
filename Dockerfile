# 1. 베이스 이미지 선택 (WAS 없이 순수 Java 런타임 환경만)
# 가볍고 보안성이 좋은 Eclipse Temurin 17 (JDK) 런타임을 사용합니다.
FROM eclipse-temurin:17-jre-alpine

# 2. 애플리케이션 파일 복사
# 프로젝트 루트에서 빌드 결과 파일이 있는 폴더(예: target/)에서
# 가장 큰 실행 가능한 JAR 파일을 컨테이너의 /app 디렉토리로 복사합니다.
# **참고:** 큰 파일(74MB)인 ReviewPlus2.0-0.0.1-SNAPSHOT.jar를 사용합니다.
COPY build/libs/ReviewPlus2.0-0.0.1-SNAPSHOT.jar /app/app.jar

# 3. 애플리케이션이 사용할 포트 지정
# Spring Boot의 기본 포트는 8080입니다.
EXPOSE 8080

# 4. 애플리케이션 실행 명령어
# 컨테이너가 시작될 때 JAR 파일을 실행합니다.
# Spring Boot 앱은 자체 내장 WAS를 통해 실행됩니다.
ENTRYPOINT ["java", "-jar", "/app/app.jar"]