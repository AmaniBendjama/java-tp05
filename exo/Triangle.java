public class Triangle extends Shape implements Drawable {
    private double a, b, c;

    public Triangle(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    @Override
    public double area() {

        return (a + b + c) / 2;
    }

    @Override
    public double perimeter() {
        return a + b + c;
    }

    @Override
    public void draw() {
        Drawable.super.draw();
        System.out.println("Triangle");
    }
}