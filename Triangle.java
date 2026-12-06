public class Triangle extends Polygon implements Scalable {
    private double base;
    private double height;

    private static double nonnegative(double value){
    if (value < 0){
        return 0;
    }
    return value;
    }   
    public void scale(double factor){
        this.base *= factor;
        this.height *= factor;
    }
    public Triangle(int base, int height){
        super(3);
        this.base = nonnegative(base);
        this.height = nonnegative(height);
    }
    public Triangle(){
        this(3,4);
    }
    public void setBase(int base){
        this.base = nonnegative(base);
    }
    public void setHeight(int height){
        this.height = nonnegative(height);
    }
    public double getArea(){
        return (base * height)/2;
    }
    public String toString(){
        return super.toString() + " this object is a triangle" + "with height "
         + height + ", Base " + base + ", Area " + getArea();
    }
}