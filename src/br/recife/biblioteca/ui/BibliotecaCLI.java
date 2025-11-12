package src.br.recife.biblioteca.ui;

import src.br.recife.biblioteca.modelo.*;
import src.br.recife.biblioteca.servico.Biblioteca;
import java.util.Scanner;

/**
 * Classe responsável por exibir um menu de linha de comando (CLI)
 * para interação com o sistema de biblioteca.
 */
public class BibliotecaCLI {

    private Biblioteca biblioteca;
    private Scanner scanner;

    public BibliotecaCLI() {
        biblioteca = new Biblioteca();
        scanner = new Scanner(System.in);
        carregarDadosIniciais(); // cria alguns dados de exemplo
    }

    public static void main(String[] args) {
        BibliotecaCLI app = new BibliotecaCLI();
        app.executar();
    }

    private void executar() {
        int opcao;
        do {
            exibirMenu();
            opcao = lerOpcao();

            try {
                switch (opcao) {
                    case 1 -> cadastrarUsuario();
                    case 2 -> cadastrarRecurso();
                    case 3 -> emprestarRecurso();
                    case 4 -> devolverRecurso();
                    case 5 -> listarRecursos();
                    case 6 -> listarUsuarios();
                    case 7 -> biblioteca.imprimirRelatorioEmprestimos();
                    case 8 -> biblioteca.imprimirRelatorioAtrasos();
                    case 0 -> System.out.println("Encerrando o sistema...");
                    default -> System.out.println("Opção inválida!");
                }
            } catch (Exception e) {
                System.out.println("⚠️ Erro: " + e.getMessage());
            }

        } while (opcao != 0);
    }

    private void exibirMenu() {
        System.out.println("\n=== Biblioteca Cidadã ===");
        System.out.println("1 - Cadastrar usuário");
        System.out.println("2 - Cadastrar recurso");
        System.out.println("3 - Realizar empréstimo");
        System.out.println("4 - Devolver recurso");
        System.out.println("5 - Listar recursos");
        System.out.println("6 - Listar usuários");
        System.out.println("7 - Relatório de empréstimos");
        System.out.println("8 - Relatório de atrasos");
        System.out.println("0 - Sair");
        System.out.print("Escolha uma opção: ");
    }

    private int lerOpcao() {
        while (!scanner.hasNextInt()) {
            System.out.print("Digite um número válido: ");
            scanner.next();
        }
        return scanner.nextInt();
    }

    // ========== CRUD DE USUÁRIOS ==========

    private void cadastrarUsuario() {
        System.out.println("1 - Aluno | 2 - Servidor | 3 - Visitante");
        int tipo = lerOpcao();
        System.out.print("ID: ");
        int id = scanner.nextInt(); scanner.nextLine();
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Documento: ");
        String doc = scanner.nextLine();

        Usuario usuario;
        switch (tipo) {
            case 1 -> usuario = new Aluno(id, nome, doc);
            case 2 -> usuario = new Servidor(id, nome, doc);
            case 3 -> usuario = new Visitante(id, nome, doc);
            default -> throw new IllegalArgumentException("Tipo inválido.");
        }

        biblioteca.adicionarUsuario(usuario);
        System.out.println("✅ Usuário cadastrado com sucesso!");
    }

    // ========== CRUD DE RECURSOS ==========

    private void cadastrarRecurso() {
        System.out.println("1 - Livro | 2 - Revista | 3 - Mídia Digital");
        int tipo = lerOpcao();

        System.out.print("ID: ");
        int id = scanner.nextInt(); scanner.nextLine();
        System.out.print("Título: ");
        String titulo = scanner.nextLine();
        System.out.print("Ano de publicação: ");
        int ano = scanner.nextInt(); scanner.nextLine();

        Recurso recurso;
        switch (tipo) {
            case 1 -> {
                System.out.print("Autor: ");
                String autor = scanner.nextLine();
                Livro livro = new Livro(id, titulo, ano, autor);

                // adiciona capítulos (composição)
                System.out.print("Quantos capítulos? ");
                int qtd = scanner.nextInt(); scanner.nextLine();
                for (int i = 1; i <= qtd; i++) {
                    System.out.print("Título do capítulo " + i + ": ");
                    String tituloCap = scanner.nextLine();
                    System.out.print("Páginas: ");
                    int pags = scanner.nextInt(); scanner.nextLine();
                    livro.adicionarCapitulo(i, tituloCap, pags);
                }
                recurso = livro;
            }
            case 2 -> {
                System.out.print("Edição: ");
                int ed = scanner.nextInt();
                recurso = new Revista(id, titulo, ano, ed);
            }
            case 3 -> {
                System.out.print("Tamanho (MB): ");
                double tam = scanner.nextDouble(); scanner.nextLine();
                System.out.print("Tipo de arquivo (ex: pdf, mp3): ");
                String tipoArquivo = scanner.nextLine();
                recurso = new MidiaDigital(id, titulo, ano, tam, tipoArquivo);
            }
            default -> throw new IllegalArgumentException("Tipo inválido.");
        }

        biblioteca.adicionarRecurso(recurso);
        System.out.println("✅ Recurso cadastrado com sucesso!");
    }

    // ========== EMPRÉSTIMO / DEVOLUÇÃO ==========

    private void emprestarRecurso() {
        System.out.print("ID do recurso: ");
        int idRecurso = scanner.nextInt();
        System.out.print("ID do usuário: ");
        int idUsuario = scanner.nextInt();
        scanner.nextLine();

        Emprestimo emp = biblioteca.registrarEmprestimo(idRecurso, idUsuario);
        System.out.println("✅ Empréstimo realizado: " + emp);
    }

    private void devolverRecurso() {
        System.out.print("ID do recurso: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        biblioteca.registrarDevolucao(id);
        System.out.println("✅ Devolução registrada!");
    }

    // ========== RELATÓRIOS ==========

    private void listarRecursos() {
        System.out.println("\n=== Recursos Cadastrados ===");
        biblioteca.listarRecursos().forEach(System.out::println);
    }

    private void listarUsuarios() {
        System.out.println("\n=== Usuários Cadastrados ===");
        biblioteca.listarUsuarios().forEach(System.out::println);
    }

    // ========== DADOS DE TESTE INICIAIS ==========

    private void carregarDadosIniciais() {
        Usuario aluno = new Aluno(1, "Carlos", "123");
        Usuario servidor = new Servidor(2, "Marina", "456");
        Usuario visitante = new Visitante(3, "João", "789");

        biblioteca.adicionarUsuario(aluno);
        biblioteca.adicionarUsuario(servidor);
        biblioteca.adicionarUsuario(visitante);

        Livro livro = new Livro(10, "Java para Iniciantes", 2020, "J. Silva");
        livro.adicionarCapitulo(1, "Introdução", 20);
        livro.adicionarCapitulo(2, "Orientação a Objetos", 35);
        livro.adicionarCapitulo(3, "Herança e Polimorfismo", 25);

        Revista revista = new Revista(11, "Ciência Hoje", 2023, 5);
        MidiaDigital midia = new MidiaDigital(12, "História do Recife", 2022, 50.5, "pdf");

        biblioteca.adicionarRecurso(livro);
        biblioteca.adicionarRecurso(revista);
        biblioteca.adicionarRecurso(midia);
    }
}
