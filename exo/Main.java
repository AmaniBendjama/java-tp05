import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;
        
        do {
            System.out.println("\n Shape Calculator");
            System.out.println("1. Calculate Circle Area and Perimeter");
            System.out.println("2. Calculate Rectangle Area and Perimeter");
            System.out.println("3. Calculate Triangle Area and Perimeter");
            System.out.println("4. Exit");
            System.out.print("\nEnter your choice: ");
            choice = scanner.nextInt();
            
            switch (choice) {
                case 1:
                    System.out.print("Enter the radius of the circle: ");
                    double radius = scanner.nextDouble();
                    Circle myCircle = new Circle(radius);
                    
                    System.out.println("Area of the circle: " + myCircle.area());
                    System.out.println("Perimeter of the circle: " + myCircle.perimeter());
                    
                    System.out.print("\nDo you want to draw the shape? (y/n): ");
                    String drawCircle = scanner.next();
                    if (drawCircle.equalsIgnoreCase("y")) {
                        myCircle.draw();
                    }
                    break;
                    
                case 2:
                    System.out.print("Enter the width of the rectangle: ");
                    double width = scanner.nextDouble();
                    System.out.print("Enter the height of the rectangle: ");
                    double height = scanner.nextDouble();
                    Rectangle myRectangle = new Rectangle(width, height);
                    
                    System.out.println("Area of the rectangle: " + myRectangle.area());
                    System.out.println("Perimeter of the rectangle: " + myRectangle.perimeter());
                    
                    System.out.print("\nDo you want to draw the shape? (y/n): ");
                    String drawRectangle = scanner.next();
                    if (drawRectangle.equalsIgnoreCase("y")) {
                        myRectangle.draw();
                    }
                    break;
                    
                case 3:
                    System.out.print("Enter the first side of the triangle: ");
                    double side1 = scanner.nextDouble();
                    System.out.print("Enter the second side of the triangle: ");
                    double side2 = scanner.nextDouble();
                    System.out.print("Enter the third side of the triangle: ");
                    double side3 = scanner.nextDouble();
                    
                    Triangle myTriangle = new Triangle(side1, side2, side3);
                    
                    System.out.println("Area of the triangle: " + myTriangle.area());
                    System.out.println("Perimeter of the triangle: " + myTriangle.perimeter());
                    
                    System.out.print("\nDo you want to draw the shape? (y/n): ");
                    String drawTriangle = scanner.next();
                    if (drawTriangle.equalsIgnoreCase("y")) {
                        myTriangle.draw();
                    }
                    break;
                    
                case 4:
                    System.out.println("Exiting...");
                    break;
                    
                default:
                    System.out.println("Invalid choice! Please enter 1-4.");
            }
        } while (choice != 4);
        
        scanner.close();
    }
}