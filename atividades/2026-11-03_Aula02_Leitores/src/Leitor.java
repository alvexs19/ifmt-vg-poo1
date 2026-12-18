import java.util.ArrayList;

/**
 * Leitor da biblioteca. Complete os TODO a partir do UML da ficha.
 * O leitor guarda as referências dos itens que estão com ele (associação).
 */
public class Leitor {
    // Constante: todo leitor pode ficar com no máximo 2 itens.
    public static final int LIMITE = 2;

    private String nome;
    private ArrayList<ItemBiblioteca> emprestados;

    public Leitor(String nome) {
       if (nome == null || nome.isBlank()) {
           throw new IllegalArgumentException("Nome Obrigatório");
       }
       this.nome = nome;
       this.emprestados = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public int quantidadeEmprestados() {
       return emprestados.size();
    }

    public boolean pegar(ItemBiblioteca item) {
        if (emprestados.size() >= LIMITE) {
        return false;
    }
        if (!item.emprestar()) {
            return false;
        }
        emprestados.add(item);
        return true;
    }
    
    public boolean devolver(ItemBiblioteca item) {
        if (!emprestados.contains(item)) {
            return false;
        }
        emprestados.remove(item);
        item.devolver();
        return true;
    }

    public String listarEmprestados() {
        String texto = nome + " está com:";
        for (ItemBiblioteca item : emprestados) {
            texto = texto + "\n- " + item.descricao();
        }
        return texto;  
    }
}
