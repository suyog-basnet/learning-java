public class Ch44Inheritance {
    static class Animal extends Organism{
        void eat(){
            System.out.println("The animal is eating");
        }
    }

    static class Cat extends Animal{
        int lives = 9;

        void speak(){
            System.out.println("MEOW!");
        }
    }

    static class Dog extends Animal{
        int lives = 1;

        void speak(){
            System.out.println("WOOF!");
        }

    }

    static class Organism{
        boolean isAlive;
        Organism(){
            isAlive = true;
        }
    }

    static class Plant extends Organism{
        void photoSynthesize(){
            System.out.println("The plant absorbs sunlight.");
        }
    }
    public static void main(String[] args) {
        Dog dog = new Dog();
        Cat cat = new Cat();
        dog.speak();
        cat.eat();
        Plant plant = new Plant();
        System.out.println(plant.isAlive);
        plant.photoSynthesize();

    }
}
