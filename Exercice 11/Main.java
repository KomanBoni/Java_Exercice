import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int nombre;
        do {
            System.out.print(" nombre positif  : ");
            nombre = scanner.nextInt();
                
            if (nombre == 0) {
                System.out.println("Vous avez entré 0. Arrêt de la boucle.");
                break;
            }
            
            if (nombre < 0) {
                System.out.println("Le nombre est négatif. Veuillez réessayer.");
            }
        } while (nombre < 0);
        
        if (nombre > 0) {
            System.out.println("Merci ! Vous avez entré un nombre positif : " + nombre);
        }
        
        scanner.close();
    }
}

