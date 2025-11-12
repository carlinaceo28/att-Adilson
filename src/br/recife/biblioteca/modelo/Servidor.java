package src.br.recife.biblioteca.modelo;

/**
 * Representa um servidor público (funcionário) cadastrado.
 * 
 * - Prazo: 28 dias
 * - Multa: R$0,50 por dia (menor, por ser servidor)
 */
public class Servidor extends Usuario {

    public Servidor(int id, String nome, String documento) {
        super(id, nome, documento);
    }

    @Override
    public int prazoDiasPadrao() {
        return 28;
    }

    @Override
    public double fatorMulta() {
        return 0.5; // valor reduzido
    }
}
