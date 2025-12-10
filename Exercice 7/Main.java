import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
    
        Scanner scanner = new Scanner(System.in);
        System.out.print("Entrez un mot ou ce que vous voulez : ");
        String word = scanner.nextLine().toLowerCase();
        
        int Voyelles = 0;
        String voyelles = "aeiouy";
        
        for (int i = 0; i < word.length(); i++) {
          
            if (word.charAt(i) != ' ') {
                if (voyelles.indexOf(word.charAt(i)) != -1) {   
                    Voyelles++;
                }
            }
        }
        
        System.out.println("Nombre de voyelles : " + Voyelles);
        
        
        scanner.close();
    }
}
