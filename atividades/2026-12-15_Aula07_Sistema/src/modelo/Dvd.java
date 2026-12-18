package modelo;

public class Dvd extends ItemBiblioteca {
    private int duracaoMinutos;

    public Dvd(String titulo, int duracaoMinutos) {
        super(titulo);
        if (duracaoMinutos <= 0) {
            throw new IllegalArgumentException("Duração deve ser positiva");
        }
        this.duracaoMinutos = duracaoMinutos;
    }

    public int getDuracaoMinutos() {
        return duracaoMinutos;
    }

    @Override
    public String descricao() {
        return "DVD: " + getTitulo() + " | Duração: " + duracaoMinutos + " min";
    }
}
