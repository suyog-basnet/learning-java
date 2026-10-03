public class Ch45SuperKeyword {
    static class Person{
        String first;
        String last;

        Person(String first, String last){
            this.first = first;
            this.last = last;

        }
        void showName(){
            System.out.println(first +  " " + last);

        }
    }

    static class Student extends Person{
        double gpa;

        Student(String first, String last, double gpa){
            super(first, last);
            this.gpa = gpa;
        }
            void showGpa(){
                System.out.println(first + "'s gpa is: "+ gpa);
            }
    }

    static class Employee extends Person{
        double salary;
        Employee(String first, String last, double salary){
            super(first, last);
            this.salary = salary;
        }

        void showSalary(){
                System.out.println(first + "'s salary is: "+ salary);
        }
    }
    
    public static void main(String[] args) {
        Student student = new Student("Harry", "Potter", 4.0);
        Employee employee = new Employee("Josh", "Zerkaa", 10000);
        student.showName();
        student.showGpa();
        employee.showName();
        employee.showSalary();
    }
}
