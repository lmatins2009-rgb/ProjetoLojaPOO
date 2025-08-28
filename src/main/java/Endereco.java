public class Endereco {
    //ATRIBUTOS 
    private String rua;
    private String numero;
    private String bairro;
    private String cidade;
    private String estado;
    private String cep;
    
    //CONSTRUTOR
    public Endereco(String rua, String numero, String bairro, String cidade, String estado, String estado1){
        this.rua = rua;
        this.numero=numero;
        this.estado=estado;
        this.cidade=cidade;
        this.bairro=bairro;
        this.cep=cep;
    }
    // GETTER E SETTER
    public String getRua(){return rua;}
    public void setRua(String rua){this.rua=rua;}
    public String getNumero(){return numero;}
    public void setNumero(String numero){this.numero=numero;}
    public String getBairro(){return bairro;}
    public void setBairro(String bairro){this.bairro=bairro;}
    public String getCidade(){return cidade;}
    public void setCidade(String cidade){this.cidade=cidade;}
    public String getEstado(){return estado;}
    public void setEstado(String estado){this.estado=estado;}
    public String getCep(){return cep;}
    public void setCep(String cep){this.cep=cep;}
            
    
    //MÉTODO PARA EXIBIR INFORMAÇÕES 
    public String exibirDetalhe(){
        return "Rua: "+rua+", No: "+numero+", Bairro: "+bairro+", Cidade: "+cidade+", Estado: "+estado+", Cep: "+cep;
    }

    
}
