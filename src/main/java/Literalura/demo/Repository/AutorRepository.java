package Literalura.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import Literalura.demo.Model.Autor;

@Repository
public interface AutorRepository extends JpaRepository<Autor, Long> {
    List<Autor> findByAnoNascimentoLessThanEqualAndAnoFalecimentoGreaterThanEqual(
            Integer anoNascimento, Integer anoFalecimento);
    
    List<Autor> findByAnoNascimentoLessThanEqualAndAnoFalecimentoIsNull(Integer ano);
    List<Autor> findAllByOrderByNomeAsc();
}
