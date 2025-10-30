class Player{
    String name;
    int hp;
    int level;
    double exp;
}


public class Main {
    public static void main(String[] args) throws Exception {
        Player player1 = new Player();
        player1.name = "Jason";
        player1.hp = 999;
        player1.level = 99;
        player1.exp = 9.9999;

        System.out.println(player1.name);
        System.out.println(player1.hp);
        System.out.println(player1.level);
        System.out.println(player1.exp);
    }
}
