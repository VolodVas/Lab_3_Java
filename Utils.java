package lab3;

import javafx.scene.control.Alert;

public class Utils {
    public static void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Помилка");
        alert.setContentText(message);
        alert.show();
    }
}