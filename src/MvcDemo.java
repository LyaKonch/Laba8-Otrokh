import javax.swing.*;

public class MvcDemo {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            CharacterGeneratorModel model = new CharacterGeneratorModel();

            CharacterView view = new CharacterView();

            CharacterController controller = new CharacterController(model, view);

            controller.initController();

            view.setVisible(true);
        });
    }
}
