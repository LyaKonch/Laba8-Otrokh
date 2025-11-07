public class Human extends CharacterRace {
    public Human() {
        this.name = "Людина";
    }

    public String getTalkPhrase() {
        return "Людина каже: 'За Альянс!'";
    }

    @Override
    public void applyBonuses(Stats stats) {
        stats.applyBonus("STR", 1);
        stats.applyBonus("DEX", 1);
        stats.applyBonus("CON", 1);
        stats.applyBonus("INT", 1);
        stats.applyBonus("WIS", 1);
        stats.applyBonus("CHA", 1);
    }

    @Override
    public void talk() {
        System.out.println(getTalkPhrase());
    }
}
