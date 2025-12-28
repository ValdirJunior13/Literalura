package Literalura.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.util.Scanner;

@SpringBootApplication
public class LiteraluraApplication implements CommandLineRunner {
@Autowired
private LivrosService livrosService;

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
            System.out.println("2. Listar todos");
            System.out.println("3. Listar por idioma");
            System.out.println("4. Estatísticas por idioma");
            System.out.println("0. Sair");
            
            System.out.print("Escolha: ");
            int opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1 -> buscarLivro();
                case 2 -> listarTodos();
                case 3 -> listarPorIdioma();
                case 4 -> estatisticas();
                case 0 -> System.exit(0);
            }
        }
    }

    private void buscarLivro() {
        System.out.print("Título: ");
        String titulo = scanner.nextLine();
        try {
            Livros livro = gutendexClient.buscarPorTitulo(titulo);
            if (livro != null) {
                livrosService.adicionarLivro(livro);
                System.out.println("✅ Livro salvo: " + livro.getTitulo());
            }
        } catch (Exception e) {
            System.out.println("❌ Erro: " + e.getMessage());
        }
    }

    private void listarTodos() {
        livrosService.listarTodos().forEach(System.out::println);
    }

    private void listarPorIdioma() {
        System.out.print("Idioma (en/pt): ");
        String idioma = scanner.nextLine();
        livrosService.listarPorIdioma(idioma).forEach(System.out::println);
    }

    private void estatisticas() {
        System.out.print("Idioma: ");
        String idioma = scanner.nextLine();
        System.out.println("Livros em " + idioma + ": " + 
                          livrosService.contarPorIdioma(idioma));
    }
}
