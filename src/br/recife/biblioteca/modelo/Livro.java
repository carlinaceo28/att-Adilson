package src.br.recife.biblioteca.modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Classe que representa um livro físico da biblioteca.
 * 
 * - Herda de Recurso (herança)
 * - Possui composição: cada Livro contém Capítulos que só existem dentro dele
 */
public class Livro extends Recurso {

    private String autor;
    private List<Capitulo> capitulos = new ArrayList<>();

    public Livro(int id, String titulo, int anoPublicacao, String autor) {
        super(id, titulo, anoPublicacao);
        setAutor(autor);
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        if (autor == null || autor.isBlank())
            throw new IllegalArgumentException("Autor inválido.");
        this.autor = autor;
    }

    /**
     * Composição: Capítulo só existe dentro de um Livro.
     */
    public class Capitulo {
        private int numero;
        private String titulo;
        private int paginas;

        private Capitulo(int numero, String titulo, int paginas) {
            if (numero <= 0) throw new IllegalArgumentException("Número inválido.");
            if (titulo == null || titulo.isBlank()) throw new IllegalArgumentException("Título do capítulo inválido.");
            if (paginas <= 0) throw new IllegalArgumentException("Quantidade de páginas inválida.");
            this.numero = numero;
            this.titulo = titulo;
            this.paginas = paginas;
        }

        public int getNumero() { return numero; }
        public String getTitulo() { return titulo; }
        public int getPaginas() { return paginas; }

        @Override
        public String toString() {
            return String.format("Capítulo %d: %s (%d páginas)", numero, titulo, paginas);
        }
    }

    public void adicionarCapitulo(int numero, String titulo, int paginas) {
        capitulos.add(new Capitulo(numero, titulo, paginas));
    }

    public List<Capitulo> getCapitulos() {
        // retorna lista somente leitura (encapsulamento)
        return Collections.unmodifiableList(capitulos);
    }

    @Override
    public double calcularMulta(long diasAtraso) {
        if (diasAtraso <= 0) return 0.0;
        // Multa simples: R$1,00 por dia de atraso
        return diasAtraso * 1.0;
    }

    @Override
    public String toString() {
        return super.toString() + " | Autor: " + autor;
    }
}