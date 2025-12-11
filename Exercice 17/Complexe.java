
public class Complexe {
    
    private double reel, imaginaire;
    
    
    public Complexe(double a, double b) {
        reel = a;
        imaginaire = b;
    }
    
    
    public Complexe somme(Complexe autre) {
        return new Complexe(reel + autre.reel, imaginaire + autre.imaginaire);
    }
    
    public Complexe produit(Complexe autre) {
        return new Complexe(reel * autre.reel - imaginaire * autre.imaginaire,
                           reel * autre.imaginaire + imaginaire * autre.reel);
    }
    
   
    public Complexe conjugue() {
        return new Complexe(reel, -imaginaire);
    }
    
    public String toString() {
        return imaginaire >= 0 ? reel + " + " + imaginaire + "i" : reel + " - " + Math.abs(imaginaire) + "i";
    }
}

class TestComplexe {
    public static void main(String[] args) {
        Complexe z1 = new Complexe(3, 2);
        Complexe z2 = new Complexe(1, -4);
        System.out.println("z1 = " + z1);
        System.out.println("z2 = " + z2);
        System.out.println("Somme : " + z1.somme(z2));
        System.out.println("Produit : " + z1.produit(z2));
        System.out.println("Conjugué de z1 : " + z1.conjugue());
    }
}

