package Literalura.demo.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Literalura.demo.Repository.LivrosRepository;

import java.util.List;

@Service
public class LivrosService { 
    @Autowired
    private LivrosRepository livrosRepository;

    public void adicionarLivro(Livros livro) {
        livrosRepository.save(livro);
    }

    public List<Livros> listarTodos() {
        return livrosRepository.findAll();
    }

    public List<Livros> buscarPorTitulo(String titulo) {
        return livrosRepository.findByTituloContainingIgnoreCase(titulo);
    }

    public List<Livros> listarPorIdioma(String idioma) {
        return livrosRepository.findByLinguasContaining(idioma);
    }

    public long contarPorIdioma(String idioma) {
        return livrosRepository.countByLinguasContaining(idioma);
    }
}
