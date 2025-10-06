package com.gudang.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.control.Button;

public class MenuController {

    @FXML
    private void openBarang(ActionEvent event) {
        try {
            Stage stage = (Stage) ((Button) event.getSource()).getScene().getWindow();
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/Barang.fxml"));
            Scene scene = new Scene(loader.load(), 800, 600);
            stage.setScene(scene);
            stage.setTitle("Manajemen Barang");
            stage.show();
        } catch (Exception e) {
            System.err.println("Gagal memuat Barang.fxml. Pastikan file ada di resources/view/Barang.fxml");
            e.printStackTrace();
        }
    }

    @FXML
    private void openSupplier(ActionEvent event) {
        try {
            Stage stage = (Stage) ((Button) event.getSource()).getScene().getWindow();
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/Supplier.fxml"));
            Scene scene = new Scene(loader.load(), 600, 500);
            stage.setScene(scene);
            stage.setTitle("Manajemen Supplier");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}