public abstract class Shape {
    public abstract double area();
    public  abstract double perimeter();
    
    public void display(){
        System.out.println("area: " + area() + " perimetere: " + perimeter());
    }
}