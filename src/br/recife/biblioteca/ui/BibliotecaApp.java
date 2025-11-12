package src.br.recife.biblioteca.ui;

import src.br.recife.biblioteca.modelo.*;
import src.br.recife.biblioteca.servico.Biblioteca;

import java.util.List;

public class BibliotecaApp {

    public static void main(String[] args) {
        System.out.println("===== SIMULAÇÃO: BIBLIOTECA CIDADÃ =====\n");

        // 1) Criar biblioteca
        Biblioteca bib = new Biblioteca();

        // 2) Cadastrar usuários
        Usuario aluno = new Aluno(1, "Carlos", "111.222.333-44");
        Usuario servidor = new Servidor(2, "Adilson", "555.666.777-88");
        Usuario visitante = new Visitante(3, "João", "999.000.111-22");

        bib.adicionarUsuario(aluno);
        bib.adicionarUsuario(servidor);
        bib.adicionarUsuario(visitante);

        System.out.println("Usuários cadastrados:");
        for (Usuario u : bib.listarUsuarios()) {
            System.out.println(" - " + u);
        }
        System.out.println();

        // 3) Cadastrar recursos
        // NOTE: usa o construtor Livro(id, titulo, ano, autor) e adicionarCapitulo(...)
        Livro livro = new Livro(10, "Java Moderno", 2023, "Autor Exemplo");
        livro.adicionarCapitulo(1, "Introdução", 15);
        livro.adicionarCapitulo(2, "POO em Java", 20);
        livro.adicionarCapitulo(3, "Coleções e Streams", 25);

        Revista revista = new Revista(11, "Revista TI Hoje", 2024, 5); // id, título, ano, edicao
        MidiaDigital midia = new MidiaDigital(12, "Aprenda Java com Vídeos", 2023, 500.0, "mp4");

        bib.adicionarRecurso(livro);
        bib.adicionarRecurso(revista);
        bib.adicionarRecurso(midia);

        System.out.println("Recursos cadastrados:");
        for (Recurso r : bib.listarRecursos()) {
            System.out.println(" - " + r);
        }
        System.out.println();

        // 4) Empréstimo e devolução
        System.out.println("Realizando empréstimo do livro para o aluno...");
        Emprestimo empLivro = bib.registrarEmprestimo(10, 1); // recurso 10 para usuário 1
        System.out.println("Empréstimo criado: " + empLivro);

        System.out.println("\nTentando emprestar o mesmo livro novamente (deve falhar):");
        try {
            bib.registrarEmprestimo(10, 2);
            System.out.println("ERRO: deveria ter lançado exceção!");
        } catch (Exception ex) {
            System.out.println("❌ Erro esperado: " + ex.getMessage());
        }

        // Devolver o livro (usa o método registrarDevolucao(idRecurso) que você tem)
        System.out.println("\nDevolvendo o livro...");
        bib.registrarDevolucao(10);
        System.out.println("Livro devolvido. Disponibilidade: " + livro.isDisponivel());

        // Empréstimo de mídia digital
        System.out.println("\nRealizando empréstimo de mídia digital para visitante...");
        Emprestimo empMidia = bib.registrarEmprestimo(12, 3);
        System.out.println("Empréstimo criado: " + empMidia);

        // 5) Relatórios
        System.out.println("\nItens atualmente emprestados:");
        for (Recurso r : bib.listarEmprestados()) {
            System.out.println(" - " + r);
        }

        // Listar capítulos do livro (composição)
        System.out.println("\nCapítulos do livro '" + livro.getTitulo() + "':");
        List<Livro.Capitulo> capitulos = livro.getCapitulos(); // retorna List<Livro.Capitulo>
        for (Livro.Capitulo c : capitulos) {
            System.out.println("   * " + c);
        }

        System.out.println("\n===== FIM DA SIMULAÇÃO =====");
    }
}
