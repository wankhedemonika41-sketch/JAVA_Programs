package Assignment2;
import java.util.*;
public class MenuDrivenQ2{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int choice;
        do{
            System.out.println("\n-----MENU-----");
            System.out.println("1.Calculate Volume of Cylender");
            System.out.println("2.Find Factorial");
            System.out.println("3.Find ARmstrong");
            System.out.println("4.Exit");
            System.out.println("Enter you choice");
            choice = sc.nextInt();
            switch(choice){
                case 1:
                    System.out.println("Enter Radious");
                    double r=sc.nextDouble();
                    System.out.println("Enter Height");
                    double h = sc.nextDouble();
                    double volume= Math.PI*r*r*h;
                    System.out.println("THe volume of Cylender is :" +volume);
                    break;

                case 2:
                    System.out.println("Enter the value for calculation Factorial: ");
                    int f = sc.nextInt();
                    int fact = 1;
                    for (int i = 1; i<=f; i++){
                        fact *=i;
                    }
                    System.out.println("The factorial of " +f+ " is " +fact);
                    
                    break;

                case 3:
                    System.out.println("Enter the NUmber For Armstrong");
                    int num =sc.nextInt();
                    int temp = num;
                    int sum = 0;
                    int digit = String.valueOf(num).length();

                    while (temp >0){
                        int digits = temp % 10;
                        sum +=Math.pow(digits,digit);
                        temp/=10;
                    }
                    if (sum==num){
                        System.out.println("the Number is Armstrong :"+num);
                    }else{
                        System.out.println("THe number is not Armstrong :"+num);

                    } break;

                case 4:
                    System.out.println("Exiting Program ");
                    break;

                default:
                    System.out.println("invalid CHoice Try again");
            }

        } while(choice !=4);

        sc.close();

    }

}