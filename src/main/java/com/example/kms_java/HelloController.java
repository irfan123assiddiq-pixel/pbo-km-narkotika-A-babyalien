package com.example.kms_java;

import com.example.kms_java.controller.KnowledgeController;
import com.example.kms_java.model.Putusan;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class HelloController {

    @FXML private TextField txtCari;
    @FXML private TableView<Putusan> tblPutusan;
    @FXML private TableColumn<Putusan, String> colNoPerkara;
    @FXML private TableColumn<Putusan, String> colTerdakwa;
    @FXML private TableColumn<Putusan, String> colNarkotika;
    @FXML private TableColumn<Putusan, Double> colBerat;
    @FXML private TableColumn<Putusan, Integer> colVonis;

    // Memanggil Controller utama backend
    private KnowledgeController knowledgeController = new KnowledgeController();

    // Method initialize() otomatis berjalan saat jendela GUI terbuka
    @FXML
    public void initialize() {
        // 1. Hubungkan kolom tabel dengan properti (field) yang ada di class Putusan
        colNoPerkara.setCellValueFactory(new PropertyValueFactory<>("nomorPerkara"));
        colTerdakwa.setCellValueFactory(new PropertyValueFactory<>("namaTerdakwa"));
        colNarkotika.setCellValueFactory(new PropertyValueFactory<>("jenisNarkotika"));
        colBerat.setCellValueFactory(new PropertyValueFactory<>("beratBarangBukti"));
        colVonis.setCellValueFactory(new PropertyValueFactory<>("vonisHukuman"));

        // 2. Ambil data dari backend dan bungkus ke dalam ObservableList khusus JavaFX
        ObservableList<Putusan> dataUntukTabel = FXCollections.observableArrayList(
                knowledgeController.dapatkanSemuaPutusan()
        );

        // 3. Masukkan data ke dalam tabel visual
        tblPutusan.setItems(dataUntukTabel);
    }
}
