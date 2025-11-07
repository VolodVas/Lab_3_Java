package lab3;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.stage.Stage;

public class MainApp extends Application {

    @Override
    public void start(Stage stage) {
        TabPane tabPane = new TabPane();

        Tab tab1 = new Tab("Завдання 1: Циклічна заміна", Task1Controller.createPane());
        Tab tab2 = new Tab("Завдання 2: Місяці", Task2Controller.createPane());

        tab1.setClosable(false);
        tab2.setClosable(false);

        tabPane.getTabs().addAll(tab1, tab2);

        Scene scene = new Scene(tabPane, 500, 350);
        stage.setTitle("Лабораторна №3 – Варіант 11");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}