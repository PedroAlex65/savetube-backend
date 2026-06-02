# 1. Java 17 no Linux Alpine (leve e seguro)
FROM eclipse-temurin:17-jre-alpine

# 2. Instala Python3, FFmpeg e dependências de rede no Linux do Docker
RUN apk add --no-cache python3 ffmpeg curl build-base

# 3. Instala a versão mais recente do yt-dlp do Linux globalmente
RUN curl -L https://github.com/yt-dlp/yt-dlp/releases/latest/download/yt-dlp -o /usr/local/bin/yt-dlp \
    && chmod a+rx /usr/local/bin/yt-dlp

# 4. Cria a pasta do app e a pasta onde os vídeos serão salvos no Linux
WORKDIR /app
RUN mkdir -p /app/downloads

# 5. Copia o seu JAR para dentro do contêiner
COPY target/downloader-api-0.0.1-SNAPSHOT.jar app.jar

# 6. Porta padrão da API
EXPOSE 8080

# 7. Executa a API
CMD ["java", "-jar", "app.jar"]