
public class Ch41OverloadedConstructors {
    static class User{
    String username;
    String email;
    int age;

    User(String username){
        this.username = username;
        this.age = 0;
        this.email = "Not provided";
    }

    User(String username, String email){
        this.username = username;
        this.age = 0;
        this.email = email;
    }
    User(String username, String email, int age){
        this.username = username;
        this.age = age;
        this.email = email;
    }
    User(){
        this.username = "Guest";
        this.age = 0;
        this.email = "Not provided";
    }
}
    public static void main(String[] args) {
        User user1 = new User("s");
        System.out.println(user1.username);
        System.out.println(user1.email);
        System.out.println(user1.age);

        User user2 = new User("User", "user@example.com");
        System.out.println(user2.username);
        System.out.println(user2.email);
        System.out.println(user2.age);

        User user3 = new User("Test", "user@mail.com", 29);
        System.out.println(user3.username);
        System.out.println(user3.email);
        System.out.println(user3.age);

        User user4 = new User();
        System.out.println(user4.username);
        System.out.println(user4.email);
        System.out.println(user4.age);

    }
}
