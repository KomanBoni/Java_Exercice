public class Main {
    public static void main(String[] args) {
        
        Complexe z1 = new Complexe(3, 4);
        System.out.println("Complexe z1 = " + z1);
        System.out.println("Conjugué de z1 = " + z1.conjugue());
        
        ComplexePolar z2 = new ComplexePolar(1, 1);
        System.out.println("\nComplexePolar z2 = " + z2);
        System.out.println("Angle de z2 = " + z2.getAngle() + " rad");
        
        Complexe somme = z1.somme(z2);
        System.out.println("\nSomme z1 + z2 = " + somme);
        
        Complexe produit = z1.produit(z2);
        System.out.println("Produit z1 * z2 = " + produit);
    }
}

