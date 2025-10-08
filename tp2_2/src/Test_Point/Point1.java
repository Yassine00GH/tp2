package Test_Point;

public class Point1 {
    private char id;
    private double abs;

    public Point1(char c, double x) {
        this.id = c;
        this.abs = x;
    }
 
	public void affiche() {
        System.out.println("Point identifié par " + id + " d'abscisse " + abs);
    }
    public void translate(double dx) {
        this.abs += dx;
    }
	public boolean Coincide(Point1 p3) {
		
		return false;
	}
	public void setAbscisse(int i) {
		// TODO Auto-generated method stub
		
	}
}
