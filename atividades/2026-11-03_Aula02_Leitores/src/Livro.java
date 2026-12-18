/**
 * Livro é um ItemBiblioteca e acrescenta o autor.
 * Use super(titulo). Não copie título nem disponibilidade para esta classe.
 */
public class Livro extends ItemBiblioteca {
    private String autor;

    public Livro(String titulo, String autor) {
        super(titulo);
        if (autor == null || autor.isBlank()) {
            throw new IllegalArgumentException("Autor obrigatório");
        }
        this.autor = autor;
    }

    public String getAutor() {
        return autor;
    }

    @Override
    public String descricao() {
        return "Livro: " + getTitulo() + " | Autor: " + autor;
    }
}
