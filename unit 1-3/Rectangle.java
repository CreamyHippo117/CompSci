public class Rectangle extends Polygon implements Scalable, HasPerimeter {
private double length;
private double width;

private static double nonnegative(double value){
        if (value < 0){
            return 0;
        }
        return value;
    }
    public void scale(double factor) {
        this.length *= factor;
        this.width *= factor;
    }
 public Rectangle(int length, int width){
    super(4);
    this.width = nonnegative(width);
    this.length = nonnegative(length);
 }
 public Rectangle(){
    this(4,3);
 }
    public void setLength(int length){
        this.length = nonnegative(length);
    }
    public void setWidth(int width){
        this.width = nonnegative(width);
    }
    public double getArea(){
        return length * width;
    }
     public String toString(){
        return super.toString()
            + " this shape is a rectangle with length "
            + length + ", width " + width
            + ", and area " + getArea() + ".";
    }
    public boolean isSquare(){
        if (length == width) {
            return true;
        }
        return false;
    }
    public double getPerimeter(){
        return 2 * (this.length + this.width);
    }
}