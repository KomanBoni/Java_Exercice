import java.util.HashMap;

public class Main {
    public static void main(String[] args) {
        HashMap<String, Integer> pirate = new HashMap<>();
        
        
        pirate.put("bœuf", 1);
        pirate.put("muscle", 2);
        
        for (String cle : pirate.keySet()) {
            System.out.println(cle + " : " + pirate.get(cle));
        }
    }
}
