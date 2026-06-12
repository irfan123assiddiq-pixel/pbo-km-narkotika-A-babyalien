module com.example.kms_java {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.kms_java to javafx.fxml;
    exports com.example.kms_java;
}