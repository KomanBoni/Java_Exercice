import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
       
        System.out.print("Entrez votre âge : ");
        int age = scanner.nextInt();
        
       
        if (age >= 6 && age <= 7) {
            System.out.println("Gamin");
        } else if (age >= 8 && age <= 9) {
            System.out.println("Pupille");
        } else if (age >= 10 && age <= 11) {
            System.out.println("Jeune");
        } else if (age >= 12) {
            System.out.println("Cadet");
        } else {
            System.out.println("Trop jeune");
        }
        
        scanner.close();
    }
}
