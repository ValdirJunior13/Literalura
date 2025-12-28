

package Literalura.demo.Model; 
import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "livros")
@JsonIgnoreProperties(ignoreUnknown = true)
public class Livros {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JsonAlias("title")
    @Column(nullable = false)
    private String titulo;

    @JsonAlias("languages")
    @ElementCollection
    private List<String> linguas;

    @JsonAlias({"download_count", "downloadCount"})
    private Integer downloadCount;

    @Column(length = 500)
    private String autor; 

    // Construtores
    public Livros() {}

    public Livros(String titulo, String autor, List<String> linguas, Integer downloadCount) {
        this.titulo = titulo;
        this.autor = autor;
        this.linguas = linguas;
        this.downloadCount = downloadCount;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }

    public List<String> getLinguas() { return linguas; }
    public void setLinguas(List<String> linguas) { this.linguas = linguas; }

    public Integer getDownloadCount() { return downloadCount; }
    public void setDownloadCount(Integer downloadCount) { this.downloadCount = downloadCount; }
}
