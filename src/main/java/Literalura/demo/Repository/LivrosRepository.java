package Literalura.demo.Repository;
import Literalura.demo.Model.Livros; 
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface LivrosRepository extends JpaRepository<Livros, Long> {

    List<Livros> findByTituloContainingIgnoreCase(String titulo);
    List<Livros> findByLinguasContaining(String idioma);
    long countByLinguasContaining(String idioma);
    List<Livros> findAllByOrderByDownloadCountDesc();
}
