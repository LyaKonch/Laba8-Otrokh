import org.json.simple.JSONArray;
import org.json.simple.JSONObject;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;

public class CharacterGeneratorModel {

    private Stats currentStats;
    private CareTaker statsCareTaker;
    private List<Character> createdCharacters;

    private ClassFactory classFactory;
    private RaceAbstractFactory humanFactory;
    private RaceAbstractFactory goblinFactory;

    public CharacterGeneratorModel() {
        this.currentStats = new Stats();
        this.statsCareTaker = new CareTaker();
        this.createdCharacters = new ArrayList<>();
        this.classFactory = new ClassFactory();
        this.humanFactory = new HumanFactory();
        this.goblinFactory = new GoblinFactory();
    }

    public Stats getCurrentStats() {
        return currentStats;
    }

    public void generateNewStats() {
        currentStats.generate();
    }

    public void saveCurrentStats() {
        statsCareTaker.add(currentStats.saveStateToMemento());
    }

    public void loadSavedStats() {
        currentStats.getStateFromMemento(statsCareTaker.get());
    }

    public List<Character> getCreatedCharacters() {
        return createdCharacters;
    }

    public void createCharacter(String name, String raceType, String classType) {
        RaceAbstractFactory raceFactory;
        if ("Людина".equals(raceType)) {
            raceFactory = humanFactory;
        } else {
            raceFactory = goblinFactory;
        }

        CharacterClass chClass = classFactory.getClass(classType);

        Stats characterStats = new Stats();
        characterStats.getStateFromMemento(currentStats.saveStateToMemento());

        Character newChar = new Character(name, characterStats, raceFactory.createRace(), chClass);
        createdCharacters.add(newChar);
    }


    public void exportCharactersToJson(String filePath) throws IOException {
        JSONArray characterList = new JSONArray();

        for (Character character : createdCharacters) {
            JsonExportVisitor visitor = new JsonExportVisitor();
            character.accept(visitor);

            TreeMap<String, Object> charData = visitor.getCharacterData();
            JSONObject charJson = new JSONObject(charData);
            characterList.add(charJson);
        }

        try (FileWriter file = new FileWriter(filePath)) {
            file.write(characterList.toJSONString());
            file.flush();
        }
    }
}
