package Literalura.demo.Service;

import com.fasterxml.jackson.databind.ObjectMapper;

import Literalura.demo.DTO.GutendexAuthor;
import Literalura.demo.DTO.GutendexBook;
import Literalura.demo.DTO.GutendexResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@Service
public class GutendexClient {
    
    private final HttpClient httpClient = HttpClient.newHttpClient();
    private final ObjectMapper objectMapper = new ObjectMapper();
    
    @Autowired
    private LivrosService livrosService;
    
    @Autowired
    private AutorService autorService;

    public Livros buscarPorTituloComAutor(String titulo) throws Exception {
        String url = "https://gutendex.com/books?search=" + titulo.replace(" ", "%20");
        
        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(url))
            .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        
        GutendexResponse apiResponse = objectMapper.readValue(response.body(), GutendexResponse.class);
        
        if (apiResponse.getResults() != null && !apiResponse.getResults().isEmpty()) {
            GutendexBook book = apiResponse.getResults().get(0);
            GutendexAuthor author = book.getAuthors().get(0);
            
            Livros livro = new Livros(
                book.getTitle(),
                author.getName(),
                book.getLanguages(),
                book.getDownloadCount()
            );
            
            Autor autor = new Autor(
                author.getName(),
                author.getBirthYear(),
                author.getDeathYear(),
                livro
            );
            
            autorService.salvarAutor(autor);
            return livro;
        }
        return null;
    }
}
