public class GoblinFactory implements RaceAbstractFactory {
    @Override
    public CharacterRace createRace() {
        return new Goblin();
    }
}
