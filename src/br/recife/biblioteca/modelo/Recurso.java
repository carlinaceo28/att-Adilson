package src.br.recife.biblioteca.modelo;

public abstract class Recurso {

    private int id;
    private String titulo;
    private int anoPublicacao;
    private boolean disponivel;

    public Recurso(int id, String titulo, int anoPublicacao) {
        setId(id);
        setTitulo(titulo);
        setAnoPublicacao(anoPublicacao);
        this.disponivel = true;
    }

    // ======== Encapsulamento (getters e setters com validação) ========
    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("O ID deve ser positivo.");
        }
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("O título não pode ser vazio.");
        }
        this.titulo = titulo;
    }

    public int getAnoPublicacao() {
        return anoPublicacao;
    }

    public void setAnoPublicacao(int anoPublicacao) {
        if (anoPublicacao <= 0) {
            throw new IllegalArgumentException("Ano de publicação inválido.");
        }
        this.anoPublicacao = anoPublicacao;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    // ======== Método concreto (comum a todas as subclasses) ========
    public String getDescricao() {
        return String.format("%s (%d) - %s",
                titulo,
                anoPublicacao,
                disponivel ? "Disponível" : "Emprestado");
    }

    // ======== Método abstrato (obrigatório para subclasses) ========
    public abstract double calcularMulta(long diasAtraso);

    @Override
    public String toString() {
        return getDescricao();
    }
}