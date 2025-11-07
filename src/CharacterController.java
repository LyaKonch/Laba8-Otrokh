import java.io.IOException;

public class CharacterController {
    private CharacterGeneratorModel model;
    private CharacterView view;

    public CharacterController(CharacterGeneratorModel model, CharacterView view) {
        this.model = model;
        this.view = view;
        updateStatsView();
    }

    public void initController() {
        view.addGenerateStatsListener(e -> generateStats());
        view.addSaveStatsListener(e -> saveStats());
        view.addLoadStatsListener(e -> loadStats());
        view.addCreateCharacterListener(e -> createCharacter());
        view.addExportListener(e -> exportCharacters());

        view.addCharacterListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                displaySelectedCharacter();
            }
        });
    }

    private void generateStats() {
        model.generateNewStats();
        updateStatsView();

        view.clearListSelection();
        view.setNameInput("");
    }

    private void saveStats() {
        model.saveCurrentStats();
        view.showMessage("Поточні характеристики збережено!");
    }

    private void loadStats() {
        model.loadSavedStats();
        updateStatsView();
    }

    private void createCharacter() {
        try {
            String name = view.getNameInput();
            if (name.trim().isEmpty()) {
                view.showMessage("Ім'я не може бути порожнім!");
                return;
            }

            model.createCharacter(
                    name,
                    view.getRaceInput(),
                    view.getClassInput()
            );

            updateCharacterListView();
            view.showMessage("Персонажа '" + name + "' створено!");

        } catch (Exception e) {
            view.showMessage("Помилка створення: " + e.getMessage());
        }
    }

    private void exportCharacters() {
        try {
            String filename = "characters_export.json";
            model.exportCharactersToJson(filename);
            view.showMessage("Успішно експортовано " +
                    model.getCreatedCharacters().size() +
                    " персонажів у " + filename);
        } catch (IOException e) {
            view.showMessage("Помилка експорту: " + e.getMessage());
        }
    }

    private void updateStatsView() {
        view.setStatsArea(model.getCurrentStats().toString());
    }

    private void updateCharacterListView() {
        view.updateCharacterList(model.getCreatedCharacters());
    }

    private void displaySelectedCharacter() {
        Character selected = view.getSelectedCharacter();
        if (selected == null) {
            return;
        }
        view.setNameInput(selected.getName());
        view.setRaceInput(selected.getRace().getName());
        view.setClassInput(selected.getChClass().getName());
        view.setStatsArea(selected.getStats().toString());
    }
}
