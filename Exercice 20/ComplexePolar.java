public class ComplexePolar extends Complexe {
    
    private double angle;
    
    
    public ComplexePolar(double a, double b) {
        super(a, b);
        angle = Math.atan2(b, a);
    }
    
    
    public double getAngle() {
        return angle;
    }
    
    public String toString() {
        return super.toString() + " (angle: " + angle + " rad)";
    }
}

