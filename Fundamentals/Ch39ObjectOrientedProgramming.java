public class Ch39ObjectOrientedProgramming {

    static class Car {
        String model = "Mustang";
        int year = 2024;

        void drive() {
            System.out.println("You drive the " + model);
        }
    }

    public static void main(String[] args) {
        Car car = new Car();
        car.drive();
    }
}