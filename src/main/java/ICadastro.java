public interface ICadastro {
    //CADASTRAR CONTRATOS
    
    //CADASTRAR CLIENTES 
    void cadastrarClientes(String nome, String cpf, String rua, String nimero, String bairro, String cidade, String estado, String cep);
    //CADASTRAR FUNCIONARIO
    void cadastrarFuncionario(String nome, String cpf, String rua, String nimero, String bairro, String cidade, String estado, String cep, String cargo, double salario);
    //CADASTRAR CAMISETA
    void cadastrarCamiseta(String nome, double preco, String tamanho, int quantidadeEstoque);
    //CADASTRAR CALCA
    void cadastrarCalca(String nome, double preco, String tamanho, int quantidadeEstoque);
}
