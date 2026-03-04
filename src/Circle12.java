public class Circle12 {
   int radius;
   double pi = 3.1416;
   Circle12() {
       radius = 1;
   }
   Circle12(int r) {
       radius = r;
   }
   double area() {
       return pi * radius * radius;
   }
   double circumference() {
       return 2 * pi * radius;
   }
   void display() {
       System.out.println("Circle:");
       System.out.println("Radius: " + radius);
       System.out.printf("Area = %.2f\n", area());
       System.out.printf("Circumference = %.2f\n", circumference());
       System.out.println();
   }
}
