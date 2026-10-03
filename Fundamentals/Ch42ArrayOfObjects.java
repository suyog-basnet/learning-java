
public class Ch42ArrayOfObjects {
    static class Car{
        String model;
        String color;

        Car(String model, String color){
            this.model = model;
            this.color = color;
        }

        void drive(){
            System.out.println("You drive the "+ this.color + " "+ this.model);
        }
    }
    public static void main(String[] args) {
;

        Car[] cars = {new Car("Mustang", "Black"),
                        new Car("Ferrari", "Red"),
                        new Car("Thar", "White") };

        for(Car car: cars){
            car.color = "Black";
        }

        for(Car car: cars){
            car.drive();
        }

    }
}
