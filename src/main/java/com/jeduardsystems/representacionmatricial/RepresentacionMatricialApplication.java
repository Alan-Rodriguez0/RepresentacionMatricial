package com.jeduardsystems.representacionmatricial;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.transform.Affine;
import javafx.stage.Stage;


public class RepresentacionMatricialApplication extends Application {

    @Override
    public void start(Stage primaryStage) {

        //Crea un rectángulo original sin transformaciones
        Rectangle originalRect = new Rectangle(50, 50, 100, 60);
        originalRect.setFill(Color.LIGHTGRAY);
        originalRect.setStroke(Color.BLACK);

        /* Dibuja un Rectángulo transformado con matriz afín combinando las tranformacionde de
         traslación, rotación, escalamiento y sesgado*/
        Rectangle transformedRect = new Rectangle(50, 50, 100, 60);
        transformedRect.setFill(Color.DARKBLUE);

        //Crea una tranformacion Afin para combinar varias tranformaciones geometricas
        Affine affine = new Affine();

        //Aplica la traslacion moviendo 150 unidades a la derecha y 100 hacia abajo
        affine.setTx(150);
        affine.setTy(100);

        //Añade una rotación de 30 grados alrededor del centro del rectángulo transformado
        affine.appendRotation(30, transformedRect.getX() + transformedRect.getWidth() / 2,
                transformedRect.getY() + transformedRect.getHeight() / 2);

        //Añade el escalado 1.5 veces en horizontal, 0.75 veces en vertical y también centrado
        affine.appendScale(1.5, 0.75, transformedRect.getX() + transformedRect.getWidth() / 2,
                transformedRect.getY() + transformedRect.getHeight() / 2);

        //Añade un sesgado horizontal con factor 0.3
        affine.appendShear(0.3, 0);

        //Aplica la transformación afín al rectángulo transformado
        transformedRect.getTransforms().add(affine);

        //Crea un objeto de tipo pane y un objeto de escena
        Pane root = new Pane(originalRect, transformedRect);
        Scene scene = new Scene(root, 600, 400);

        //Configura los detalles de la escena
        primaryStage.setTitle("Representacion matricial de las tranformaciones bidimensionales");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
