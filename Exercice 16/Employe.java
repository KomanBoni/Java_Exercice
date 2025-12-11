public class Employe {
    
    private String nom, prenom;
    private double salaire;
    
    // 3 Constructeurs
    public Employe() {}
    
    public Employe(String n, String p) {
        nom = n;
        prenom = p;
    }
    
    public Employe(String n, String p, double s) {
        nom = n;
        prenom = p;
        salaire = s;
    }
    
    // Méthodes pour afficher les informations
    public void afficher() {
        System.out.println("Nom : " + nom + ", Prénom : " + prenom + ", Salaire : " + salaire);
    }
}

/** Teste la classe Employe */
class TestEmploye {
    
    public static void main(String[] args) {
        Employe Em1 = new Employe("Dupond", "Pascal");
        Employe Em2 = new Employe("Durand", "Jacques", 12000);
        
        System.out.println("Employé 1 :");
        Em1.afficher();
        
        System.out.println("Employé 2 :");
        Em2.afficher();
    }
}

