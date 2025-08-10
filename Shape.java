package Training;

public class Shape {
	void dimensions() {
		System.out.println("Dimension are Shapes");
	}

}
class Rectangles extends Shapes{
	void lengthandbreadth() {
		System.out.println("rectangle contains length and breadth");
	}
}
public class Hierarchicalinheritence{
	public static void main(String[]args) {
		Shape c=new Shape();
		c.dimensions();
Rectangle r=new Rectangle();
r.lengthbradth();
}
}