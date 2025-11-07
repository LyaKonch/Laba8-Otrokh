
public class ElementVisitor implements DataElementsVisitor{

    @Override
    public void visit(Character character) {
        // Дія для самого Персонажа:
        System.out.println("+++ Починаємо огляд персонажа: " + character.getName() + " " + character.getTotalHp() + " Hp +++");
    }

    @Override
    public void visit(Stats stats) {
        System.out.println("\t[Огляд]: Характеристики " + stats.toString());
    }

    @Override
    public void visit(CharacterClass chClass) {
        System.out.println("\t[Огляд]: Клас персонажа: " + chClass.getName() + " (Базове HP: " + chClass.getBaseHp() + ")");
    }

    @Override
    public void visit(CharacterRace chRace) {
        System.out.println("\t[Огляд]: Раса персонажа: " + chRace.getName());
        System.out.print("\t[Огляд]: Расовий клич: ");
        chRace.talk();
    }
}
