package Literalura.demo; 

import Literalura.demo.Model.Livros;
import Literalura.demo.Model.Autor;
import Literalura.demo.Service.LivrosService;
import Literalura.demo.Service.AutorService;
import Literalura.demo.Service.GutendexClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import Literalura.demo.Service.AutorService;
import Literalura.demo.Service.GutendexClient;
import Literalura.demo.Service.LivrosService;

import java.util.List;
import java.util.Scanner;

@SpringBootApplication
public class LiteraluraApplication implements CommandLineRunner {
    
    @Autowired
    private LivrosService livrosService;
    
    @Autowired
    private AutorService autorService;
    
    @Autowired
    private GutendexClient gutendexClient;
    
    private final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        SpringApplication.run(LiteraluraApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        menu();
    }

    private void menu() {
        while (true) {
            System.out.println("\n=== CATÁLOGO LIVROS ===");
            System.out.println("1. Buscar livro por título");
            System.out.println("2. Listar todos os livros");
            System.out.println("3. Listar livros por idioma");
            System.out.println("4. Estatísticas por idioma");
            System.out.println("5. Listar autores");
            System.out.println("6. Autores vivos em ano X");
            System.out.println("0. Sair");
            
            System.out.print("Escolha: ");
            try {
                int opcao = Integer.parseInt(scanner.nextLine());
                
                switch (opcao) {
                    case 1 -> buscarLivro();
                    case 2 -> listarTodos();
                    case 3 -> listarPorIdioma();
                    case 4 -> estatisticas();
                    case 5 -> listarAutores();
                    case 6 -> autoresVivosAno();
                    case 0 -> {
                        System.out.println("Tchau!");
                        System.exit(0);
                    }
                    default -> System.out.println("Opção inválida!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Digite um número válido!");
            }
        }
    }

    private void buscarLivro() {
        System.out.print("Título do livro: ");
        String titulo = scanner.nextLine().trim();
        
        if (titulo.isEmpty()) {
            System.out.println("Título não pode estar vazio!");
            return;
        }
        
        try {
            Livros livro = gutendexClient.buscarPorTituloComAutor(titulo);
            if (livro != null) {
                livrosService.adicionarLivro(livro);
                System.out.println("Livro salvo: " + livro.getTitulo());
                System.out.println("Autor: " + livro.getAutor());
                System.out.println("Idioma: " + livro.getLinguas().get(0));
                System.out.println("Downloads: " + livro.getDownloadCount());
            } else {
                System.out.println("Nenhum livro encontrado para '" + titulo + "'");
            }
        } catch (Exception e) {
            System.out.println("Erro ao buscar: " + e.getMessage());
        }
    }

    private void listarTodos() {
        List<Livros> livros = livrosService.listarTodos();
        if (livros.isEmpty()) {
            System.out.println("Nenhum livro cadastrado.");
        } else {
            System.out.println("\nLIVROS (" + livros.size() + "):");
            livros.forEach(livro -> 
                System.out.println("- " + livro.getTitulo() + 
                    " | " + livro.getAutor() + 
                    " | " + livro.getLinguas().get(0) +
                    " | " + livro.getDownloadCount() + " downloads")
            );
        }
    }

    private void listarPorIdioma() {
        System.out.print("Idioma (ex: en, pt): ");
        String idioma = scanner.nextLine().trim().toLowerCase();
        
        if (idioma.isEmpty()) {
            System.out.println("Idioma não pode estar vazio!");
            return;
        }
        
        List<Livros> livros = livrosService.listarPorIdioma(idioma);
        if (livros.isEmpty()) {
            System.out.println("Nenhum livro em '" + idioma + "'");
        } else {
            System.out.println("\nLivros em " + idioma.toUpperCase() + " (" + livros.size() + "):");
            livros.forEach(l -> System.out.println("- " + l.getTitulo()));
        }
    }

    private void estatisticas() {
        System.out.print("Idioma (ex: en, pt): ");
        String idioma = scanner.nextLine().trim().toLowerCase();
        
        long quantidade = livrosService.contarPorIdioma(idioma);
        System.out.println("Livros em " + idioma.toUpperCase() + ": " + quantidade);
    }

    private void listarAutores() {
        List<Autor> autores = autorService.listarTodos();
        if (autores.isEmpty()) {
            System.out.println("Nenhum autor cadastrado.");
        } else {
            System.out.println("\nAUTORES (" + autores.size() + "):");
            autores.forEach(autor -> 
                System.out.println("- " + autor.getNome() + 
                    " (" + autor.getAnoNascimento() + 
                    (autor.getAnoFalecimento() != null ? "-" + autor.getAnoFalecimento() : "-vivo") + ")")
            );
        }
    }

    private void autoresVivosAno() {
        System.out.print("Ano (ex: 1900): ");
        try {
            int ano = Integer.parseInt(scanner.nextLine().trim());
            
            if (ano < 0 || ano > 2100) {
                System.out.println("Ano deve estar entre 0 e 2100!");
                return;
            }
            
            List<Autor> autoresVivos = autorService.autoresVivosEmAno(ano);
            
            if (autoresVivos.isEmpty()) {
                System.out.println("Nenhum autor vivo em " + ano);
            } else {
                System.out.println("\nAUTORES VIVOS EM " + ano + " (" + autoresVivos.size() + "):");
                autoresVivos.forEach(autor -> 
                    System.out.println("- " + autor.getNome() + 
                        " (" + autor.getAnoNascimento() + 
                        (autor.getAnoFalecimento() != null ? "-" + autor.getAnoFalecimento() : "-vivo") + ")")
                );
            }
        } catch (NumberFormatException e) {
            System.out.println("Digite um ano válido (ex: 1900)!");
        }
    }
}
