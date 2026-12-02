import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Teste de Git e GitHub ===");
        System.out.print("Escreve o teu nome: ");
        String nome = scanner.nextLine();

        System.out.println("Olá, " + nome + "! O teu ambiente Java + Git está a funcionar.");
        
        scanner.close();
    }
}