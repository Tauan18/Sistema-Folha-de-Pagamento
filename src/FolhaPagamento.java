import java.util.Scanner;
import java.util.ArrayList;
import java.util.Locale;


public class FolhaPagamento {

    // Variavel Global e constante de sálario dos funcionários
   final  static double salarioFixoFuncionario = 2000.0;

    public static void main(String[] args){
        ArrayList<Funcionario> funcionarios =  new ArrayList<>();
        Scanner entrada = new Scanner(System.in);
        Locale.setDefault(Locale.US);

        int opcao;

        // Laço de Repetição, onde tratará de repetir o menu e o programa.
      do{
          opcao = menuRegistroFuncionario(entrada);

          // Estrutuda de condição em swtich para as opções numericas do menu
          switch (opcao){
              case 1:
                  System.out.println("Opção 1.");
                registrarFuncionarioPadrao(entrada, funcionarios);// Chama o metodo de registrar funcionario
                  break;
              case 2:
                  System.out.println("Opção 2.");
                    registrarFuncionarioComissionado(entrada, funcionarios);
                  break;
              case 3:
                  System.out.println("Opção 3.");
                  registrarFuncionarioDeProducao(entrada, funcionarios);
                  break;
              case 4:
                      System.out.println("Opcão 4.");
                      gerarFolhaPagamento(funcionarios);
                  break;
              case 0:
                  System.out.println("Encerrando...");
                  break;
              default:
                  System.out.println("Opção inválida");
          }
      } while (opcao != 0);
        entrada.close();
    }
    public static int menuRegistroFuncionario(Scanner entrada){
        System.out.println("\n Menu De Funcionários");
        System.out.println("\n 1- Cadastrar Funcionário Padrão");
        System.out.println("2- Cadastrar Funcionário Comissionado");
        System.out.println("3- Cadastrar Funcionário Produção");
        System.out.println("4- Gerar Folha de pagamento");
        System.out.println("0- Sair do Programa");
        System.out.print("Opção: ");
        int opcao = entrada.nextInt();
        return opcao;
    }
    // ArrayList para registro de funcionarios
    public static class Funcionario {

        int registroID;
        String nome;
        String tipoFuncionario;
        final double salario = salarioFixoFuncionario;
        double extras;
        double comissao;
        double bonusProdutividade;

    }

    // Valida se o ID informado já está cadastrado.
    // Retorna true caso exista e false caso não exista.
    public static boolean idExiste(ArrayList<Funcionario> funcionarios, int registroID) {
        for (Funcionario funcionario : funcionarios) {
            if (funcionario.registroID == registroID) {
                return true;
            }
        }
        return false;
    }

    // Método para registrar um funcionário padrão
    public static void registrarFuncionarioPadrao (Scanner entrada, ArrayList<Funcionario> funcionarios){
        Funcionario f1 = new Funcionario(); // Cria o array funcionario
        System.out.println("Dados do Fucionário Padrão:");

        System.out.print("\n Número de Registro (ID): ");
        f1.registroID = entrada.nextInt();// Recebe o ID do funcionario e armazena no arraylist
        entrada.nextLine();

        // Repetição para prender o usuário no menu de registro se o ID for negativo
        while (f1.registroID < 0) {
            System.out.println("ID inválido.");
            System.out.print(" Número de Registro (ID): ");
            f1.registroID = entrada.nextInt();
            entrada.nextLine();
        }

        System.out.print("Nome do Funcionário: ");
        f1.nome = entrada.nextLine();// Mesma coisa do id, mas com o nomes

        //Adiciona no ArrayList se ID retornar diferente de True
       if(!idExiste(funcionarios, f1.registroID)){
           f1.tipoFuncionario = "Funcionário Padrão";
           funcionarios.add(f1);
           System.out.println("Funcionário Cadastrado com Sucesso!");
       } else {
           System.out.println("ID já cadastrado!");
       }
    }

    // Método para registrar um funcionário Comissionado
    public static void registrarFuncionarioComissionado(Scanner entrada, ArrayList<Funcionario> funcionarios){
        Funcionario f1 = new Funcionario(); // Cria o array funcionario
        System.out.println("Dados do Fucionário Comissionado:");

        System.out.print("Número de Registro (ID): ");
        f1.registroID = entrada.nextInt(); // Recebe o ID do funcionario e armazena no arraylist
        entrada.nextLine();

        // Repetição para prender o usuário no menu de registro se o ID for negativo
        while (f1.registroID < 0) {
            System.out.println("ID inválido.");
            System.out.print(" Número de Registro (ID): ");
            f1.registroID = entrada.nextInt();
            entrada.nextLine();
        }

        System.out.print("Nome do Funcionário: ");
        f1.nome = entrada.nextLine(); // Mesma coisa do id, mas com o nomes
        System.out.println("Valor de vendas: ");
        double vendas = entrada.nextDouble(); // Recebe o valor das vendas totais que o funcionario vendeu
        System.out.println("Percentual de comissão: ");
        double percentualComissao = comissaoVendas(entrada, vendas); // Recebe o quanto de porcentagem o funcionário vai receber do valor total que vendeu no mês e faz o calculo no metodo
        f1.comissao = percentualComissao;


        // Verifica se vendas e percentual receberam numeros negativos.
        // Interrompe a ação se caso a respostar for true
        if (vendas < 0 || percentualComissao < 0){
            System.out.println("Erro de número de vendas ou percentual errado");
        } else {

            //Adiciona no ArrayList se ID retornar diferente de True
        if(!idExiste(funcionarios, f1.registroID)){
            f1.tipoFuncionario = "Funcionário Comissionado";
            funcionarios.add(f1);
            System.out.println("Funcionário Cadastrado com Sucesso!");
        } else {
            System.out.println("ID já cadastrado!");
        }}
    }

    // metodo que recebe valor de vendas e percentual de comissão
    public static double comissaoVendas (Scanner entrada, double vendas){
        entrada.useLocale(Locale.US); // Para receber dados em formato decimal US: "."
        double percentual = entrada.nextDouble();

        // Calcula comissão final com os dois valores
        double comissao = (vendas * percentual) / 100;
        return comissao;
    }

    // Método de registro de funcionário de Produção
    public static void registrarFuncionarioDeProducao(Scanner entrada, ArrayList<Funcionario> funcionarios){
        Locale.setDefault(Locale.US);
        Funcionario f1 = new Funcionario(); // Cria o array funcionario
        System.out.println("\n Dados do Fucionário:");


        System.out.print("Número de Registro (ID): ");
        f1.registroID = entrada.nextInt(); // Recebe o ID do funcionario e armazena no arraylist
        entrada.nextLine();

        // Repetição para Barrar continuação se o ID For negativo
        while (f1.registroID < 0) {
            System.out.println("ID inválido.");
            System.out.print(" Número de Registro (ID): ");
            f1.registroID = entrada.nextInt();
            entrada.nextLine();
        }

        System.out.print("Nome do Funcionário: ");
        f1.nome = entrada.nextLine(); // Mesma coisa do ID, mas com o Nome
        System.out.print("Quantidade de Peças Produzidas: ");
        int quantidadeProduzida = entrada.nextInt();
        System.out.print("Valor por Peça: ");
        double valorPeca = valorPorProdutividade(entrada, quantidadeProduzida);
        f1.bonusProdutividade = valorPeca;

        if (quantidadeProduzida < 0 || valorPeca < 0){
            System.out.println("Numero de Quantidade de peças ou valor por peça inválido!");
        } else {
            if(!idExiste(funcionarios, f1.registroID)){
                f1.tipoFuncionario = "Funcionário de Produção";
                funcionarios.add(f1);
                System.out.println("Funcionário Cadastrado com Sucesso!");
            } else {
                System.out.println("ID já cadastrado!");
            }
        }

    }
    // Método Para o calculo de valor ganho por produtivdade para o funcionário de Produção
    public static double valorPorProdutividade (Scanner entrada, int quantidadeProduzida){
        entrada.useLocale(Locale.US); // Para receber dados em formato decimal US: "."
        double valorPeca = entrada.nextDouble();
        double bonusPorProdutiviade = (valorPeca * (double) quantidadeProduzida);
        return bonusPorProdutiviade;
    }

    public static void gerarFolhaPagamento(ArrayList<Funcionario> funcionarios){
        System.out.println("=== Folha de Pagamento ===");
        System.out.println("Funcionarios: " + funcionarios.size()); // Pega a quantidade de objetos guardados no ArrayList

        for (Funcionario  funcionario : funcionarios){// Pecorre as informações do ArrayList
            if (funcionario.tipoFuncionario.equals("Funcionário Padrão")) { //Busca tipo de funcionário Padrão
                System.out.println("\n Nome: " + funcionario.nome);
                System.out.println("Registro: " + funcionario.registroID);
                System.out.println("Tipo de Funcionário: " + funcionario.tipoFuncionario);
                System.out.println("Salário Fixo: " + funcionario.salario);
                System.out.println("Extras: " + funcionario.extras);
                System.out.println("Salário Final: " + funcionario.salario);
            }

            if (funcionario.tipoFuncionario.equals("Funcionário Comissionado")){//Busca tipo de funcionário Comissionado
                double salarioFinal = funcionario.salario + funcionario.comissao;
                System.out.println("\n Nome: " + funcionario.nome);
                System.out.println("Registro: " + funcionario.registroID);
                System.out.println("Tipo de Funcionário: " + funcionario.tipoFuncionario);
                System.out.println("Salário Fixo: " + funcionario.salario);
                System.out.println("Comissao: " + funcionario.comissao);
                System.out.println("Salario final: " + salarioFinal);
            }

            if (funcionario.tipoFuncionario.equals("Funcionário de Produção")) { //Busca tipo de funcionário de produção
                double salarioFinal = funcionario.salario + funcionario.bonusProdutividade;
                System.out.println("\n Nome: " + funcionario.nome);
                System.out.println("Registro: " + funcionario.registroID);
                System.out.println("Tipo de Funcionário: " + funcionario.tipoFuncionario);
                System.out.println("Salário Fixo: " + funcionario.salario);
                System.out.println("Bônus de Produtividade: " + funcionario.bonusProdutividade);
                System.out.println("Salario final: " + salarioFinal);
            }
        }
    }
}





