public class Ch40Constructors {
    static class Student{
        String name;
        int age;
        double gpa;
        boolean isEnrolled;

        Student(String name, int age, double gpa){
            this.name = name;
            this.age = age;
            this.gpa = gpa;
            this.isEnrolled = true;
        }

        void study(){
            System.out.println(name+ " is studying");
        }

    }
    public static void main(String[] args) {
        Student student1 = new Student("Spongebob", 30, 3.2);
        Student student2 = new Student("Patrick", 34, 3.1);
        Student student3 = new Student("Squidward", 20, 3.5);

        System.out.println(student1.name);
        System.out.println(student1.age);
        System.out.println(student1.gpa);
        System.out.println(student1.isEnrolled);
        student1.study();

        System.out.println(student2.name);
        System.out.println(student2.age);
        System.out.println(student2.gpa);
        System.out.println(student2.isEnrolled);
        student2.study();

        System.out.println(student3.name);
        System.out.println(student3.age);
        System.out.println(student3.gpa);
        System.out.println(student3.isEnrolled);
        student3.study();

    }
}
