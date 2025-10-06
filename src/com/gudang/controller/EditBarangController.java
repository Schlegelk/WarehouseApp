package com.gudang.controller;

import com.gudang.model.Barang;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class EditBarangController {

    @FXML
    private TextField txtNama;

    @FXML
    private TextField txtJumlah;

    private Barang barang; // Barang yang sedang diedit
    private Runnable onUpdateCallback; // Untuk memanggil refresh di tabel utama

    public void setBarang(Barang barang) {
        this.barang = barang;
        txtNama.setText(barang.getNama());
        txtJumlah.setText(String.valueOf(barang.getJumlah()));
    }

    public void setOnUpdateCallback(Runnable callback) {
        this.onUpdateCallback = callback;
    }

    @FXML
    private void simpanEdit() {
        try {
            barang.setNama(txtNama.getText());
            barang.setJumlah(Integer.parseInt(txtJumlah.getText()));

            // Panggil callback untuk update tampilan tabel di BarangController
            if (onUpdateCallback != null) {
                onUpdateCallback.run();
            }

            // Tutup window popup
            Stage stage = (Stage) txtNama.getScene().getWindow();
            stage.close();

        } catch (NumberFormatException e) {
            System.out.println("Jumlah harus berupa angka!");
        }
    }
}