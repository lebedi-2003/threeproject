package com.example.ek;

import javafx.beans.property.ReadOnlySetProperty;
import javafx.scene.control.Alert;

import java.sql.*;
import java.util.ConcurrentModificationException;

public class DBHandler {
    private Connection connection;

    public void DBConnection() throws SQLException, ClassNotFoundException{
        Class.forName("org.postgresql.Driver");
        String url = "jdbc:postgresql://localhost:5432/obyv";
        String user = "postgres";
        String password = "leb1";
        try{
            connection = DriverManager.getConnection(url, user, password);
        } catch (SQLException e){
            System.out.println("Нет подключения к БД");
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Ошибка");
            alert.setContentText("Нет подключения К БД");
        }
    }

    public ResultSet executeQuery(String query) throws SQLException, ClassNotFoundException{
        if (connection == null || connection.isClosed()){
            System.out.println("Соединение не открыто");
        } else {
            PreparedStatement pr = connection.prepareStatement(query);
            ResultSet rs = pr.executeQuery();
            return rs;
        }
        return null;
    }
}
