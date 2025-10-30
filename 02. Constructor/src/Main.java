class Weapon{
    String name;
    int atk;
    int level;
    double exp;

    // Weapon(){
    //     System.out.println("Halo Dunia");
    // }

    Weapon(String name, int atk, int level, double exp){
        this.name = name;
        this.atk = atk;
        this.level = level;
        this.exp = exp;

        System.out.println(name);
        System.out.println(atk);
        System.out.println(level);
        System.out.println(exp);
    }
}


public class Main {
    public static void main(String[] args) throws Exception {
        Weapon weapon1 = new Weapon("Excalibur", 9999, 99, 9.99999);
        // weapon1.name = "Jason";
        // weapon1.atk = 999;
        // weapon1.level = 99;
        // weapon1.exp = 9.9999;

        // System.out.println(weapon1.name);
        // System.out.println(weapon1.atk);
        // System.out.println(weapon1.level);
        // System.out.println(weapon1.exp);
    }
}
