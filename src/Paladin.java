import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class Paladin extends CharacterClass {
    private List<String> spells;

    public Paladin() {
        this.name = "Паладін";
        this.baseHp = 10;
        this.spells = Arrays.asList("Bless", "Aura of Life");
        this.bonuses = new HashMap<String, Integer>();
        this.bonuses.put("INT", 10);
        this.bonuses.put("WIS", 10);
    }

    public List<String> getSpells() {
        return spells;
    }

    @Override
    public void talk() {
        System.out.println(this.name + " каже : 'Слава Паладінам!'");
    }

    @Override
    public void printAbilities() {
        System.out.println("Навички та закляття: " + String.join(", ", spells));
    }
}
