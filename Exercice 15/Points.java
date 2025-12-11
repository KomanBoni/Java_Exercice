/** Modélise un point de coordonnées x, y */
public class Points {
    
    private int x, y;
    
    public Points(int x1, int y1) {
        x = x1; 
        y = y1;
    }
    
    public double distance(Points p) {
        return Math.sqrt((x-p.x)*(x-p.x) + (y-p.y)*(y-p.y));
    }
}

/** Teste la classe Points */
class TestPoints {
    
    public static void main(String[] args) {
        Points p1 = new Points(1, 2);
        Points p2 = new Points(5, 1);
        System.out.println("Distance : " + p1.distance(p2));
    }
}

