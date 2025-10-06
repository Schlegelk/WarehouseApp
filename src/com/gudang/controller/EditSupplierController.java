package com.gudang.controller;

import com.gudang.model.Supplier;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class EditSupplierController {

    @FXML private TextField txtKode;
    @FXML private TextField txtNama;
    @FXML private TextField txtAlamat;
    @FXML private TextField txtTelepon;

    private Supplier supplier; // Data supplier yang sedang diedit
    private SupplierController mainController; // Referensi controller utama

    public void setSupplier(Supplier supplier) {
        this.supplier = supplier;
        txtKode.setText(supplier.getKode());
        txtNama.setText(supplier.getNama());
        txtAlamat.setText(supplier.getAlamat());
        txtTelepon.setText(supplier.getTelepon());
    }

    public void setMainController(SupplierController controller) {
        this.mainController = controller;
    }

    @FXML
    private void updateSupplier() {
        String nama = txtNama.getText().trim();
        String alamat = txtAlamat.getText().trim();
        String telepon = txtTelepon.getText().trim();

        if (nama.isEmpty() || telepon.isEmpty()) {
            showAlert("Error", "Nama dan Telepon wajib diisi!");
            return;
        }

        // Update data supplier
        supplier.setNama(nama);
        supplier.setAlamat(alamat);
        supplier.setTelepon(telepon);

        // Refresh tabel di halaman utama
        mainController.refreshTable();

        // Tutup jendela edit
        Stage stage = (Stage) txtNama.getScene().getWindow();
        stage.close();
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setHeaderText(title);
        alert.setContentText(message);
        alert.showAndWait();
    }
}