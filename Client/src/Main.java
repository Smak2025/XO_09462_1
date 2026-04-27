import ru.gr09462.net.Client;
import ru.gr09462.ui.GameWindow;

void main() {
    try {
        var client = new Client("localhost", 9462);
        var ui = new GameWindow();

        ui.setVisible(true);
    } catch (IOException e) {
        System.out.println("Ошибка подключения");
        System.out.println(e.getMessage());
    }
}