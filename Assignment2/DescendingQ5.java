package Assignment2;
import java.util.Scanner;
import java.util.Arrays;
import java.util.Collections;
public class DescendingQ5{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the no of countrys : ");
        int n = sc.nextInt();
        sc.nextLine();
        String[] countries= new String[n];

        System.out.println("Enter" +n+ "Country name");
        for (int i=0; i<n; i++){
            countries[i]=sc.nextLine();

        }
        Arrays.sort(countries , Collections.reverseOrder());
        System.out.println("Countries in descending order :");
        for(String country:countries) {
            System.out.println(country);

        }
        sc.close();
    }
}
