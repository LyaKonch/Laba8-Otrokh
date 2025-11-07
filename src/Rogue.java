import java.util.HashMap;

public class Rogue extends CharacterClass {
    private String uniqueAbility;

    public Rogue() {
        this.name = "Розбійник";
        this.baseHp = 8;
        this.uniqueAbility = "Sneak Attack";
        this.bonuses = new HashMap<String, Integer>();
        this.bonuses.put("DEX", 10);
        this.bonuses.put("CHA", 10);
    }

    public String getUniqueAbility() {
        return uniqueAbility;
    }

    @Override
    public void talk() {
        System.out.println(this.name + " каже, поки не доказано - нічого не вкрадено");
    }

    @Override
    public void printAbilities() {
        System.out.println("Унікальна навичка: " + uniqueAbility);
    }
}
