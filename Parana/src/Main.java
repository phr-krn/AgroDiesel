import java.util.ArrayList;
import java.util.Scanner;

public class Main {
  public static void main(String[] args){    
    limparTerminal();

    System.out.println("----------------------------------------------------");
    System.out.println("------Iniciando o programa Agro Diesel Service------");
    System.out.println("----------------------------------------------------\n\n");

    //Lista que vai guardar cadastrados no sistema
    ArrayList<Cliente> clientes = new ArrayList<Cliente>();
    ArrayList<Carro> carros = new ArrayList<Carro>();
    
    //Scanner responsável por pegar as informações que o usuário stá digitando no terminal
    Scanner scanner = new Scanner(System.in);

    int opcao = 0;

    while (opcao != 5) {
      imprimirMenu();
      
      try{
        opcao = Integer.parseInt(scanner.nextLine());
      } catch(NumberFormatException e){
        System.out.println("Erro: Por favor, digite um número válido.");
        continue;
      }

      switch (opcao) {
        case 1:
          clientes.add(cadastrarCliente(scanner));
          System.out.println("\nCliente cadastrado com sucesso!");
          break;

        case 2:
          carros.add(cadastrarCarro(scanner));
          System.out.println("\nCarro cadastrado com sucesso!");
          break;
        
        case 3:
            listarTodosCarros(carros);
          break;
        
        case 4:
            listarTodosClientes(clientes);
          break;
        
        case 5:
          System.out.println("\nSaindo do programa. Até logo!");
          break;

        default:
          System.out.println("Opção inválida! Por favor, tente novamente.");
          break;
      }

    }
  }

  private static Cliente cadastrarCliente(Scanner scanner){
    System.out.println("\n\n---------> Cadastrar cliente <---------");
    System.out.print("Digite o nome do cliente: ");
    String nome = scanner.nextLine();
    System.out.print("Digite o endereço do cliente: ");
    String endereco = scanner.nextLine();
    System.out.print("Digite o telefone do cliente: ");
    String telefone = scanner.nextLine();

    return new Cliente(nome, endereco, telefone);
  }

  private static Carro cadastrarCarro(Scanner scanner){
    System.out.println("\n\n-----------> Cadastrar carro <-----------");
    System.out.print("Digite a marca do carro: ");
    String marca = scanner.nextLine();
    System.out.print("Digite o modelo do carro: ");
    String modelo = scanner.nextLine();
    System.out.print("Digite a placa do carro: ");
    String placa = scanner.nextLine();
    System.out.print("Digite o ano do carro: ");
    int ano = Integer.parseInt(scanner.nextLine());

    return new Carro(marca, modelo, placa, ano);
  }

  private static void listarTodosClientes(ArrayList<Cliente> clientes){
    System.out.println("\n\n-----> Listar clientes cadastrados <-----");
    if(!clientes.isEmpty()){
      for(Cliente cliente : clientes){
        cliente.exibirInformacoesCliente();
      }
    } else {
      System.out.println("Nenhum cliente cadastrado.");
    }
  }

    private static void listarTodosCarros(ArrayList<Carro> carros){
    System.out.println("\n\n-----> Listar carros cadastrados <-----");
    if(!carros.isEmpty()){
      for(Carro carro : carros){
        carro.exibirInformacoesCarro();
      }
    } else {
      System.out.println("Nenhum carro cadastrado.");
    }
  }



  private static void imprimirMenu(){
    System.out.println("\n\n###############-> MENU <-###############");
    System.out.println("1. Cadastrar um cliente");
    System.out.println("2. Cadastrar um carro");
    System.out.println("3. Listar todos os carros");
    System.out.println("4. Listar todos os clientes");
    System.out.println("5. Fechar o programa");
    System.out.print("\nEscolha uma opção: ");
  }

  private static void limparTerminal() {
    try {
      if (System.getProperty("os.name").toLowerCase().contains("windows")) {
        // Executa 'cls' no Windows
        new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
      } else {
          // Executa 'clear' no Linux/macOS
          new ProcessBuilder("clear").inheritIO().start().waitFor();
      }
    } catch (Exception e) {}
  }
}
