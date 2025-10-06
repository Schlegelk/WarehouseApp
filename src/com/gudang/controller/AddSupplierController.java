package com.gudang.controller;

import com.gudang.model.Supplier;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class AddSupplierController {

    @FXML private TextField txtKode;
    @FXML private TextField txtNama;
    @FXML private TextField txtAlamat;
    @FXML private TextField txtTelepon;

    private SupplierController mainController;

    public void setMainController(SupplierController controller) {
        this.mainController = controller;
    }

    @FXML
    private void simpanSupplier() {
        String kode = txtKode.getText().trim();
        String nama = txtNama.getText().trim();
        String alamat = txtAlamat.getText().trim();
        String telepon = txtTelepon.getText().trim();

        // Validasi
        if (kode.isEmpty() || nama.isEmpty() || telepon.isEmpty()) {
            showAlert("Error", "Field wajib (Kode, Nama, Telepon) harus diisi!");
            return;
        }

        // Cek kode duplikat
        if (mainController.kodeSudahAda(kode)) {
            showAlert("Error", "Kode supplier sudah ada!");
            return;
        }

        Supplier supplier = new Supplier(kode, nama, alamat, telepon);
        mainController.tambahSupplierKeTabel(supplier);

        Stage stage = (Stage) txtKode.getScene().getWindow();
        stage.close();
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setHeaderText(title);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
