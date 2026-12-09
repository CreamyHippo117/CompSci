public class ShapeTools {
    public double totalArea(Polygon[] shapes){
        double total = 0.0;
        for (int i = 0; i < shapes.length; i++) {
            total += shapes[i].getArea();
        }
        return total;
    }
    public Polygon largest(Polygon[] shapes){
        int count = 0;
        for (int i = 1; i < shapes.length; i++) {
            if (shapes[i].getArea() > shapes[count].getArea()) {
                count = i;
            }
        }
        return shapes[count];
    }
    public String describeAll(Polygon[] shapes){
        String counter = "";
        for (int i = 0; i < shapes.length; i++) {
            counter += shapes[i] + "\n";
        }
        return counter;
    }
    public void scaleAll(Scalable[] items, double factor){
        for (int i = 0; i < items.length; i++) {
            items[i].scale(factor);
        }
    }
    public void scaleScalableShapes(Polygon[] shapes, double factor)
{
    for (int i = 0; i < shapes.length; i++)
    {
        if (shapes[i] instanceof Scalable)
        {
            Scalable item = (Scalable) shapes[i];
            item.scale(factor);
        }
    }
}
    public int countLargerThan(Polygon[] shapes, double area){
        int count = 0;
        for (int i = 0; i < shapes.length; i++) {
            if (shapes[i].getArea() > area) {
                count++;
            }
        }
        return count;
    }
}
