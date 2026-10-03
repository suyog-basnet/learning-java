import java.util.ArrayList;
import java.util.Scanner;

public class HR026JavaInstanceOf {

    static class Student {
    }

    static class Rockstar {
    }

    static class Hacker {
    }

    static String count(ArrayList<Object> myList) {

        int studentCount = 0;
        int rockstarCount = 0;
        int hackerCount = 0;

        for (int i = 0; i < myList.size(); i++) {

            Object element = myList.get(i);

            if (element instanceof Student) {
                studentCount++;
            }

            if (element instanceof Rockstar) {
                rockstarCount++;
            }

            if (element instanceof Hacker) {
                hackerCount++;
            }
        }

        return studentCount + " " + rockstarCount + " " + hackerCount;
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of objects: ");
        int t = scanner.nextInt();

        ArrayList<Object> myList = new ArrayList<>();

        for (int i = 0; i < t; i++) {

            System.out.print("Enter object type: ");
            String s = scanner.next();

            if (s.equals("Student")) {
                myList.add(new Student());
            }

            if (s.equals("Rockstar")) {
                myList.add(new Rockstar());
            }

            if (s.equals("Hacker")) {
                myList.add(new Hacker());
            }
        }

        System.out.println("Counts: " + count(myList));

        scanner.close();
    }
}