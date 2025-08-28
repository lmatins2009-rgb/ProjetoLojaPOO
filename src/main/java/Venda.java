import java.time.LocalDateTime;

public class Venda {
    //ATRIBUTOS
    private Cliente cliente;
    private Funcionario funcionario;
    //ADICIONAR PRODUTO DEPOIS
    private LocalDateTime data;
    private double total;
    
    //CONSTRUTOR
    public Venda(Cliente cliente, Funcionario funcionario){
        this.cliente = cliente;
        this.funcionario = funcionario;
        //ADD DEPOIS
        this.data = LocalDateTime.now();
        this.total = 0.0;
    }
    //METODOS GETTER PARA TOTAL CLIENTE E FUNCIONARIO
    public double getTotal(){
        return total;
    }
    public Cliente getCliente(){
        return cliente;
    }
    public Funcionario getFuncionario(){
        return funcionario;
    }
    //CRIAR DEPOIS METODO PARA ADICIONAR PRODUTOS 
    
    //CRIAR DEPOIS METODOS PARA FINALIZAR A VENDA 
    
    //METODO EXIBIR DETALHES 
    public String exibirDetalhes(){
        return "incompleto";
    }

    void finalizarVenda() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    void adicionarCamiseta(Camiseta camiseta, int qtd) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
