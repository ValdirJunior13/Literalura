package Literalura.demo.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Literalura.demo.Repository.AutorRepository;

import java.util.List;

@Service
public class AutorService {
    @Autowired
    private AutorRepository autorRepository;

    public List<Autor> listarTodos() {
        return autorRepository.findAllByOrderByNomeAsc();
    }

    public List<Autor> autoresVivosEmAno(Integer ano) {
        if (ano == null || ano < 0 || ano > 2100) {
            return List.of();
        }
        return autorRepository.findByAnoNascimentoLessThanEqualAndAnoFalecimentoGreaterThanEqual(ano, ano);
    }

    public void salvarAutor(Autor autor) {
        autorRepository.save(autor);
    }
}
