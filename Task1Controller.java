package lab3;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

public class Task1Controller {

    public static VBox createPane() {
        // Поля вводу
        TextField tfA = new TextField("4");
        TextField tfB = new TextField("5");
        TextField tfC = new TextField("6");

        // Мітка результату
        Label resultLabel = new Label("Результат: A=?, B=?, C=?");
        resultLabel.setStyle("-fx-font-weight: bold;");

        // Кнопка
        Button btn = new Button("Обчислити");
        btn.setOnAction(e -> {
            try {
                int a = Integer.parseInt(tfA.getText().trim());
                int b = Integer.parseInt(tfB.getText().trim());
                int c = Integer.parseInt(tfC.getText().trim());

                // Циклічна заміна: A→B, B→C, C→A
                int newA = c;
                int newB = a;
                int newC = b;

                // Вивід у Label
                resultLabel.setText(String.format("Результат: A=%d, B=%d, C=%d", newA, newB, newC));

                // Alert — інформаційне вікно
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Циклічна заміна");
                alert.setHeaderText("Обчислення завершено");
                alert.setContentText(String.format("A = %d → B = %d → C = %d → A = %d", a, b, c, newA));
                alert.show();

            } catch (NumberFormatException ex) {
                Utils.showError("Введіть цілі числа в поля A, B, C!");
            }
        });

        // VBox — вертикальний контейнер
        VBox vbox = new VBox(12,
                new Label("A:"), tfA,
                new Label("B:"), tfB,
                new Label("C:"), tfC,
                btn,
                resultLabel
        );
        vbox.setPadding(new Insets(20));
        vbox.setStyle("-fx-background-color: #f0f8ff; -fx-border-color: #ccc; -fx-border-radius: 5;");

        return vbox;
    }
}