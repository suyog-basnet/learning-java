public class Ch46MethodOverriding {
    static class Animal{
        void move(){
            System.out.println("This animal is moving");
        }

    }
    static class Dog extends Animal{

    }
    static class Cat extends Animal{
        
    }
    static class Fish extends Animal{

        @Override
        void move(){
            System.out.println("This animal is swimming");
        }
        
    }

    public static void main(String[] args) {
        Dog dog = new Dog();
        Cat cat = new Cat();
        Fish fish = new Fish();

        dog.move();
        cat.move();
        fish.move();

    }
}
