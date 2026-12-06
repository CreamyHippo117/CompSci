public class Line {
    private Point p1;
    private Point p2;

    public Line(Point p1, Point p2){
        this.p1 = p1;
        this.p2 = p2;
    }

    public Point getP1(){
        return p1;
    }
    public Point getP2(){
        return p2;
    }

    public double calculateSlope(){
        return (double)(p2.getY() - p1.getY())/(p2.getX() - p1.getX());
    }
    public String pointSlopeForm() {
    double m = this.calculateSlope();
    return "(y - " + p1.getY() + ") = " + m +
           "(x - " + p1.getX() + ")";
    }

    public boolean isCoordinateOnLine(Point p){
        if (p == null) {
    return false;
    }
        double a = -(p2.getY() - p1.getY());
        double b = p2.getX() - p1.getX();
        double c = -((a * p1.getX()) + (b * p1.getY()));
        if ((a * p.getX() + b * p.getY() + c) == 0){
            return true;
        }
        return false;
    }

    public void shift(int dx, int dy){
        p1.setX(p1.getX() + dx);
        p1.setY(p1.getY() + dy);
        p2.setX(p2.getX() + dx);
        p2.setY(p2.getY() + dy);
    }
    public boolean isParallelTo(Line other){
        if (other == null) {
        return false;
        }
        else if (this.calculateSlope() == other.calculateSlope()) {
            return true;
        }
        return false;
    }


    public Line copy() {
    Point newP1 = new Point(this.getP1().getX(), this.getP1().getY());
    Point newP2 = new Point(this.getP2().getX(), this.getP2().getY());

    return new Line(newP1, newP2);
}

    
}

