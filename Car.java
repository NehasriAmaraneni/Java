public class Car {
    String brand;
    String color;
    // method
    void drive(){
        System.out.println(brand + " car is driving.");
        System.out.println(color +" Is the color");
        
    }
public static void main(String[] args){
    //   creating an object
    Car Car1 = new Car();
    Car1.brand = "BMW";
    Car1.color = "Blue";
    Car Car2 = new Car();
    Car2.brand="Fortuner";
    Car2.color="White";
    Car Car3 = new Car();
    Car3.brand="Thar";
    Car3.color="Black";


    // calling object
Car1.drive();
Car2.drive();
Car3.drive();
}
}