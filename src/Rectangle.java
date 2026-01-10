public class Rectangle extends Shape {


    private final float height;
    private final float width;

    public Rectangle(float height, float width) {
        this.height = height;
        this.width = width;
    }

    @Override
    public float calculateArea() {

        return this.height * this.width;
    }

    @Override
    public void draw() {

        System.out.println("Drawing Rectangle with height " + this.height + " and width " + this.width);

    }

    @Override
    public float calculatePerimeter() {
        return this.height + this.height + this.width + this.width;
    }
}
