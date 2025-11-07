import java.util.ArrayList;
import java.util.List;

public class Character implements DataElement {

    private List<DataElement> items;
    private String name;
    private int totalHp;

    private Stats stats;
    private CharacterRace race;
    private CharacterClass chClass;

    public Character(String name, Stats stats, CharacterRace race, CharacterClass chClass) {
        this.name = name;
        this.stats = stats;
        this.race = race;
        this.chClass = chClass;

        chClass.bonuses.forEach(stats::applyBonus);
        race.applyBonuses(stats);

        int conScore = stats.getStat("CON");
        int conBonus = (int) Math.floor(conScore / 2.0) - 5;
        this.totalHp = chClass.getBaseHp() + conBonus;

        this.items = new ArrayList<>();
        this.items.add(this.stats);
        this.items.add(this.race);
        this.items.add(this.chClass);
    }

    public String getName() { return name; }
    public int getTotalHp() { return totalHp; }
    public Stats getStats() { return stats; }
    public CharacterRace getRace() { return race; }
    public CharacterClass getChClass() { return chClass; }

    @Override
    public String toString() {
        return name + " (" + race.getName() + " " + chClass.getName() + ")";
    }

    @Override
    public void accept(DataElementsVisitor visitor) {
        visitor.visit(this);
        for (DataElement element : items) {
            element.accept(visitor);
        }
    }
}
