import java.util.Scanner;

public class Desafio {
     public static void main(String[] args){
        String nome ="Bruce Wayne";
        String tipoConta = "Corrente";
        double saldo = 1599.99;

        System.out.println("*************************");
        System.out.println("\nNome do cliente: " + nome);
        System.out.println("Tipo conta: " + tipoConta);
        System.out.println("Saldo Atual: " + saldo);   
        System.out.println("*************************");
        
        int opcao = 0;
       String menu =
        "*** Digite sua opção ***\n" +
        "1 - Consultar saldo\n" +
        "2 - Transferir valor\n" +
        "3 - Receber valor\n" +
        "4 - Sair\n";

        Scanner leitura = new Scanner(System.in);

        while (opcao != 4){
            System.out.println(menu);
            opcao = leitura.nextInt();

            if (opcao == 1){
                System.out.println("O saldo atualizado é " + saldo);
            } else if (opcao == 2) {
                     System.out.println("Qual o valor que deseja transferir");
                     double valor = leitura.nextDouble();
                     if (valor > saldo) {
                        System.out.println("Não há saldo para realizar a transferência!");
                     } else{
                        saldo = saldo - valor;
                        System.out.println("Novo saldo: " + saldo);
                     }

            } else if (opcao == 3){
                System.out.println("Valor recebido: ");
                double valor = leitura.nextDouble();
                saldo += valor;
                System.out.println("Novo saldo: " + saldo);
            } else if (opcao !=4) {
                System.out.println("Opção inválida!1");
            }

        } 

     }
}