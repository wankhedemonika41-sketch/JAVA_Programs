/*Write a program for Multilevel Inheritance such that Country is inherited from continent . 
State is inherited from Country , Display the place , state , Country and continent */
package Assignment3;
class Continent {
    String continentName = "Asia";
}
class Country extends Continent {
    String countryName = "India";
}
class State extends Country {
    String stateName = "Maharashtra";
    String placeName = "Nashik";

    void display() {
        System.out.println("Place: " + placeName);
        System.out.println("State: " + stateName);
        System.out.println("Country: " + countryName);
        System.out.println("Continent: " + continentName);
    }
}
public class MultilevelQ_3{
    public static void main(String[] args) {
        State obj = new State();
        obj.display();
    }
}