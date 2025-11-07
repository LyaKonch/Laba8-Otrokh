public interface DataElementsVisitor {
    void visit(Character character);
    void visit(Stats stats);
    void visit(CharacterClass chClass);
    void visit(CharacterRace chRace);
}
