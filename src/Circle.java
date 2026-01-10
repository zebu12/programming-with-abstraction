public class Circle extends Shape {

    private final float radius;


    public Circle(float radius) {
        this.radius = radius;
    }

    @Override
    public float calculateArea() {


        return (float) Math.PI * this.radius * this.radius;
    }

    @Override
    public void draw() {

        System.out.println("Drawing Circle with radius: " + this.radius);

    }

    @Override
    public float calculatePerimeter() {
        return (float) (2 * Math.PI * this.radius);
    }
}
