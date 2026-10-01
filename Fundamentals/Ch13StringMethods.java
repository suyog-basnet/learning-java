public class Ch13StringMethods {
    public static void main(String[] args) {
        String name = "java";
        // int length = name.length();

        // char letter = name.charAt(0);

        // int index = name.indexOf("a");

        // int lastIndex = name.lastIndexOf("a");

        // // name = name.toUpperCase();
        // // name = name.toLowerCase();

        // // name = name.trim();
        // // name = name.replace("a", "o");

        // System.out.println("First letter of name: " + letter);
        // System.out.println("Length of name: " + length);
        // System.out.println("Index of 'a': " + index);
        // System.out.println("Last index of 'a': " + lastIndex);
        // // System.out.println("Trimmed name: " + name);
        // // System.out.println(name);
        // // System.out.println(name.isEmpty());
        // if (name.isEmpty()) {
        //     System.out.println("Name is empty");
        // } else {
        //     System.out.println("Hello " + name);
        // }
        // if (name.contains(" ")){
        //     System.out.println("Name contains space");
        // } else {
        //     System.out.println("Name does not contain space");
        // }

        if (name.equalsIgnoreCase("Java")) {
            System.out.println("Name is Java");
        } else {
            System.out.println("Name is not Java");
        }
    }
}
