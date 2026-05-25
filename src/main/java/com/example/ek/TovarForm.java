package com.example.ek;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.io.IOException;

public class TovarForm {

    @FXML
    private Button deleteButton;

    @FXML
    private Button dobavButton;

    @FXML
    private ComboBox<String> filterCB;

    @FXML
    private Label fioLabel;

    @FXML
    private Button nazadButton;

    @FXML
    private TextField poiskTF;

    @FXML
    private Label rolLabel;

    @FXML
    private ComboBox<String> sortCB;

    Service service = new Service();

    public void initialize(){
        if (service.getUser() == null){
            rolLabel.setText("Гость");
            fioLabel.setVisible(false);
        } else {
            rolLabel.setText(service.getUser().getRole());
            fioLabel.setText(service.getUser().getFullName());
            fioLabel.setVisible(true);
        }

        elementRole();
    }

    private void elementRole(){
        String rol = rolLabel.getText();

        switch (rol){
            case "Гость":
                poiskTF.setVisible(false);
                sortCB.setVisible(false);
                filterCB.setVisible(false);
                dobavButton.setVisible(false);
                deleteButton.setVisible(false);
                break;
            case "Авторизированный клиент":
                poiskTF.setVisible(false);
                sortCB.setVisible(false);
                filterCB.setVisible(false);
                dobavButton.setVisible(false);
                deleteButton.setVisible(false);
                break;
            case "Менеджер":
                poiskTF.setVisible(true);
                sortCB.setVisible(true);
                filterCB.setVisible(true);
                dobavButton.setVisible(false);
                deleteButton.setVisible(false);

                sortCB.getItems().addAll("Без сортировки", "По возрастанию", "По убыванию");
                sortCB.setValue("Без сортровки");

                filterCB.getItems().addAll("Все поставщики", "Обувь для вас", "Kari");
                filterCB.setValue("Все поставщики");
                break;
            case "Администратор":
                poiskTF.setVisible(true);
                sortCB.setVisible(true);
                filterCB.setVisible(true);
                dobavButton.setVisible(true);
                deleteButton.setVisible(true);

                sortCB.getItems().addAll("Без сортировки", "По возрастанию", "По убыванию");
                sortCB.setValue("Без сортровки");

                filterCB.getItems().addAll("Все поставщики", "Обувь для вас", "Kari");
                filterCB.setValue("Все поставщики");
                break;
            default:
                poiskTF.setVisible(true);
                sortCB.setVisible(true);
                filterCB.setVisible(true);
                dobavButton.setVisible(true);
                deleteButton.setVisible(true);

                sortCB.getItems().addAll("Без сортировки", "По возрастанию", "По убыванию");
                sortCB.setValue("Без сортровки");

                filterCB.getItems().addAll("Все поставщики", "Обувь для вас", "Kari");
                filterCB.setValue("Все поставщики");
        }
    }

    public void nazad(ActionEvent actionEvent) throws IOException {
        service.openForm("auth.fxml", "Авторизация");
        nazadButton.getScene().getWindow().hide();
        service.setUser(null);
    }
}
