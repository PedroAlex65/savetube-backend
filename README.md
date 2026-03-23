# SaveTube API 🚀

API REST desenvolvida em **Java** com **Spring Boot** para realizar o download e processamento de vídeos e áudios do YouTube de forma automatizada.

## 🛠️ Tecnologias e Ferramentas
* **Java 17+**: Linguagem principal.
* **Spring Boot**: Framework para construção da API.
* **FFmpeg / yt-dlp**: Ferramentas de processamento de mídia (integração via ProcessBuilder).
* **Maven**: Gerenciamento de dependências.
* **Padrão MVC**: Organização de pacotes para maior escalabilidade.

## 📌 Funcionalidades
- [x] Extração de metadados de vídeos (Título, Thumbnails).
- [x] Download de vídeos em alta qualidade.
- [x] Conversão automática para formatos de áudio.
- [x] Logs estruturados para acompanhamento do processamento.

## 📁 Estrutura do Projeto
O projeto segue a estrutura padrão do Spring Boot, separando as responsabilidades:
* `Controller`: Endpoints da API.
* `Service`: Lógica de negócio e execução de comandos externos.
* `DTO`: Objetos de transferência de dados para requisições/respostas.

## 🚀 Como Executar
1. Clone o repositório:
   ```bash
   git clone [https://github.com/PedroAlex65/savetube-backend.git](https://github.com/PedroAlex65/savetube-backend.git)
