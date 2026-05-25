package com.example.ek;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

import java.io.IOException;
import java.security.AsymmetricKey;

public class Service {
    private Alert alert;
    private static User user;

    public User getUser(){
        return user;
    }

    public void setUser(User user){
        this.user = user;
    }

    public void openForm(String nameForm, String titleForm) throws IOException{
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource(nameForm));
        Scene scene = new Scene(fxmlLoader.load(), 320, 240);
        Stage stage = new Stage();
        stage.setTitle(titleForm);
        stage.setScene(scene);
        stage.show();
    }

    public void openAlert(String title, String text, int type){
        if (type == 0){
            alert = new Alert(Alert.AlertType.WARNING);
        } else if (type == 1){
            alert = new Alert(Alert.AlertType.ERROR);
        } else {
            alert = new Alert(Alert.AlertType.INFORMATION);
        }
        alert.setTitle(title);
        alert.setContentText(text);
        alert.show();
    }
}
