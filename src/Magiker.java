public class Magiker extends Fiender {
    public Magiker(String Name, int Hp, int Manna) {
        super(Name, Hp, Manna);
    }

    public void attack() {
        System.out.println(Name + "Skjuter mana-blixtar");
    }
}
