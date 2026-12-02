class Car {
    String brand;
    String model;
    int year;

    void displayDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
    }
}

public class Question5 {
    public static void main(String[] args) {

        Car car1 = new Car();
        car1.brand = "Toyota";
        car1.model = "Corolla";
        car1.year = 2020;

        Car car2 = new Car();
        car2.brand = "BMW";
        car2.model = "X5";
        car2.year = 2023;

        car1.displayDetails();
        System.out.println();

        car2.displayDetails();
    }
}