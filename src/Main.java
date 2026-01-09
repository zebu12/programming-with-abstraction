import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


//        System.out.println("Hello, World!");

        Scanner sc = new Scanner(System.in);
        System.out.println("Calculating Area of Rectangle:");
        System.out.println("Enter height: ");
        float height = sc.nextFloat();
        System.out.println("Enter width: ");
        float width = sc.nextFloat();


        Rectangle r = new Rectangle(height, width);

        r.draw();
        System.out.println("The area of the rectangle is " + r.calculateArea());
        System.out.println("The perimeter of the rectangle is " + r.calculatePerimeter());


        System.out.println("Calculating Area of Circle: ");
        System.out.println("Enter radius");
        float radius = sc.nextFloat();


        Circle c = new Circle(radius);


        c.draw();
        System.out.println("The area of the circle is " + c.calculateArea());

        System.out.println("Calculating Perimeter of Circle: "+c.calculatePerimeter());
    }
}