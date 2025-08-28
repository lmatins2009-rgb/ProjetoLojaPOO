
import java.util.ArrayList;

public class Estoque {
//ATRIBUTOS

    private ArrayList estoqueCamisetas;
    private ArrayList estoqueCalcas;
//CONSTRUTOR

    public Estoque() {
        this.estoqueCalcas = new ArrayList();
        this.estoqueCamisetas = new ArrayList();
    }
//METODO PARA ADICIONAR CAMISETA

    public void adicionarCamisetas(Camiseta camiseta) {
        estoqueCamisetas.add(camiseta);
        System.out.println("Camiseta " + camiseta.getNome() + " adicionar ao estoque");
    }

//METODO PARA ADICIONAR CALCA
    public Camiseta buscarCamisetaPorNome(String nome) {
        for (Camiseta c : estoqueCamisetas) {
            if (c.getNome().equalsIgnoreCase(nome)) {

                return c;
            }
        }
        return null;
    }

//METODO PARA CONSULTAR ESTQUE CAMISETAS
    public void consultarEstoqueCamiseta() {
        System.out.println("---- Estoque de camisetas ----");
        if (estoqueCamisetas.isEmpty()) {
            System.out.println("Nenhuma camiseta em estoque.");
        } else {
            for (Camiseta c : estoqueCamisetas) {
                System.out.println(c.exibirDetalhes());
            }
        }
    }

//METODE PARA REPOR ESTOQUE CAMISETA
    public void reporEstoqueCamiseta(String nome, int quantidade) {
        Camiseta c = buscarCamisetaPorNome(nome);
        if (c != null) {
            c.reporEstoque(quantidade);
        } else {
            System.out.println("Camiseta não encontrada no estoque.");
        }
    }

    Calca buscarCalcaPorNome(String nome) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    void consultarEstoqueCalca() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    void reporEstoqueCalca(String nome, int quantidade) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
