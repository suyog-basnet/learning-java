public class Ch54Composition {
    static class Car{
        String model;
        int year;
        Engine engine;
        Car(String model, int year, String engineType){
            this.model = model;
            this.year = year;
            this.engine = new Engine(engineType);
        }
        void start(){
            engine.start();
            System.out.println("The " + this.model + " is running");
        }
    }

    static class Engine{
        String type;
        Engine(String type){
            this.type = type;
        }
        void start(){
            System.out.println("You start the " + this.type + " engine");
        }

    }
    public static void main(String[] args) {
        Car car = new Car("Aston Villa", 2025, "V8");
        System.out.println(car.model);
        System.out.println(car.year);
        System.out.println(car.engine.type);

        car.start();

    }
}
