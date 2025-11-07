public class Goblin extends CharacterRace {
    public Goblin() {
        this.name = "Гоблін";
    }

    public String getTalkPhrase() {
        return "Гоблін каже: 'Врємя - дєньгі!'";
    }

    @Override
    public void applyBonuses(Stats stats) {
        stats.applyBonus("DEX", 2);
        stats.applyBonus("CON", 1);
    }

    @Override
    public void talk() {
        System.out.println(getTalkPhrase());
    }
}
