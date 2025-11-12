package src.br.recife.biblioteca.servico;

import src.br.recife.biblioteca.modelo.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Classe responsável por gerenciar a Biblioteca.
 * 
 * - Agregação: contém listas de Usuario e Recurso (podem existir fora da biblioteca)
 * - Controle de empréstimos e devoluções
 * - Geração de relatórios
 */
public class Biblioteca {

    private List<Usuario> usuarios = new ArrayList<>();
    private List<Recurso> recursos = new ArrayList<>();
    private List<Emprestimo> emprestimos = new ArrayList<>();

    // ========== MÉTODOS DE USUÁRIO ==========

    public void adicionarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    public void removerUsuario(int id) {
        usuarios.removeIf(u -> u.getId() == id);
    }

    public List<Usuario> listarUsuarios() {
        return Collections.unmodifiableList(usuarios);
    }

    public Optional<Usuario> buscarUsuarioPorId(int id) {
        return usuarios.stream()
                .filter(u -> u.getId() == id)
                .findFirst();
    }

    // ========== MÉTODOS DE RECURSO ==========

    public void adicionarRecurso(Recurso recurso) {
        recursos.add(recurso);
    }

    public void removerRecurso(int id) {
        recursos.removeIf(r -> r.getId() == id);
    }

    public List<Recurso> listarRecursos() {
        return Collections.unmodifiableList(recursos);
    }

    public Optional<Recurso> buscarRecursoPorId(int id) {
        return recursos.stream()
                .filter(r -> r.getId() == id)
                .findFirst();
    }

    public List<Recurso> listarDisponiveis() {
        return recursos.stream()
                .filter(Recurso::isDisponivel)
                .collect(Collectors.toList());
    }

    public List<Recurso> listarEmprestados() {
        return recursos.stream()
                .filter(r -> !r.isDisponivel())
                .collect(Collectors.toList());
    }

    // ========== MÉTODOS DE EMPRÉSTIMO ==========

    public Emprestimo registrarEmprestimo(int idRecurso, int idUsuario) {
        Recurso recurso = buscarRecursoPorId(idRecurso)
                .orElseThrow(() -> new IllegalArgumentException("Recurso não encontrado."));
        Usuario usuario = buscarUsuarioPorId(idUsuario)
                .orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado."));

        Emprestimo emprestimo = new Emprestimo(recurso, usuario);
        emprestimos.add(emprestimo);
        return emprestimo;
    }

    public void registrarDevolucao(int idRecurso) {
        Emprestimo emprestimo = emprestimos.stream()
                .filter(e -> e.getRecurso().getId() == idRecurso && e.getDataDevolucao() == null)
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("Empréstimo não encontrado."));

        emprestimo.devolver();
    }

    public List<Emprestimo> listarEmprestimos() {
        return Collections.unmodifiableList(emprestimos);
    }

    public List<Emprestimo> listarEmprestimosEmAndamento() {
        return emprestimos.stream()
                .filter(e -> e.getDataDevolucao() == null)
                .collect(Collectors.toList());
    }

    public List<Emprestimo> listarEmprestimosAtrasados() {
        return emprestimos.stream()
                .filter(Emprestimo::estaAtrasado)
                .collect(Collectors.toList());
    }

    public List<Emprestimo> historicoPorUsuario(int idUsuario) {
        return emprestimos.stream()
                .filter(e -> e.getUsuario().getId() == idUsuario)
                .collect(Collectors.toList());
    }

    // ========== RELATÓRIOS SIMPLES ==========

    public void imprimirRelatorioEmprestimos() {
        System.out.println("===== Empréstimos Atuais =====");
        listarEmprestimosEmAndamento().forEach(System.out::println);
    }

    public void imprimirRelatorioAtrasos() {
        System.out.println("===== Empréstimos em Atraso =====");
        listarEmprestimosAtrasados().forEach(e -> {
            double multa = e.calcularMulta();
            System.out.println(e + " | Multa atual: R$ " + multa);
        });
    }
}
