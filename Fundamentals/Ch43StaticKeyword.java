public class Ch43StaticKeyword {
    static class Friend{
        String username;
        static int numOfFriends;

        Friend(String username){
            this.username = username;
            numOfFriends++;
        }

        static void showFriends(){
            System.out.println("You have "+ numOfFriends+ " total friends");

        }
    }
    public static void main(String[] args) {

        Friend friend1 = new Friend("Spongebob");
        Friend friend2 = new Friend("Patrick");
        Friend friend3 = new Friend("Squidward");

        // System.out.println(Friend.numOfFriends);
        Friend.showFriends();

    }
}
