public class Hero extends GameCharacter {
    private int heroId;
    private String heroClass;

    public Hero(String name, int level, String heroClass, int heroId) {
        super(name, level);
        if (heroClass.equals("Warrior") || heroClass.equals("Mage")) {
            this.heroClass = heroClass;
        } else {
            this.heroClass = "Warrior";
        }
        this.heroId = heroId;
    }

    public int getHeroId() {
        return heroId;
    }

    public String getHeroClass() {
        return heroClass;
    }

    @Override
    public String getRole() {
        return heroClass;
    }

    @Override
    public int attack(int power) {
        return super.attack(power) * 2;
    }

    public String useSpecial() {
        return getName() + " has no special move.";
    }

    @Override
    public String toString() {
        return "#" + heroId + " " + super.toString();
    }
}