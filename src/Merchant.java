public class Merchant extends GameCharacter {
    private String item;

    public Merchant(String name, int level, String item) {
        super(name, level);
        this.item = item;
    }

    public String getItem() {
        return item;
    }

    @Override
    public String getRole() {
        return "Merchant";
    }

    @Override
    public String toString() {
        return super.toString() + "\n\tSells: " + item;
    }
}