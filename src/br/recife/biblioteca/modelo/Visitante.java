package src.br.recife.biblioteca.modelo;

/**
 * Representa um visitante eventual.
 * 
 * - Prazo: 7 dias
 * - Multa: R$1,50 por dia (maior, pois não é membro fixo)
 */
public class Visitante extends Usuario {

    public Visitante(int id, String nome, String documento) {
        super(id, nome, documento);
    }

    @Override
    public int prazoDiasPadrao() {
        return 7;
    }

    @Override
    public double fatorMulta() {
        return 1.5; // multa mais alta
    }
}
