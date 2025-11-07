public class Stats implements DataElement{
    private int strength;
    private int dexterity;
    private int constitution;
    private int intelligence;
    private int wisdom;
    private int charisma;

    private Dice dice = new Dice();

    public Stats() {
        generate();
    }

    public void generate() {
        this.strength = dice.rollStat();
        this.dexterity = dice.rollStat();
        this.constitution = dice.rollStat();
        this.intelligence = dice.rollStat();
        this.wisdom = dice.rollStat();
        this.charisma = dice.rollStat();
    }

    public int getStat(String statName) {
        switch (statName.toUpperCase()) {
            case "STR": return this.strength;
            case "DEX": return this.dexterity;
            case "CON": return this.constitution;
            case "INT": return this.intelligence;
            case "WIS": return this.wisdom;
            case "CHA": return this.charisma;
            default: return 0;
        }
    }

    public void applyBonus(String statName, int bonus) {
        switch (statName.toUpperCase()) {
            case "STR": this.strength += bonus; break;
            case "DEX": this.dexterity += bonus; break;
            case "CON": this.constitution += bonus; break;
            case "INT": this.intelligence += bonus; break;
            case "WIS": this.wisdom += bonus; break;
            case "CHA": this.charisma += bonus; break;
        }
    }

    @Override
    public String toString() {
        return String.format("STR: %2d, DEX: %2d, CON: %2d, INT: %2d, WIS: %2d, CHA: %2d",
                strength, dexterity, constitution, intelligence, wisdom, charisma);
    }

    private String getStateString() {
        return strength + "," + dexterity + "," + constitution + "," +
                intelligence + "," + wisdom + "," + charisma;
    }

    public Memento saveStateToMemento() {
        return new Memento(getStateString());
    }

    public void getStateFromMemento(Memento memento) {
        if (memento == null) return;
        String[] state = memento.getState().split(",");
        this.strength = Integer.parseInt(state[0]);
        this.dexterity = Integer.parseInt(state[1]);
        this.constitution = Integer.parseInt(state[2]);
        this.intelligence = Integer.parseInt(state[3]);
        this.wisdom = Integer.parseInt(state[4]);
        this.charisma = Integer.parseInt(state[5]);
    }

    @Override
    public void accept(DataElementsVisitor visitor) {
        visitor.visit(this);
    }
}
