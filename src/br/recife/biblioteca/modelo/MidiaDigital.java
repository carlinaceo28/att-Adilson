package src.br.recife.biblioteca.modelo;

/**
 * Classe que representa mídias digitais (PDF, áudio, etc.).
 * 
 * Tem regra de multa diferenciada: 80% do valor normal.
 */
public class MidiaDigital extends Recurso {

    private double tamanhoMB;
    private String tipoArquivo;

    public MidiaDigital(int id, String titulo, int anoPublicacao, double tamanhoMB, String tipoArquivo) {
        super(id, titulo, anoPublicacao);
        setTamanhoMB(tamanhoMB);
        setTipoArquivo(tipoArquivo);
    }

    public double getTamanhoMB() {
        return tamanhoMB;
    }

    public void setTamanhoMB(double tamanhoMB) {
        if (tamanhoMB <= 0)
            throw new IllegalArgumentException("Tamanho inválido.");
        this.tamanhoMB = tamanhoMB;
    }

    public String getTipoArquivo() {
        return tipoArquivo;
    }

    public void setTipoArquivo(String tipoArquivo) {
        if (tipoArquivo == null || tipoArquivo.isBlank())
            throw new IllegalArgumentException("Tipo de arquivo inválido.");
        this.tipoArquivo = tipoArquivo;
    }

    @Override
    public double calcularMulta(long diasAtraso) {
        if (diasAtraso <= 0) return 0.0;
        // Multa 20% menor
        return diasAtraso * 0.8;
    }

    @Override
    public String toString() {
        return super.toString() + " | Arquivo: " + tipoArquivo + " (" + tamanhoMB + " MB)";
    }
}
