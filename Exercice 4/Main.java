import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
       
        System.out.print("Entrez un nombre : ");
        int nombre = scanner.nextInt();
        
        if (nombre % 2 == 0) {
            System.out.print("Le nombre est pair");
        } else {
            System.out.print("Le nombre est impair");
        }
        
        scanner.close();
    }
}
