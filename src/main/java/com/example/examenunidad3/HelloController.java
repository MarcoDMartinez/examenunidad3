package com.example.examenunidad3;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;

public class HelloController {
    @FXML
    private Label welcomeText;
    @FXML
    private Circle circulo;
    @FXML
    private Rectangle rectangulo;
    @FXML
    private Rectangle cuadrado;
    @FXML
    private TextField Campo1;
    @FXML
    private TextField Campo2;

    @FXML
    protected void onCirculo(){
        circulo.setVisible(true);
        rectangulo.setVisible(false);
        cuadrado.setVisible(false);
        Campo1.setVisible(true);
        Campo2.setVisible(false);
    }

    @FXML
    protected void onRectangulo(){
        circulo.setVisible(false);
        rectangulo.setVisible(true);
        cuadrado.setVisible(false);
        Campo1.setVisible(true);
        Campo2.setVisible(true);
    }

    @FXML
    protected void onCuadrado(){
        circulo.setVisible(false);
        rectangulo.setVisible(false);
        cuadrado.setVisible(true);
        Campo1.setVisible(true);
        Campo2.setVisible(false);
    }

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }

    @FXML
    protected void onLimpiar(){
        circulo.setVisible(false);
        rectangulo.setVisible(false);
        cuadrado.setVisible(false);
        Campo1.setText("");
        Campo2.setText("");
        Campo1.setVisible(false);
        Campo2.setVisible(false);
    }

    @FXML
    protected void onCampo1(){

    }
}
