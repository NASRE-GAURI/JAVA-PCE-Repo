package polymorphism_pkg;

public class A {
    public static void main(String[] args) {
        Tendulkar t = new ArjunTendulakar();
        t.job();
        t.Profession();
        ((ArjunTendulakar)t).smoke();                 //down casting

    }
}
class Tendulkar{
    void job(){
        System.out.println("play criket");
    }
    void Profession(){
        System.out.println("he is a batsman");
    }
}
 class ArjunTendulakar extends Tendulkar{
    void profession(){
        System.out.println("He is a ballar");
    }
    void smoke(){
        System.out.println("he smoke sometimes");
    }
 }

