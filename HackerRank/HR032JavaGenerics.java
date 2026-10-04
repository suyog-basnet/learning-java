public class HR032JavaGenerics {

    static class Printer<T> {

        void printArray(T[] print) {

            for (T word : print) {
                System.out.println(word);
            }
        }
    }

    public static void main(String[] args) {

        Printer<Integer> intPrinter = new Printer<>();
        Printer<String> stringPrinter = new Printer<>();

        Integer[] intArray = {1, 2, 3};
        String[] stringArray = {"Hello", "World"};

        System.out.println("Printing Integer array:");
        intPrinter.printArray(intArray);

        System.out.println("Printing String array:");
        stringPrinter.printArray(stringArray);
    }
}
