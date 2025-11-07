package lab3;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

public class Task2Controller {

    private static final String[] MONTHS = {
            "", "січень", "лютий", "березень", "квітень", "травень", "червень",
            "липень", "серпень", "вересень", "жовтень", "листопад", "грудень"
    };

    public static VBox createPane() {
        TextField tfMonth = new TextField();
        tfMonth.setPromptText("Введіть номер від 1 до 12");

        Label resultLabel = new Label("Назва місяця: ?");
        resultLabel.setStyle("-fx-font-weight: bold;");

        Button btn = new Button("Показати назву");
        btn.setOnAction(e -> {
            try {
                int m = Integer.parseInt(tfMonth.getText().trim());
                if (m < 1 || m > 12) {
                    throw new IllegalArgumentException("Номер має бути від 1 до 12");
                }

                String monthName = MONTHS[m];
                resultLabel.setText("Назва місяця: " + monthName);

                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Місяць");
                alert.setHeaderText("Номер " + m);
                alert.setContentText(monthName.toUpperCase());
                alert.show();

            } catch (NumberFormatException ex) {
                Utils.showError("Введіть число від 1 до 12!");
            } catch (IllegalArgumentException ex) {
                Utils.showError(ex.getMessage());
            }
        });

        VBox vbox = new VBox(12,
                new Label("Номер місяця (1-12):"), tfMonth,
                btn,
                resultLabel
        );
        vbox.setPadding(new Insets(20));
        vbox.setStyle("-fx-background-color: #f8fff0; -fx-border-color: #ccc; -fx-border-radius: 5;");

        return vbox;
    }
}