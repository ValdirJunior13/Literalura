package Literalura.demo.Author;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class GutendexAuthor {
    private String name;
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
