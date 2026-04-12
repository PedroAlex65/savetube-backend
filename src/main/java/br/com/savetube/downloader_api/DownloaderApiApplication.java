package br.com.savetube.downloader_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class DownloaderApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(DownloaderApiApplication.class, args);
        System.out.println("Projeto Iniciado");
    }
}
