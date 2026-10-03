import java.util.Scanner;

public class Ch51RuntimePolymorphism {
    static abstract class Animal{
        abstract void speak();
    }
    static class Dog extends Animal{
        @Override 
        void speak(){
            System.out.println("WOOF!");

        }
    }
    static class Cat extends Animal{
        @Override 
        void speak(){
            System.out.println("MEOW!");
        }
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Animal animal;
        System.out.print("Would you like a dog or a cat? (1 = dog, 2 = cat): ");
        int choice = scanner.nextInt();

        if (choice == 1){
            animal = new Dog();
            animal.speak();

        }
        else if(choice == 2){
            animal = new Cat();
            animal.speak();
        }
        else{
            System.out.println("Invalid choice!");
        }

        scanner.close();

    }
}
