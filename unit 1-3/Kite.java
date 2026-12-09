public class Kite extends Polygon {
    private double diagonal1;
    private double diagonal2;

    public Kite(int diagonal1, int diagonal2){
        super(4);
        this.diagonal1 = diagonal1;
        this.diagonal2 = diagonal2;
    }
    public Kite(){
        super(4);
        diagonal1 = 4;
        diagonal2 = 2;
    }
    public double getArea(){
        return (diagonal1 * diagonal2) / 2.0;
    }
    public String toString(){
        return super.toString() + "This kite has diagnols of lengh " + diagonal1 +
        " and " + diagonal2 + " area " + getArea();
    }
    
}