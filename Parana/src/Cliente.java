public class Cliente{

  private String nome;
  private String endereco;
  private String telefone; 


  public Cliente(String nome, String endereco, String telefone){
    this.nome = nome;
    this.endereco = endereco;
    this.telefone = telefone;
   }

  
  public void exibirInformacoesCliente() {
    System.out.printf(" ---> Nome: %s | Endereço: %s | Telefone: %s |\n", this.nome, this.endereco, this.telefone);
  }


    public String getNome() {
    return this.nome;
    }
    public String getEndereco() {
    return this.endereco;
    }
    public String getTelefone() {
    return this.telefone;
    }
  



    public void setNome(String nome) {
    this.nome = nome;
    }
    public void setEndereco(String endereco) {
    this.endereco = endereco;
    }
    public void setTelefone(String telefone) {
    this.telefone = telefone;
    }

}