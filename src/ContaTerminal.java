import java.util.Scanner;

public class ContaTerminal {
    public static void main(String[] args){
        //Importo o Scanner
        Scanner sc = new Scanner(System.in);
        
        //Faz uma pergunta ao usuario e espera uma entrada do usuário
        System.out.println("Por favor, digite o número da conta!");
        int numeroConta = sc.nextInt();

        //Faz uma pergunta ao usuario e espera uma entrada do usuário
        System.out.println("Por favor, digite o número da Agência!");
        String agencia = sc.next();

        //Limpa o buffer do Scanner
        sc.nextLine();

        //Faz uma pergunta ao usuario e espera uma entrada do usuário
        System.out.println("Por favor, digite o nome do cliente!");
        String nomeCliente = sc.nextLine();
        
        //Faz uma pergunta ao usuario e espera uma entrada do usuário
        System.out.println("Deposite um valor inicial: ");
        double saldo = sc.nextDouble();

        //Exibe a resposta final
        System.out.println("Olá " + nomeCliente + ", obrigado por criar uma conta em nosso banco, sua agência é "+ agencia + ", conta "+ numeroConta + " e seu saldo é R$" +saldo + " já disponível para saque");

        //Fecha o Scanner
        sc.close();
    }
}
