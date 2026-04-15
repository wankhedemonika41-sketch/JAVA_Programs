package Assignment2;
import java.util.Scanner;
public class PerimeterQ1{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the length ");
        int length = sc.nextInt();

        System.out.println("Enter the Breadth ");
        int breadth = sc.nextInt();

        int area= length * breadth;
        int perimeter=2 *(length+breadth);

        System.out.println("The area of rectangle is "+ area);
        System.out.println("The Perimeter of rectangle is "+perimeter);

        sc.close();

    }

}