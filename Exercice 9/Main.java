import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        
        ArrayList<String> liste = new ArrayList<>();
        liste.add("chat");
        liste.add("éléphant");
        

        
        
        String plusLongue = "";
        for (String mot : liste) {
            if (mot.length() > plusLongue.length()) {
                plusLongue = mot;
            }
        }
        
        System.out.println(plusLongue);
    }
}
