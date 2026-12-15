import java.util.ArrayList;

public class Party {
    private ArrayList<Hero> heroes;
    private ArrayList<Merchant> merchants;

    public Party(ArrayList<Hero> heroes, ArrayList<Merchant> merchants) {
        this.heroes = heroes;
        this.merchants = merchants;
    }

    public String getWarriors() {
        String result = "";
        for (Hero h : heroes) {
            if (h.getHeroClass().equals("Warrior")) {
                result += h.toString() + "\n";
            }
        }
        return result;
    }

    public String getMages() {
        String result = "";
        for (Hero h : heroes) {
            if (h.getHeroClass().equals("Mage")) {
                result += h.toString() + "\n";
            }
        }
        return result;
    }

    public int totalAttack(int power) {
        int total = 0;
        for (Hero h : heroes) {
            total += h.attack(power);
        }
        return total;
    }

    public String useSpecials() {
        String result = "";
        for (Hero h : heroes) {
            result += h.useSpecial() + "\n";
        }
        return result;
    }

    @Override
    public String toString() {
        String result = "HEROES\n";
        for (Hero h : heroes) {
            result += h.toString() + "\n";
        }
        result += "MERCHANTS\n";
        for (Merchant m : merchants) {
            result += m.toString() + "\n";
        }
        return result;
    }
}