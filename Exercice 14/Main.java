import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Entrez une phrase : ");
        String phrase = scanner.nextLine();
        
        for (int i = 0; i < phrase.length(); i++) {
            if (phrase.charAt(i) == 'a' || phrase.charAt(i) == 'A') {
                System.out.println("Position : " + (i + 1));
                break;
            }
        }
        
        scanner.close();
    }
}

