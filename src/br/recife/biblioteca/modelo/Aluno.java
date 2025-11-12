package src.br.recife.biblioteca.modelo;

/**
 * Representa um aluno cadastrado na biblioteca.
 * 
 * - Prazo: 14 dias
 * - Multa: R$1,00 por dia
 */
public class Aluno extends Usuario {

    public Aluno(int id, String nome, String documento) {
        super(id, nome, documento);
    }

    @Override
    public int prazoDiasPadrao() {
        return 14;
    }

    @Override
    public double fatorMulta() {
        return 1.0; // R$1,00 por dia de atraso
    }
}
