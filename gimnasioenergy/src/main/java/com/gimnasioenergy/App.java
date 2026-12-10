package com.gimnasioenergy;

import com.gimnasioenergy.Vista.VistaPrincipal;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class App extends Application
{   
    private VistaPrincipal vPrincipal = new VistaPrincipal();

    @Override
    public void start(Stage stage) throws Exception 
    {   
        HBox hb_final = vPrincipal.getVista();
        Scene scene = new Scene(hb_final, 720, 480);
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) 
    {
        launch(args);
    }
}
