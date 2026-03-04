public class Troll extends Fiender {

    public Troll(String Name, int Hp, int Styrka) {
        super(Name, Hp, Styrka);
    }

    public void attack() {
        System.out.println(Name + "Slår med svärd");
    }
    
}
