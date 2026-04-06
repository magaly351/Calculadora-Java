module org.example.calculadorajava {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.calculadorajava to javafx.fxml;
    exports org.example.calculadorajava;
}