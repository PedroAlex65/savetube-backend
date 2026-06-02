FROM eclipse-temurin:17-jre-alpine

RUN apk add --no-cache python3 ffmpeg curl build-base

RUN curl -L https://github.com/yt-dlp/yt-dlp/releases/latest/download/yt-dlp -o /usr/local/bin/yt-dlp \
    && chmod a+rx /usr/local/bin/yt-dlp


WORKDIR /app
RUN mkdir -p /app/downloads

COPY target/downloader-api-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8080

CMD ["java", "-jar", "app.jar"]