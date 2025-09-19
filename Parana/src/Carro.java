public class Carro {

  private String marca;
  private String modelo;
  private String placa;
  private int ano;


  public Carro(String marca, String modelo, String placa, int ano){
    //this é sinalizando ao compilador java que essa váriavel é o atributo da class, e não a váriavel de entrada da função.
    this.marca = marca;
    this.modelo = modelo;
    this.placa = placa;
    this.ano = ano;
   
  }

  //Métodos: São funções que definem os comportamentos/ações que um objeto pode realizar.
  public void exibirInformacoesCarro() {
    System.out.printf(" ---> Marca: %s | Modelo: %s | placa: %s | Ano: %d\n", this.marca, this.modelo, this.placa, this.ano);
  }

  // MÉTODOS DE ACESSO (GETTERS "get" e SETTERS "set"):
  // Para permitir que outras classes leiam ou modifiquem os atributos privados de forma
  // controlada, nós fornecemos métodos públicos.

  /**
   * Getter para o atributo 'nome'. Retorna o nome do animal.
   * @return o nome do animal
   */
    public String getMarca() {
    return this.marca;
    }
    public String getModelo() {
    return this.modelo;
    }
    public String getPlaca() {
    return this.placa;
    }
    public int getAno() {
    return this.ano;
   }



    public void setMarca(String marca) {
    this.marca = marca;
    }
    public void setModelo(String modelo) {
    this.modelo = modelo;
    }
    public void setPlaca(String placa) {
    this.placa = placa;
    }
    public void setAno(int ano) {
    this.ano = ano;
    }
}