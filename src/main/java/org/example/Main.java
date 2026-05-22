package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage primaryStage) {
        Label titulo = new Label("Selecciona tu país de residencia:");
        //Creamos la comboBox para crear la lista de paises
        ComboBox<String> comboPaises = new ComboBox<>();
        comboPaises.getItems().addAll("España", "México", "Argentina", "Colombia", "Perú");

        Button botonConfirmar = new Button("Confirmar País");
        Label mensaje = new Label();
//Hacemos que si se presiona el boton de confirmar diga el pais que has seleccionado
        botonConfirmar.setOnAction(event -> {
            String paisElegido = comboPaises.getValue();
            if (paisElegido != null) {
                mensaje.setText("Has seleccionado: " + paisElegido);
            } else {
                mensaje.setText("Por favor, selecciona un país primero.");
            }
        });

        VBox layout = new VBox(15, titulo, comboPaises, botonConfirmar, mensaje);
        layout.setPadding(new Insets(20));

        Scene scene = new Scene(layout, 300, 200);
        primaryStage.setTitle("Ejercicio 12 - ComboBox");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}