public class Calca extends Produto{

public Calca(String nome, double preco, String tamanho, int quantidadeEstoque) {
super(nome, preco, tamanho, quantidadeEstoque);
}
//EXIBIR DETALHES
public String exibirDetalhes(){
return "Calca: "+super.exibirDetalhes();
}

    void adicionarCalca(Calca calca) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }


}