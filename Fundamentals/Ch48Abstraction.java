public class Ch48Abstraction {
    static abstract class Shape{
        abstract double area(); // ABSTRACT

        void display(){ // CONCRETE
            System.out.println("This is a shape");
    }
    }
    static class Rectangle extends Shape{
        double b, l;
        Rectangle(double b, double l){
            this.b = b;
            this.l = l;
        }
        @Override 
        double area(){
            return b * l;
        }
    }
    static class Triangle extends Shape{
        double b, h;
        Triangle(double b, double h){
            this.b = b;
            this.h = h;
        }
        @Override 
        double area(){
            return 0.5 * b * h;
        }
    }
    static class Circle extends Shape{
        double radius;
        Circle(int r){
            this.radius = r;
        }
        @Override 
        double area(){
            return Math.PI * Math.pow(radius, 2);
        }
    }
    public static void main(String[] args) {
        Circle circle = new Circle(3);
        Triangle triangle = new Triangle(4, 5);
        Rectangle rectangle = new Rectangle(6, 7);

        circle.display();
        triangle.display();
        rectangle.display();

        System.out.println(circle.area());
        System.out.println(triangle.area());
        System.out.println(rectangle.area());
    }
}
