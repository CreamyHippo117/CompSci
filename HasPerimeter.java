public class Rectangle extends Polygon 
        implements Scalable, HasPerimeter {

            public double getPerimeter() {
        return 2 * (this.length + this.width);
        }

        }