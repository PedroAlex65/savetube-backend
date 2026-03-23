package br.com.savetube.downloader_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DownloaderApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(DownloaderApiApplication.class, args);
        System.out.println("Projeto Iniciado");
    }
}
