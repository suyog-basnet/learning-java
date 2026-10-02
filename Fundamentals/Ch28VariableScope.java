
public class Ch28VariableScope {

    static int x = 3; // class scope
    public static void main(String[] args) {
        int x = 1; // Local variable
        // Java uses local variable first 
        System.out.println(x); 
        doSomething();

    }

    static void doSomething(){
        int x = 2; //Local variable

        System.out.println(x); 

    }
}
