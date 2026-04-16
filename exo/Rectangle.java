public class Rectangle extends Shape implements Drawable {
    
    private double  width  ;
    private double height;

    public Rectangle(double width, double height){
        this.width = width;
        this.height = height;
    }


    @Override 
    public double area(){
         return width*height ;
    }

    @Override 
    public  double perimeter(){
          return 2*(width + height) ;
    }

     @Override 
    public void draw(){
          Drawable.super.draw();
          System.out.println("Rectangle");
    }
}
