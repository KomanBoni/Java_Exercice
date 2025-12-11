public class CompteBancaire {
    
    private String numero;
    private String titulaire;
    private double solde;
    
    public CompteBancaire(String numero, String titulaire, double soldeInitial) {
        this.numero = numero;
        this.titulaire = titulaire;
        this.solde = soldeInitial;
    }
    
    public void deposer(double montant) {
        if (montant > 0) {
            solde = solde + montant;
            System.out.println("Dépôt de " + montant + " € effectué.");
        } else {
            System.out.println("Attention le montant doit être positif.");
        }
    }
    
    public void retirer(double montant) {
        if (montant > 0) {
            if (solde >= montant) {
                solde = solde - montant;
                System.out.println("Retrait de " + montant + " € effectué.");
            } else {
                System.out.println("Attention le solde est insuffisant.");
            }
        } else {
            System.out.println("Attention le montant doit être positif.");
        }
    }
    
    public void afficherInfos() {
        System.out.println("Num : " + numero);
        System.out.println("Titu : " + titulaire);
        System.out.println("Solde : " + solde + " €");
    }
}


class Main {
    
    public static void main(String[] args) {
        CompteBancaire compte = new CompteBancaire("234567890", "Deku", 1000.0);
        
        System.out.println("Info");
        compte.afficherInfos();
        System.out.println();
        
        System.out.println("Operations");
        compte.deposer(300);
        compte.retirer(300);
        compte.deposer(200);
        compte.retirer(200); 
        System.out.println();
        
        System.out.println("Infos finales");
        compte.afficherInfos();
    }
}

