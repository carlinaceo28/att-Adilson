package src.br.recife.biblioteca.modelo;

import java.time.LocalDate;

/**
 * Interface que define os comportamentos obrigatórios para itens que podem
 * ser emprestados.
 */
public interface Emprestavel {
    boolean emprestar(Usuario usuario);
    void devolver();
    LocalDate getDataPrevistaDevolucao();
}