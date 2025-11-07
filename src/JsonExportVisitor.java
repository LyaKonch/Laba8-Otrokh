import java.util.TreeMap;

public class JsonExportVisitor implements DataElementsVisitor {

    private TreeMap<String, Object> characterData;

    public JsonExportVisitor() {
        this.characterData = new TreeMap<>();
    }

    public TreeMap<String, Object> getCharacterData() {
        return characterData;
    }

    @Override
    public void visit(Character character) {
        characterData.put("name", character.getName());
        characterData.put("totalHp", character.getTotalHp());
    }

    @Override
    public void visit(Stats stats) {
        TreeMap<String, Integer> statsMap = new TreeMap<>();
        statsMap.put("STR", stats.getStat("STR"));
        statsMap.put("DEX", stats.getStat("DEX"));
        statsMap.put("CON", stats.getStat("CON"));
        statsMap.put("INT", stats.getStat("INT"));
        statsMap.put("WIS", stats.getStat("WIS"));
        statsMap.put("CHA", stats.getStat("CHA"));

        characterData.put("stats", statsMap);
    }

    @Override
    public void visit(CharacterClass chClass) {
        characterData.put("class", chClass.getName());
        characterData.put("baseHp", chClass.getBaseHp());

        if (chClass instanceof Paladin) {
            characterData.put("abilities", ((Paladin) chClass).getSpells());
        } else if (chClass instanceof Rogue) {
            characterData.put("abilities", ((Rogue) chClass).getUniqueAbility());
        }
    }

    @Override
    public void visit(CharacterRace chRace) {
        characterData.put("race", chRace.getName());

        if (chRace instanceof Human) {
            characterData.put("talkPhrase", ((Human) chRace).getTalkPhrase());
        } else if (chRace instanceof Goblin) {
            characterData.put("talkPhrase", ((Goblin) chRace).getTalkPhrase());
        }
    }
}
