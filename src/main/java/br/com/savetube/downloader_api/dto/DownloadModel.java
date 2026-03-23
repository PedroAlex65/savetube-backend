package br.com.savetube.downloader_api.dto;

import lombok.Data;

@Data
public class DownloadModel {
    private String videoUrl;
    private String formato; //mp3 ou mp4

    //A anotação @data cuidara de criar os getters e setters
}
