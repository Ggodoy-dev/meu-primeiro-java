import java.util.Scanner;

public class Desafio {
    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);
        // Solicita o nome do usuário
        System.out.println("Digite seu nome: ");
        String nome = sc.nextLine();

        // Solicita o tipo da sua conta
        System.out.println("Digite o tipo da sua conta: ");
        String tipoConta = sc.nextLine();

        //Solicita o Saldo inicial
        System.out.println("Digite seu Saldo: ");
        double saldoInicial = sc.nextDouble();

        // Informações Iniciais
        System.out.println("**************************************************************");
        System.out.println("Dados inicias do cliente: ");
        System.out.println("\nNome:          " + nome);
        System.out.println("Tipo conta:    " +  tipoConta);
        System.out.println("Saldo inicial: R$ " + saldoInicial);
        System.out.println("**************************************************************");

 int opcao = 0;
        String menu = """
                \n*** Escolha uma opção ***
                
                1 - Consultar Saldo 
                2 - Receber Valor
                3 - Transferir Valor
                4 - Sair 
                """;
        while (opcao != 4){
            System.out.println(menu);
            System.out.println("Digite a opção desejada: ");
        opcao = sc.nextInt();

        if (opcao == 1){
            System.out.println("Seu saldo é: " + saldoInicial);}

        else if (opcao == 2) {
            System.out.println("Digite o valor que vai receber: ");
            double saldoAreceber = sc.nextDouble();
             saldoInicial += saldoAreceber;
            System.out.println("\nSeu saldo atualizado é: R$" + saldoInicial);}

        else if (opcao == 3) {
            System.out.println("Digite o valor que deseja transferir: ");
            double valorTransfe = sc.nextDouble();
                    if(valorTransfe > saldoInicial){
                        System.out.println("\nValor insuficiente para transferencia");

                    }else
                        saldoInicial -= valorTransfe;;
            System.out.println("\nSeu saldo atualizado é: R$" + saldoInicial);
        }

        else if (opcao == 4) {
            System.out.println("Saindo...");
            return;}
        else{
            System.out.println("Digite uma opção válida");
        }

        }
            }







}
