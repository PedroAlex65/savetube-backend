package br.com.savetube.downloader_api.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor // Isso cria o construtor com os dois campos que o Service precisa
@NoArgsConstructor  // Isso cria o construtor vazio que o Spring/Jackson precisam
public class VideoInfoDTO {
private String titulo;
private String thumbnailUrl;

}
