
import java.util.ArrayList;

public class Cliente extends Pessoa {
    //ATRIBUTO ADCIONAL
    private ArrayList<Venda> historicoCompras;
    //CONSTRUTOR
    public Cliente(String nome, String cpf, Endereco endereco) {
        super(nome, cpf, endereco);
        this.historicoCompras = new ArrayList<Venda>();
    }
    //METODO PARA ADICIONAR COMPRA
    public void adicionarCompra(Venda venda){
        historicoCompras.add(venda);
    }
    //METODO PARA LISTAR COMPRAS 
    public void listarCompras(){
        System.out.println("Historico de compras de "+getNome()+":");
        if(historicoCompras.isEmpty()){
            System.out.println("Nenhuma compra registrada.");
    }else{
        for (Venda venda : historicoCompras){
            System.out.println (venda.exibirDetalhes());
        }  
      }
   }
    //METODO EXIBIR DETALHES 
    public String exibirDetalhes(){
return super.exibirDetalhes() + ", Numero de compras: "+historicoCompras.size();
}
}
