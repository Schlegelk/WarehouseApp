package com.gudang.controller;

import com.gudang.model.Supplier;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.fxml.FXMLLoader;
import javafx.stage.Stage;
import javafx.scene.Scene;

public class SupplierController {

    @FXML private TextField txtKode;
    @FXML private TextField txtNama;
    @FXML private TextField txtAlamat;
    @FXML private TextField txtTelepon;

    @FXML private TableView<Supplier> tblSupplier;
    @FXML private TableColumn<Supplier, String> colKode;
    @FXML private TableColumn<Supplier, String> colNama;
    @FXML private TableColumn<Supplier, String> colAlamat;
    @FXML private TableColumn<Supplier, String> colTelepon;

    private final ObservableList<Supplier> supplierList = FXCollections.observableArrayList();

    @FXML
    private void initialize() {
        colKode.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getKode()));
        colNama.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getNama()));
        colAlamat.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getAlamat()));
        colTelepon.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getTelepon()));

        tblSupplier.setItems(supplierList);
    }

    @FXML
    private void tambahSupplier() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/AddSupplier.fxml"));
            Stage stage = new Stage();
            stage.setScene(new Scene(loader.load(), 400, 300));
            stage.setTitle("Tambah Supplier");

            AddSupplierController controller = loader.getController();
            controller.setMainController(this);

            stage.initOwner(tblSupplier.getScene().getWindow());
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Error", "Gagal membuka jendela tambah supplier!");
        }
    }

    @FXML
    private void editSupplier() {
        Supplier selected = tblSupplier.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Error", "Pilih data yang ingin diedit!");
            return;
        }

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/EditSupplier.fxml"));
            Stage stage = new Stage();
            System.out.println("Loading FXML dari: " + getClass().getResource("/view/EditSupplier.fxml"));
            stage.setScene(new Scene(loader.load(), 400, 300));
            stage.setTitle("Edit Supplier");

            EditSupplierController controller = loader.getController();
            controller.setSupplier(selected);
            controller.setMainController(this);

            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Error", "Gagal membuka jendela edit!");
        }
    }

    @FXML
    private void hapusSupplier() {
        Supplier selected = tblSupplier.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Error", "Pilih data yang ingin dihapus!");
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION, "Hapus data ini?", ButtonType.YES, ButtonType.NO);
        confirm.setHeaderText(null);
        confirm.showAndWait().ifPresent(response -> {
            if (response == ButtonType.YES) {
                supplierList.remove(selected);
            }
        });
    }

    private void clearForm() {
        txtKode.clear();
        txtNama.clear();
        txtAlamat.clear();
        txtTelepon.clear();
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setHeaderText(title);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public void refreshTable() {
        tblSupplier.refresh();
    }

    public boolean kodeSudahAda(String kode) {
        for (Supplier s : supplierList) {
            if (s.getKode().equalsIgnoreCase(kode)) {
                return true;
            }
        }
        return false;
    }

    public void tambahSupplierKeTabel(Supplier supplier) {
        supplierList.add(supplier);
        tblSupplier.refresh();
    }

    @FXML
    private void kembaliKeMenu() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/Menu.fxml"));
            Scene scene = new Scene(loader.load(), 600, 400);

            // Ambil stage sekarang dan ganti scene-nya
            Stage stage = (Stage) tblSupplier.getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle("Menu Utama");
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Error", "Gagal kembali ke menu utama!");
        }
    }
}