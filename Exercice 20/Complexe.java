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

