module com.example.ek {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens com.example.ek to javafx.fxml;
    exports com.example.ek;
}