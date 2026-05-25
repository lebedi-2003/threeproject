package com.example.ek;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AuthForm {

    @FXML
    private Button gostButton;

    @FXML
    private TextField loginTF;

    @FXML
    private PasswordField parolPF;

    @FXML
    private Button voitiButton;

    Service service = new Service();
    DBHandler dbHandler = new DBHandler();


    public void gost(ActionEvent actionEvent) throws IOException {
        service.openForm("tovar.fxml", "Товары");
        gostButton.getScene().getWindow().hide();
        service.setUser(null);
    }

    public void voiti(ActionEvent actionEvent) throws SQLException, ClassNotFoundException, IOException{
        String login = loginTF.getText();
        String parol = parolPF.getText();

        if (login.isEmpty()){
            service.openAlert("Предупреждение", "Заполните все поля", 0);
        } else if (parol.isEmpty()){
            service.openAlert("Предупреждение", "Заполните все поля", 0);
        } else {
            dbHandler.DBConnection();
            String query = String.format("SELECT s.fio, r.rol_sotrudnik " +
                    "FROM sotrydnik s "+
                    "INNER JOIN rol r ON s.rol_sotrudnik_id = r.id " +
                    "WHERE s.login = '%s' AND s.parol = '%s'", login, parol);

            ResultSet rs = dbHandler.executeQuery(query);

            if(rs.next()){
                String fio = rs.getString("fio");
                String rol = rs.getString("rol_sotrudnik");
                User user = new User(fio, rol);
                service.setUser(user);

                service.openForm("tovar.fxml", "Товары");
                voitiButton.getScene().getWindow().hide();
            } else {
                service.openAlert("Ошибка", "Логиин или пароль неверный", 1);
            }

        }
    }
}
