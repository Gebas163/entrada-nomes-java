import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        String nome1;
        String nome2;

        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o primeiro nome: ");
        nome1 = scanner.nextLine();

        System.out.println("Digite o segundo nome: ");
        nome2 = scanner.nextLine();

        System.out.println("Nome 1: " + nome1);
        System.out.println("Nome 2: " + nome2);

    }
}