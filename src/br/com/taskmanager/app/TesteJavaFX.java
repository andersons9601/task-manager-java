package br.com.taskmanager.app;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class TesteJavaFX extends Application {
    @Override
    public void start(Stage palco) {
        Label texto = new Label("JavaFX está funcionando!");
        Scene cena = new Scene(new StackPane(texto), 400, 300);
        palco.setTitle("Teste TaskManager");
        palco.setScene(cena);
        palco.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}