package src.br.recife.biblioteca.modelo;

/**
 * Classe abstrata que representa um usuário da biblioteca.
 * 
 * Pilares de OO:
 * - Abstração: não é instanciada diretamente, apenas por subclasses.
 * - Encapsulamento: atributos privados com validações.
 * - Herança: servirá de base para Aluno, Servidor e Visitante.
 */
public abstract class Usuario {

    private int id;
    private String nome;
    private String documento;

    public Usuario(int id, String nome, String documento) {
        setId(id);
        setNome(nome);
        setDocumento(documento);
    }

    // ======= Encapsulamento =======
    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id <= 0)
            throw new IllegalArgumentException("O ID deve ser positivo.");
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.isBlank())
            throw new IllegalArgumentException("O nome não pode ser vazio.");
        this.nome = nome;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        if (documento == null || documento.isBlank())
            throw new IllegalArgumentException("Documento inválido.");
        this.documento = documento;
    }

    // ======= Métodos abstratos (polimorfismo) =======
    public abstract int prazoDiasPadrao();

    public abstract double fatorMulta();

    @Override
    public String toString() {
        return String.format("%s - %s (%s)", getClass().getSimpleName(), nome, documento);
    }
}