import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print(" rentre un nombre : ");
        int nombreDepart = scanner.nextInt();
        
        int nombre = nombreDepart;
        while (true) {
            if (nombre % 7 == 0) {
                System.out.println(" le nombre divisible par est : " + nombre);
                break;
            }
            nombre++;
        }
        
        scanner.close();
    }
}

