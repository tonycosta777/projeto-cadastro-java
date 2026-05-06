import java.util.Scanner;

public class formulario {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Seja Bem-vindo!");

        System.out.println("Digite seu nome completo:");
        String nome = scanner.nextLine();

        System.out.println("Digite seu CPF:");
        String cpf = scanner.nextLine();

        System.out.println("Estado civil:");
        String ec = scanner.nextLine();

        System.out.println("Digite sua idade:");
        int idade = scanner.nextInt();

        System.out.println("Digite seu peso:");
        double peso = scanner.nextDouble();

        System.out.println("Digite sua altura:");
        double altura = scanner.nextDouble();



        scanner.close();

        System.out.println("Seu nome é " + nome + ". CPF:" + cpf + ". Idade: " + idade + ". Peso:" + peso + ". Altura:" + altura +". E vc é " + ec +".");
    }
}