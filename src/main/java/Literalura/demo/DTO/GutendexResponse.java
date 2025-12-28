package Literalura.demo.DTO;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonAlias;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class GutendexResponse {
    private List<GutendexBook> results;

    public List<GutendexBook> getResults() { return results; }
    public void setResults(List<GutendexBook> results) { this.results = results; }
}
