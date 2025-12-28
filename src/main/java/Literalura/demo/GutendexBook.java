package Literalura.demo;
import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class GutendexBook {
    @JsonAlias("title")
    private String title;
    
    @JsonAlias("download_count")
    private Integer downloadCount;
    
    private List<GutendexAuthor> authors;
    private List<String> languages;
    
    // Getters
    public String getTitle() { return title; }
    public List<GutendexAuthor> getAuthors() { return authors; }
    public List<String> getLanguages() { return languages; }
    public Integer getDownloadCount() { return downloadCount; }
}
