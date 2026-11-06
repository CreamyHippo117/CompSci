import javax.sound.sampled.Line;

    /*
 * REQ 01: answer question 1 before you write any other code.
 * Answer question 2 last, after you finish REQ 10.
 *
 * 1. Your tester runs the three lines below. How many Point objects
 *    exist afterward, and what does line.getP1().getX() return? Why?
 *        Point start = new Point(1, 4);
 *        Line line = new Line(start, new Point(2, 7));
 *        start.setX(6);
 *    Answer:
 *
 * 2. Two methods in this lab take a parameter that can be null.
 *    Name them, and say what each one returns for null.
 *    Answer:
 */
public class LineTester {
    public static void main(String[] args) {

    String s = new String("whaddup");
    Phrase p = new Phrase("yoyoy");
    Point p1 = new Point(1, 1);
    Point p2 = new Point(0, 0);
    System.out.println(p1.distanceTo(p2));


//         System.out.println();
//         Line start = new Line(2, 7);
//         Line end = new Line(1, 4);
//         Line pointLine = new Line(start, end);
//         System.out.println("Slope: " + pointLine.calculateSlope());
    }
}

