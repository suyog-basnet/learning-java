
public class Ch26Methods {
    public static void main(String[] args) {
        String fullName = getFullName("Spongebob", "Squarepants");
        System.out.print(fullName+"\n");
        int age = 2;
        if (ageCheck(age)){
            System.out.println("You may sign up!");
        }
        else{
            System.out.println("You must be 18+ to sign up!");

        }

    }

    static void happyBirthday(String name, int age){
        System.out.println("Happy Birthday to you!");
        System.out.println("Happy Birthday dear" + name);
        System.out.printf("You are %d years old. \n", age);
        System.out.println("Happy Birthday to you!");
    }

    static double square(double n){
        return n * n;
    }

    static double cube(double n){
        return n * n * n;
    }

    static String getFullName(String first, String last){
        return first + " " + last;
    }

    static boolean ageCheck(int age){
        return age >= 18;
    }
}
