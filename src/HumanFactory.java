public class HumanFactory implements RaceAbstractFactory {
    @Override
    public CharacterRace createRace() {
        return new Human();
    }
}