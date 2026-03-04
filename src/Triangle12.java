public class Triangle12 {
	int base;
	int height;
	Triangle12() {
		base = 1;		
             height = 1;
	}
	Triangle12(int b, int h) {
		base = b;		
             height = h;
	}
	double area() {
		return 1.0 / 2 * base * height;
	}
       void display() {
	System.out.println("Triangle: ");
	System.out.println("Base: " + base + " Height: " + height);
	System.out.println("Area =  " + area());
      }
}
