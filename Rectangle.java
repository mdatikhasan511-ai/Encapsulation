public class Rectangle {
  
    private double length;
    private double width;

    
    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    
    public double getLength() {
        return length;
    }

  
    public void setLength(double length) {
        if (length > 0) {
            this.length = length;
        } else {
            System.out.println("Length must be positive.");
        }
    }

    public double getWidth() {
        return width;
    }

    
    public void setWidth(double width) {
        if (width > 0) {
            this.width = width;
        } else {
            System.out.println("Width must be positive.");
        }
    }

    
    public double calculateArea() {
        return length * width;
    }

    
    public double calculatePerimeter() {
        return 2 * (length + width);
    }

   
    public void displayDetails() {
        System.out.println("Length: " + length);
        System.out.println("Width: " + width);
        System.out.println("Area: " + calculateArea());
        System.out.println("Perimeter: " + calculatePerimeter());
    }

    
    public static void main(String[] args) {
        
        Rectangle rect = new Rectangle(5.0, 3.0);

       
        System.out.println("Initial Rectangle Details:");
        rect.displayDetails();

        
        rect.setLength(10.0);
        rect.setWidth(4.5);

        
        System.out.println("\nUpdated Rectangle Details:");
        rect.displayDetails();

        
        rect.setLength(-2.0);
        rect.setWidth(0);
    }
}