package part7_polymorphism;

public class Triangle extends Shape{
    double base,height,s1,s2,s3;

    public Triangle(String color,double base,double height,double s1,double s2,double s3) {
        super(color);
        this.base = base;
        this.height = height;
        this.s1 = s1;
        this.s2 = s2;
        this.s3 = s3;
    }

    @Override
    double area() {
        return 0.5 * base * height;
    }

    @Override
    double perimeter() {
        return s1 + s2 + s3;
    }
}
