public class Circle {

    double radius;

    Circle(double radius){
        this.radius=radius;
    }

    public static void main(String[] args) {
        Circle obj1 = new Circle(radius:12);
        double ar=obj1.getArea();
        Circle obj2 = new Circle(radius:14);
        Circle obj3 = new Circle(radius:15);
        System.out.println(obj3.radius);
        System.out.println(obj2.radius);
        System.out.println(obj3.radius);
    }

    public double getArea(){
        double area=3.14*radius*radius;


    }
}
