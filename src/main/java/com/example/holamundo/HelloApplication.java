
package com.example.holamundo;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.control.Button;

public class HelloApplication extends Application {

    @Override
    public void start(Stage stage) {

        Label etiqueta = new Label("¡Hola Mundo ESFOT!");
        Label nombre = new Label("Sebastian Matias");
        Label resultado = new Label("");
        Label saltodelinea1 = new Label("");
        Label saltodelinea2 = new Label("");
        Label saltodelinea3 = new Label("");
        Label saltodelinea4 = new Label("");
        Label saltodelinea5 = new Label("");

        Button btnSaludar = new Button("Saludar");
        Button btnCaMbiarNombre = new Button("Cambiar Nombre");
        Button btnLimpiar = new Button("Limpiar");
        Button btnCalcular = new Button("Calcular");

        // NUEVOS BOTONES DE LA CALCULADORA
        Button btnSumar = new Button("Sumar");
        Button btnRestar = new Button("Restar");
        Button btnMultiplicar = new Button("Multiplicar");
        Button btnDividir = new Button("Dividir");

        TextField campo1 = new TextField();
        TextField campo2 = new TextField();

        btnSaludar.setOnAction(evento -> {
            etiqueta.setText("Hola a todos!!!!!!!");
        });

        btnLimpiar.setOnAction(evento -> {
            etiqueta.setText("");
            nombre.setText("");
            campo1.setText("");
            campo2.setText("");
            resultado.setText("");
        });


        btnCaMbiarNombre.setOnAction(evento -> {
            nombre.setText("Matias Sebastian");
        });

        // SUMA
        btnSumar.setOnAction(evento -> {
            int a, b;
            a = Integer.parseInt(campo1.getText());
            b = Integer.parseInt(campo2.getText());
            int c = a + b;
            resultado.setText(String.valueOf(c));
        });

        // RESTA
        btnRestar.setOnAction(evento -> {
            int a, b;
            a = Integer.parseInt(campo1.getText());
            b = Integer.parseInt(campo2.getText());
            int c = a - b;
            resultado.setText(String.valueOf(c));
        });

        // MULTIPLICACIÓN
        btnMultiplicar.setOnAction(evento -> {
            int a, b;
            a = Integer.parseInt(campo1.getText());
            b = Integer.parseInt(campo2.getText());
            int c = a * b;
            resultado.setText(String.valueOf(c));
        });

        // DIVISIÓN
        btnDividir.setOnAction(evento -> {
            int a, b;
            a = Integer.parseInt(campo1.getText());
            b = Integer.parseInt(campo2.getText());

            if (b != 0) {
                int c = a / b;
                resultado.setText(String.valueOf(c));
            } else {
                resultado.setText("No se puede dividir para cero");
            }
        });

        VBox contenedor = new VBox();

        contenedor.setAlignment(Pos.CENTER);
        contenedor.setSpacing(5);

        contenedor.getChildren().add(etiqueta);
        contenedor.getChildren().add(saltodelinea1);
        contenedor.getChildren().add(btnSaludar);
        contenedor.getChildren().add(saltodelinea2);
        contenedor.getChildren().add(btnLimpiar);
        contenedor.getChildren().add(saltodelinea3);
        contenedor.getChildren().add(nombre);
        contenedor.getChildren().add(saltodelinea4);
        contenedor.getChildren().add(btnCaMbiarNombre);
        contenedor.getChildren().add(saltodelinea5);

        // CALCULADORA
        contenedor.getChildren().add(campo1);
        contenedor.getChildren().add(campo2);
        contenedor.getChildren().add(btnSumar);
        contenedor.getChildren().add(btnRestar);
        contenedor.getChildren().add(btnMultiplicar);
        contenedor.getChildren().add(btnDividir);


        contenedor.getChildren().add(resultado);

        Scene escena = new Scene(contenedor, 600, 500);

        stage.setTitle("Mi primera aplicación");
        stage.setScene(escena);
        stage.show();
    }
}
