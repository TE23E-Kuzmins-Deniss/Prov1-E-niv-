public class Fiender{
        protected String Name;
        protected int Hp;
        protected int Styrka;

        public Fiender(String Name, int Hp, int Styrka) {
        this.Name = Name;
        this.Hp = Hp;
        this.Styrka = Styrka;
        }

        public void förflyttning() {
            System.out.println(Name + "förflytar sig");
        }

        public void attack() {
            System.out.println(Name + "attackerar");
        }
}
