import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

       
        System.out.print("Entrez le premier nombre : ");
        int a = scanner.nextInt();

        System.out.print("Entrez le deuxième nombre : ");
        int b = scanner.nextInt();

      
        int produit = a * b;

        
        System.out.println("Le produit est : " + produit);

        scanner.close();
    }
}