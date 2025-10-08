package Test_Point;

public class Test_Point {
    public static void main(String[] args) {
        Point1 a = new Point1('A', 2.5);
        a.affiche();
        Point1 b = new Point1('B', 5.25);
        b.affiche();
        b.translate(2.25);
        b.affiche();
    }
}
