/** @author Giorgi Okropiridze */

package homework6;

public class Vehicle {
    protected String brand;
    protected int year;

    public Vehicle(String brand, int year){
        this.brand = brand;
        this.year = year;
    }

    public void info(){
        System.out.println(brand + " " + year);
    }

    public static void main(String[] args){
        new Car("Toyota", 2020, 4).info();
    }
}
