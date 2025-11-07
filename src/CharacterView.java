import javax.swing.*;
import java.awt.*;
import java.util.List;

public class CharacterView extends JFrame {

    private JTextField nameField = new JTextField(15);
    private JComboBox<String> raceCombo = new JComboBox<>(new String[]{"Людина", "Гоблін"});
    private JComboBox<String> classCombo = new JComboBox<>(new String[]{"PALADIN", "ROGUE"});

    private JTextArea statsArea = new JTextArea(3, 30);

    private JButton generateStatsButton = new JButton("Кинути кубики");
    private JButton saveStatsButton = new JButton("Зберегти кидок");
    private JButton loadStatsButton = new JButton("Завантажити кидок");
    private JButton createCharacterButton = new JButton("Створити Персонажа");
    private JButton exportButton = new JButton("Експорт в JSON");

    private JList<Character> characterList;
    private DefaultListModel<Character> listModel;

    public CharacterView() {
        this.setTitle("Генератор персонажів (MVC)");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(400, 500);
        this.setLayout(new BorderLayout());

        JPanel topPanel = new JPanel(new GridLayout(4, 2));
        topPanel.add(new JLabel("Ім'я:"));
        topPanel.add(nameField);
        topPanel.add(new JLabel("Раса:"));
        topPanel.add(raceCombo);
        topPanel.add(new JLabel("Клас:"));
        topPanel.add(classCombo);
        topPanel.add(new JLabel("Характеристики:"));
        statsArea.setEditable(false);
        topPanel.add(new JScrollPane(statsArea));

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(generateStatsButton);
        buttonPanel.add(saveStatsButton);
        buttonPanel.add(loadStatsButton);
        buttonPanel.add(createCharacterButton);
        buttonPanel.add(exportButton);

        listModel = new DefaultListModel<>();
        characterList = new JList<>(listModel);
        characterList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.add(new JLabel("Створені персонажі:"), BorderLayout.NORTH);

        centerPanel.add(new JScrollPane(characterList), BorderLayout.CENTER);

        this.add(topPanel, BorderLayout.NORTH);
        this.add(centerPanel, BorderLayout.CENTER);
        this.add(buttonPanel, BorderLayout.SOUTH);

        this.pack();
        this.setLocationRelativeTo(null);
    }

    public String getNameInput() { return nameField.getText(); }
    public String getRaceInput() { return (String) raceCombo.getSelectedItem(); }
    public String getClassInput() { return (String) classCombo.getSelectedItem(); }

    public void setStatsArea(String stats) { statsArea.setText(stats); }
    public void setNameInput(String name) { nameField.setText(name); }
    public void setRaceInput(String race) { raceCombo.setSelectedItem(race); }
    public void setClassInput(String classType) { classCombo.setSelectedItem(classType); }

    public void updateCharacterList(List<Character> characters) {
        listModel.clear();
        for (Character c : characters) {
            listModel.addElement(c);
        }
    }

    public void addCharacterListSelectionListener(javax.swing.event.ListSelectionListener l) {
        characterList.addListSelectionListener(l);
    }

    public Character getSelectedCharacter() {
        return characterList.getSelectedValue();
    }

    public void clearListSelection() {
        characterList.clearSelection();
    }

    public void addGenerateStatsListener(java.awt.event.ActionListener l) { generateStatsButton.addActionListener(l); }
    public void addSaveStatsListener(java.awt.event.ActionListener l) { saveStatsButton.addActionListener(l); }
    public void addLoadStatsListener(java.awt.event.ActionListener l) { loadStatsButton.addActionListener(l); }
    public void addCreateCharacterListener(java.awt.event.ActionListener l) { createCharacterButton.addActionListener(l); }
    public void addExportListener(java.awt.event.ActionListener l) { exportButton.addActionListener(l); }

    public void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }
}
