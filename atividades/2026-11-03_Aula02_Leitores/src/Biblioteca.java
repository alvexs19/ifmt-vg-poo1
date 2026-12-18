import java.util.ArrayList;

/**
 * Biblioteca com o seu acervo. Complete os TODO a partir do UML da ficha.
 * A lista do acervo nasce vazia no construtor.
 */
public class Biblioteca {
    private String nome;
    private ArrayList<ItemBiblioteca> acervo;

    public Biblioteca(String nome) {
       if (nome == null || nome.isBlank()) {
           throw new IllegalArgumentException("Nome obrigatório");
        }
        this.nome = nome;
        this.acervo = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public void adicionar(ItemBiblioteca item) {
        if (item == null) {
            throw new IllegalArgumentException("Item obrigatório");
        }
        acervo.add(item);
    }

    public int quantidadeItens() {
       return acervo.size();
    }

    public int contarDisponiveis() {
        int total = 0;
        for (ItemBiblioteca item : acervo) {
            if (item.isDisponivel()) {
                total++; 
            }
        }
        return total;
    }

    public ItemBiblioteca buscarPorTitulo(String titulo) {
        for (ItemBiblioteca item : acervo) {
            if (item.getTitulo().equalsIgnoreCase(titulo)){
               return item;
            }
        }
        return null;
    }

    public String relatorio() {
        String texto = nome;
        for (ItemBiblioteca item : acervo) {
            if (item.isDisponivel()) {
                texto = texto + "\n[disponivel] " + item.descricao();
            } else {
                texto = texto + "\n [emprestado] " + item.descricao();
            }
        }
        return texto;
    }
}