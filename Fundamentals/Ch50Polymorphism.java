public class Ch50Polymorphism {
    static abstract interface Vehicle{
        abstract void go();
    }
    static class Car implements Vehicle{

        @Override
        public void go(){
            System.out.println("You drive the car");
        }
    }
    static class Bike implements Vehicle{

        @Override
        public void go(){
            System.out.println("You ride the bike");
        }
    }
    static class Boat implements Vehicle{

        @Override
        public void go(){
            System.out.println("You sail the boat");
        }
        }
    public static void main(String[] args) {
        Car car = new Car();
        Bike bike = new Bike();
        Boat boat = new Boat();
        Vehicle[] vehicles = {car, boat, bike};
        for (Vehicle vehicle: vehicles){
            vehicle.go();
        }

    }
}
