import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        String[] liste = {"Deku", "All Might", "Bakugo", "Tsuyu", "Ochaco"};
        ArrayList<String> result = new ArrayList<>();
        
        for (int i = 0; i < liste.length; i++) {
            result.add(0, liste[i]);
        }
        
        System.out.println(result);
    }
}
