import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        System.out.println("PART 1");
        Merchant mira = new Merchant("Mira", 4, "Health Potions");
        Merchant grub = new Merchant("Grub", -2, "Rusty Keys");

        System.out.println("1. getName: " + mira.getName());
        System.out.println("2. getLevel: " + mira.getLevel());
        System.out.println("3. Level < 1 -> 1: " + grub.getLevel());
        System.out.println("4. getRole: " + mira.getRole());
        System.out.println("5. Inherited attack: " + mira.attack(5));
        System.out.println("6. Power < 1: " + mira.attack(0));
        System.out.println("7. Power > 10: " + mira.attack(15));
        System.out.println("8. toString:\n" + mira);


        System.out.println("\nPART 2");
        Hero aria = new Hero("Aria", 5, "Warrior", 1);
        Hero zed = new Hero("Zed", 3, "Mage", 2);
        Hero bo = new Hero("Bo", 2, "Ninja", 3);

        System.out.println("10. (First hero ID): " + aria.getHeroId());
        System.out.println("11. (Second hero ID): " + zed.getHeroId());
        System.out.println("12. (Invalid class -> Warrior): " + bo.getHeroClass());
        System.out.println("13. (getRole): " + zed.getRole());
        System.out.println("14. (Hero attack): " + aria.attack(5));
        System.out.println("15. (Hero attack, power < 1): " + aria.attack(-3));
        System.out.println("16. (toString): " + aria);
        System.out.println("17. (toString, invalid class): " + bo);


        System.out.println("\nPART 3");
        Champion kai = new Champion("Kai", 9, "Mage", 4, "Meteor Storm");
        Champion rook = new Champion("Rook", 8, "Paladin", 5, "Shield Slam");

        System.out.println("18. (Champion ID): " + kai.getHeroId());
        System.out.println("19. (Invalid class -> Warrior): " + rook.getHeroClass());
        System.out.println("20. (getRole): " + kai.getRole());
        System.out.println("21. (Champion attack): " + kai.attack(5));
        System.out.println("22. (Champion attack, power > 10): " + kai.attack(99));
        System.out.println("23. (useSpecial): " + kai.useSpecial());
        System.out.println("24. (toString):\n" + kai);
        System.out.println("25. (toString, invalid class):\n" + rook);


        System.out.println("\n PART 4");
        ArrayList<Hero> heroes = new ArrayList<Hero>();
        heroes.add(aria);
        heroes.add(zed);
        heroes.add(kai);
        heroes.add(rook);

        ArrayList<Merchant> merchants = new ArrayList<Merchant>();
        merchants.add(mira);

        Party party = new Party(heroes, merchants);

        System.out.println("26. (getWarriors):");
        System.out.print(party.getWarriors());

        System.out.println("27. (getMages):");
        System.out.print(party.getMages());

        System.out.println("28. (totalAttack): " + party.totalAttack(5));

        System.out.println("29. (useSpecials):");
        System.out.print(party.useSpecials());

        System.out.println("30. (toString):");
        System.out.print(party);

        System.out.println("\n31. (One list, many types):");
        ArrayList<GameCharacter> everyone = new ArrayList<GameCharacter>();
        everyone.add(mira);
        everyone.add(aria);
        everyone.add(kai);
        for (GameCharacter c : everyone) {
            System.out.println(c.getName() + " the " + c.getRole() + " attacks for " + c.attack(5));
        }
    }
}