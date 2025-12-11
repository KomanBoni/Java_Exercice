public class Main {
    public static void main(String[] args) {
        int nombreSecret = 45;
        int compteur = 1;
        
        while (true) {
            if (compteur == nombreSecret) {
                System.out.println("Le compteur a atteint le nombre secret : " + nombreSecret);
                break;
            }
            compteur++;
        }
    }
}

