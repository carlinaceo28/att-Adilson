package src.br.recife.biblioteca.testes;

import src.br.recife.biblioteca.modelo.*;
import src.br.recife.biblioteca.servico.Biblioteca;

/**
 * Classe para executar testes manuais do sistema da Biblioteca.
 * 
 * Substitui o uso do JUnit 5 (sem dependências externas).
 */
public class TesteManual {

    public static void main(String[] args) {

        System.out.println("===== TESTES MANUAIS - BIBLIOTECA CIDADÃ =====\n");

        // 1️⃣ Teste de prazos padrão por tipo de usuário
        Usuario aluno = new Aluno(1, "Carlos", "111");
        Usuario servidor = new Servidor(2, "Marina", "222");
        Usuario visitante = new Visitante(3, "João", "333");

        System.out.println("→ Teste 1: Prazos padrão por tipo de usuário");
        System.out.println("Aluno: " + aluno.prazoDiasPadrao() + " dias (esperado 14)");
        System.out.println("Servidor: " + servidor.prazoDiasPadrao() + " dias (esperado 28)");
        System.out.println("Visitante: " + visitante.prazoDiasPadrao() + " dias (esperado 7)");
        System.out.println();

        // 2️⃣ Teste de cálculo de multa
        Recurso livro = new Livro(10, "Java Avançado", 2024, "Autor X");
        double multa = livro.calcularMulta(5);
        System.out.println("→ Teste 2: Multa para Livro com 5 dias de atraso = " + multa + " (esperado 5.0)");
        System.out.println();

        // 3️⃣ Teste de composição (Capítulos em Livro)
        Livro livro2 = new Livro(11, "Programação OO", 2023, "Autor Y");
        livro2.adicionarCapitulo(1, "Introdução", 20);
        livro2.adicionarCapitulo(2, "Encapsulamento", 30);
        System.out.println("→ Teste 3: Livro com capítulos");
        livro2.getCapitulos().forEach(System.out::println);
        System.out.println("Total de capítulos: " + livro2.getCapitulos().size() + " (esperado 2)");
        System.out.println();

        // 4️⃣ Teste de empréstimo e devolução
        Biblioteca bib = new Biblioteca();
        bib.adicionarUsuario(aluno);
        bib.adicionarRecurso(livro);
        Emprestimo e = bib.registrarEmprestimo(10, 1);
        System.out.println("Empréstimo criado: " + e);

        System.out.println("→ Teste 4: Empréstimo realizado");
        System.out.println("Recurso disponível após empréstimo? " + livro.isDisponivel() + " (esperado false)");

        bib.registrarDevolucao(10);
        System.out.println("Recurso disponível após devolução? " + livro.isDisponivel() + " (esperado true)");
        System.out.println();

        // 5️⃣ Teste de exceção ao emprestar item já emprestado
        System.out.println("→ Teste 5: Empréstimo duplicado deve lançar exceção");
        try {
            bib.registrarEmprestimo(10, 1);
            bib.registrarEmprestimo(10, 1); // erro esperado
            System.out.println("❌ Falhou: não lançou exceção!");
        } catch (Exception ex) {
            System.out.println("✅ Exceção capturada corretamente: " + ex.getMessage());
        }

        System.out.println("\n===== FIM DOS TESTES =====");
    }
}
