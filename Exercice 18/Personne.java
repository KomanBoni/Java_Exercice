
public class Personne {
    
    private String nom;
    private int age;
    
    
    public Personne(String nom, int age) {
        this.nom = nom;
        this.age = age;
    }
    
  
    public void presenter() {
        System.out.println("Je m'appelle " + nom + " et j'ai " + age + " ans.");
    }
}


class Main {
    
    public static void main(String[] args) {
        
        Personne personne1 = new Personne("Deku", 18);
        
        
        Personne personne2 = new Personne("Bakugo", 20);
        
        
        personne1.presenter();
        personne2.presenter();
    }
}

