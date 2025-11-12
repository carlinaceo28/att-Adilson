package src.br.recife.biblioteca.modelo;

/**
 * Classe que representa uma revista física.
 * 
 * Possui uma carência de dias antes da multa começar a contar.
 */
public class Revista extends Recurso {

    private int edicao;
    private int carenciaDias = 2; // carência padrão de 2 dias sem multa

    public Revista(int id, String titulo, int anoPublicacao, int edicao) {
        super(id, titulo, anoPublicacao);
        setEdicao(edicao);
    }

    public int getEdicao() {
        return edicao;
    }

    public void setEdicao(int edicao) {
        if (edicao <= 0)
            throw new IllegalArgumentException("Edição inválida.");
        this.edicao = edicao;
    }

    public int getCarenciaDias() {
        return carenciaDias;
    }

    public void setCarenciaDias(int carenciaDias) {
        if (carenciaDias < 0) throw new IllegalArgumentException("Carência inválida.");
        this.carenciaDias = carenciaDias;
    }

    @Override
    public double calcularMulta(long diasAtraso) {
        if (diasAtraso <= carenciaDias) return 0.0;
        return (diasAtraso - carenciaDias) * 0.5; // R$0,50 por dia após carência
    }

    @Override
    public String toString() {
        return super.toString() + " | Edição: " + edicao;
    }
}