public class Point {
    private int x;
    private int y;

    public Point(int x, int y){
        this.x = x;
        this.y = y;
    }

    public int getX(){
        return x;
    }
    public int getY(){
        return y;
    }
    public void setX(int x){
        this.x = x;
    }
    public void setY(int y){
        this.y = y;
    }
    public double distanceTo(Point other){
        int x1 = other.getX() - x;
        int y1 = other.getY() - y;
        double distance = Math.sqrt(Math.pow(x1, 2) + Math.pow(y1, 2));
        return distance;
    }


public Point midpointWith(Point other) {
    int midX = (this.getX() + other.getX()) / 2;
    int midY = (this.getY() + other.getY()) / 2;

    return new Point(midX, midY);
}

}
