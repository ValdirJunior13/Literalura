package Literalura.demo.DTO; 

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

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public List<GutendexAuthor> getAuthors() { return authors; }
    public void setAuthors(List<GutendexAuthor> authors) { this.authors = authors; }
    
    public List<String> getLanguages() { return languages; }
    public void setLanguages(List<String> languages) { this.languages = languages; }
    
    public Integer getDownloadCount() { return downloadCount; }
    public void setDownloadCount(Integer downloadCount) { this.downloadCount = downloadCount; }
}
