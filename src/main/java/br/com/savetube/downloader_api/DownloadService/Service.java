package br.com.savetube.downloader_api.DownloadService;

import br.com.savetube.downloader_api.dto.VideoInfoDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Async;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

@org.springframework.stereotype.Service
public class Service {
    @Value("${app.ferramentas.ytdlp.caminho}")
    private String caminhoYtDlp;

    @Value("${app.ferramentas.ffmpeg.caminho}")
    private String caminhoFfmpeg;

    @Value("${app.ferramentas.diretorio.saida}")
    private String diretorioSaida;

    @Async
    public void url(String url, String formato) {
        try {
            ProcessBuilder bd;

            if ("mp3".equalsIgnoreCase(formato)) {
                // Configuração para Áudio
                bd = new ProcessBuilder(
                        caminhoYtDlp,
                        "-x",
                        "--audio-format", "mp3",
                        "--audio-quality", "0",
                        "--ffmpeg-location", caminhoFfmpeg,
                        url
                );
            } else {
                // Configuração para Vídeo (1080p + Merge)
                bd = new ProcessBuilder(
                        caminhoYtDlp,
                        "--js-runtimes", "node",
                        "-f", "bv[height<=1080][vcodec^=avc1]+ba[ext=m4a]/b[height<=1080][vcodec^=avc1]",
                        "--merge-output-format", "mp4",
                        "--no-part",
                        "--ffmpeg-location", caminhoFfmpeg,
                        url
                );
            }
            String comandoFinal = caminhoYtDlp + " " + diretorioSaida + " " + url;
            System.out.println("[DEBUG] Executado" + comandoFinal);


            bd.directory(new java.io.File("C:/Users/pedro/Videos"));
            bd.redirectErrorStream(true);

            Process processo = bd.start();
            BufferedReader leitor = new BufferedReader(new InputStreamReader((processo.getInputStream())));
            String linha;

            while ((linha = leitor.readLine()) != null) {
                System.out.println("[SERVICE LOG] " + linha);
            }
            int codigoSaida = processo.waitFor();
            System.out.println("O processo finalizou com o código: " + codigoSaida);

        } catch (IOException e) {
            e.printStackTrace();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public VideoInfoDTO obterInformacoes(String url) {
        try {
            String caminhoYtDlp = "C:/Users/pedro/Documents/yt-dlp/yt-dlp.exe";
            ProcessBuilder bd = new ProcessBuilder(
                    caminhoYtDlp,
                    "--get-title",
                    "--get-thumbnail",
                    url
            );

            Process processo = bd.start();
            BufferedReader leitor = new BufferedReader(new InputStreamReader((processo.getInputStream())));

            String titulo = leitor.readLine();
            String thumbnail = leitor.readLine();

            processo.waitFor();
            if (titulo != null && thumbnail != null) {
                return new VideoInfoDTO(titulo, thumbnail);
            }

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
        return null;
    }

}
