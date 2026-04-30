package br.com.savetube.downloader_api.DownloadController;

import br.com.savetube.downloader_api.DownloadService.Service;
import br.com.savetube.downloader_api.dto.DownloadModel;
import br.com.savetube.downloader_api.dto.VideoInfoDTO;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/download")
@CrossOrigin(origins = "http://localhost:4200/")
public class Controller {
    private final Service service;


    public Controller(Service service) {
        this.service = service;

    }

    @PostMapping
    public ResponseEntity<String> starDownload(@Valid @RequestBody DownloadModel downloadModel) {
        this.service.url(downloadModel.getVideoUrl(), downloadModel.getFormato());
        return ResponseEntity.ok("Download de " + downloadModel.getFormato() + " para: " + downloadModel.getVideoUrl());
    }

    @GetMapping("/info")
    public ResponseEntity<VideoInfoDTO> obterInfo(@RequestParam String url) {
        System.out.println("O back-end recebeu com sucesso o link: " + url);

        VideoInfoDTO info = service.obterInformacoes(url);
        if (info != null) {

            return ResponseEntity.ok(info);

        }

        return ResponseEntity.notFound().build();

    }
}
