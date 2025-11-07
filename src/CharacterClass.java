import java.util.Map;

public abstract class CharacterClass implements DataElement{
    protected String name;
    protected int baseHp;
    protected Map<String, Integer> bonuses;

    public String getName() {
        return name;
    }

    public int getBaseHp() {
        return baseHp;
    }

    public abstract void talk();

    public abstract void printAbilities();

    @Override
    public void accept(DataElementsVisitor visitor) {
        visitor.visit(this);
    }
}
