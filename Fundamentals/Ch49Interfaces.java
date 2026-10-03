public class Ch49Interfaces {
    static  interface Prey{
        void flee();
    }
    static  interface Predator{
        void hunt();
    }

    static class Rabbit implements Prey{
        @Override 
        public void flee(){
        System.out.println("The rabbit is running away");
    }
    }
    static class Fish implements Prey, Predator{
        @Override 
        public void flee(){
        System.out.println("The fish is swimming away");
    }
        @Override 
        public void hunt(){
            System.out.println("The fish is hunting");
        }

    }

    static class Hawk implements Predator{
        @Override 
        public void hunt(){
            System.out.println("The hawk is hunting");
        }
    }
    public static void main(String[] args) {
        Rabbit rabbit = new Rabbit();
        Fish fish = new Fish();
        Hawk hawk = new Hawk();

        rabbit.flee();
        hawk.hunt();
        fish.flee();
        fish.hunt();
    }
}
