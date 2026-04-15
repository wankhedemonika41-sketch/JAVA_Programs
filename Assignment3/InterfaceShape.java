/* Defie an Interface Shape with abstract method area() 
Write a java program to caLCULATE AN area of circle and sphere 
(Use final keyword )  */
package Assignment3;
import java.util.*;
interface Shape{
    double area();
}
class Circle implements Shape{

    final double PI = 3.14;
    double radius;

    Circle(double r){
        radius = r;

    }
    public double area(){
        return PI * radius * radius;
    }

}
class Sphere implements Shape{
    final double PI = 3.14;
    double radius;

    Sphere(double r){
        radius = r;

    }
    public double area(){
        return 4* PI *radius*radius;

    }
}
public class InterfaceShape {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the radius of the circle : ");
        double r1 = sc.nextDouble();

        Circle c = new Circle(r1);
        System.out.println("Area of Circle : "+ c.area());

        System.out.println("Enter the radius for the Sphere : ");
        double r2 = sc.nextDouble();

        Sphere s = new Sphere(r2);
        System.out.println("Surface of Sphere : " + s.area());

        sc.close();
    }
    
}
