package src.br.recife.biblioteca.modelo;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Representa um empréstimo de um recurso para um usuário.
 * 
 * Agrega um Recurso e um Usuario (ambos podem existir fora do empréstimo).
 */
public class Emprestimo {

    private Recurso recurso;
    private Usuario usuario;
    private LocalDate dataEmprestimo;
    private LocalDate dataPrevistaDevolucao;
    private LocalDate dataDevolucao;

    public Emprestimo(Recurso recurso, Usuario usuario) {
        if (!recurso.isDisponivel()) {
            throw new IllegalStateException("Recurso já emprestado!");
        }

        this.recurso = recurso;
        this.usuario = usuario;
        this.dataEmprestimo = LocalDate.now();
        this.dataPrevistaDevolucao = dataEmprestimo.plusDays(usuario.prazoDiasPadrao());

        recurso.setDisponivel(false); // marca o recurso como emprestado
    }

    // ========= Métodos principais =========

    public void devolver() {
        if (dataDevolucao != null) {
            throw new IllegalStateException("Recurso já devolvido!");
        }
        this.dataDevolucao = LocalDate.now();
        recurso.setDisponivel(true);
    }

    public boolean estaAtrasado() {
        LocalDate dataFinal = (dataDevolucao != null) ? dataDevolucao : LocalDate.now();
        return dataFinal.isAfter(dataPrevistaDevolucao);
    }

    public double calcularMulta() {
        if (!estaAtrasado()) return 0.0;
        long diasAtraso = ChronoUnit.DAYS.between(dataPrevistaDevolucao, LocalDate.now());
        return recurso.calcularMulta(diasAtraso) * usuario.fatorMulta();
    }

    // ========= Getters =========
    public Recurso getRecurso() { return recurso; }
    public Usuario getUsuario() { return usuario; }
    public LocalDate getDataEmprestimo() { return dataEmprestimo; }
    public LocalDate getDataPrevistaDevolucao() { return dataPrevistaDevolucao; }
    public LocalDate getDataDevolucao() { return dataDevolucao; }

   @Override
public String toString() {
    String usuarioNome = (usuario != null) ? usuario.getNome() : "—";
    String recursoTitulo = (recurso != null) ? recurso.getTitulo() : "—";
    String dataEmp = (dataEmprestimo != null) ? dataEmprestimo.toString() : "—";
    String dataPrev = (dataPrevistaDevolucao != null) ? dataPrevistaDevolucao.toString() : "—";
    String dataDev = (dataDevolucao != null) ? dataDevolucao.toString() : "—";

    return String.format(
        "Empréstimo → Usuário: %s | Recurso: %s | Em: %s | Prevista: %s | Devolução: %s",
        usuarioNome, recursoTitulo, dataEmp, dataPrev, dataDev
    );
}
}
