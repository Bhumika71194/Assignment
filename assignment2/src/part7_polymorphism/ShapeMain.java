package part7_polymorphism;

class Square extends Rectangle{

    public Square(String color, double side) {
        super(color, side, side);
    }
}

public class ShapeMain {
    static void main(String[] args) {
        Shape[] shapes = {
                new Circle("Red",5),
                new Rectangle("Blue",4,6),
                new Triangle("Green",3,4,3,4,5),
                new Square("Yellow",4)
        };

        for(Shape s:shapes){
            s.displayInfo();
        }
    }

}