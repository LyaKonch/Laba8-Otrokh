public abstract class CharacterRace implements DataElement{
    protected String name;

    public String getName() {
        return name;
    }

    public abstract void applyBonuses(Stats stats);

    public abstract void talk();

    @Override
    public void accept(DataElementsVisitor visitor) {
        visitor.visit(this);
    }
}
