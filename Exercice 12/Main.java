import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Entrez une limite  : ");
        int limite = scanner.nextInt();
        
        int puissance = 1;
        for (int i = 0; ; i++) {
            if (puissance > limite) {
                System.out.println("La première puissance de 2 dépassant " + limite + " est : " + puissance);
                break;
            }
            puissance *= 2;
        }
        
        scanner.close();
    }
}

