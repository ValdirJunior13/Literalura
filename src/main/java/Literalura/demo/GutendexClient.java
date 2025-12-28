package Literalura.demo;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class GutendexClient {
    private final HttpClient httpClient = HttpClient.newHttpClient();
    private final ObjectMapper objectMapper = new ObjectMapper();

    public Livros buscarPorTitulo(String titulo) throws Exception {
        String url = "https://gutendex.com/books?search=" + titulo.replace(" ", "%20");
        
        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(url))
            .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        
        GutendexResponse apiResponse = objectMapper.readValue(response.body(), GutendexResponse.class);
        
        if (apiResponse.getResults() != null && !apiResponse.getResults().isEmpty()) {
            GutendexBook book = apiResponse.getResults().get(0);
            return new Livros(
                book.getTitle(),
                book.getAuthors().get(0).getName(),
                List.of(book.getLanguages().get(0)),
                book.getDownloadCount()
            );
        }
        return null;
    }
}
