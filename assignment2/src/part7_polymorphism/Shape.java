package part7_polymorphism;

public class Shape {
    String color;

    public Shape(String color) {
        this.color = color;
    }

    double area(){
        return 0;
    }

    double perimeter(){
        return 0;
    }

    void displayInfo(){
        System.out.println("Shape: " + this.getClass().getSimpleName() + " (" + color + ")");
        System.out.println("Area: %.2f | Perimeter: %2.f"+ area() + perimeter());
        System.out.println();
    }
}
