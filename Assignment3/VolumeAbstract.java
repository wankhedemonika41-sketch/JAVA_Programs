package Assignment3;

abstract class Shape {
    abstract double area();
    abstract double volume();
}
class Cone extends Shape {
    double radius, height;

    Cone(double r, double h) {
        radius = r;
        height = h;
    }
    double area() {
        double l = Math.sqrt(radius * radius + height * height);
        return Math.PI * radius * (radius + l);
    }
    double volume() {
        return (1.0 / 3) * Math.PI * radius * radius * height;
    }
}
class Cylinder extends Shape {
    double radius, height;

    Cylinder(double r, double h) {
        radius = r;
        height = h;
    }
    double area() {
        return 2 * Math.PI * radius * (radius + height);
    }
    double volume() {
        return Math.PI * radius * radius * height;
    }
}
public class VolumeAbstract {
    public static void main(String[] args) {
        Cone cone = new Cone(3, 5);
        System.out.println("Cone Area: " + cone.area());
        System.out.println("Cone Volume: " + cone.volume());

        Cylinder cylinder = new Cylinder(3, 5);
        System.out.println("Cylinder Area: " + cylinder.area());
        System.out.println("Cylinder Volume: " + cylinder.volume());
    }
}