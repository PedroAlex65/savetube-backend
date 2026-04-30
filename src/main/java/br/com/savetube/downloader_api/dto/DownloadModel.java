package br.com.savetube.downloader_api.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class DownloadModel {
    @NotBlank(message = "A url não pode estar em branco")
    private String videoUrl;
    @NotBlank(message = "Escolha um formato: mp4 ou mp3")
    private String formato; //mp3 ou mp4

    //A anotação @data cuidara de criar os getters e setters
}
