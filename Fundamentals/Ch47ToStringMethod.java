public class Ch47ToStringMethod {
    static class Car{
        String make;
        String model;
        int year;
        String color;

        Car(String make, String model, int year, String color){
            this.make = make;
            this.model = model;
            this.year = year;
            this.color = color;
        }

        @Override 
        public String toString(){
            
            return this.color + " " + this.year+ " "+ this.make+ " "+ this.model;

        }
    }
    public static void main(String[] args) {
        Car car = new Car("Ford", "Mustang", 2025, "black");

        Car car2 = new Car("Chevrolet", "Corvette", 2026, "Blue");

        System.out.println(car);

        System.out.println(car2);

    }
}
