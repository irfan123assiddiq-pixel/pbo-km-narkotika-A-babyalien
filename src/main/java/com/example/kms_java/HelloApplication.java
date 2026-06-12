package com.example.kms_java;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        // Membaca file desain FXML yang sudah kita isi tadi
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));

        // Mengatur resolusi jendela aplikasi (Lebar 800px, Tinggi 600px)
        Scene scene = new Scene(fxmlLoader.load(), 800, 600);

        // Memberikan judul pada jendela Windows GUI
        stage.setTitle("Knowledge Management System (KMS) Putusan Narkotika v1.0");
        stage.setScene(scene);
        stage.show(); // Menampilkan jendela ke layar
    }

    public static void main(String[] args) {
        launch();
    }
}
