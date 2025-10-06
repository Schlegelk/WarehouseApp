package com.gudang.controller;

import com.gudang.model.Barang;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import java.io.IOException;

public class BarangController {

    @FXML
    private TableView<Barang> tblBarang;

    @FXML
    private TableColumn<Barang, String> colNama;

    @FXML
    private TableColumn<Barang, Integer> colJumlah;

    @FXML
    private TextField txtNamaBarang;

    @FXML
    private TextField txtJumlah;

    private ObservableList<Barang> barangList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colNama.setCellValueFactory(data -> data.getValue().namaProperty());
        colJumlah.setCellValueFactory(data -> data.getValue().jumlahProperty().asObject());
        tblBarang.setItems(barangList);
    }

    @FXML
    private void tambahBarang() {
        String nama = txtNamaBarang.getText();
        String jumlahStr = txtJumlah.getText();

        if (nama.isEmpty() || jumlahStr.isEmpty()) {
            showAlert("Error", "Semua field harus diisi!");
            return;
        }

        try {
            int jumlah = Integer.parseInt(jumlahStr);
            Barang barang = new Barang(nama, jumlah);
            barangList.add(barang);
            txtNamaBarang.clear();
            txtJumlah.clear();
        } catch (NumberFormatException e) {
            showAlert("Error", "Jumlah harus berupa angka!");
        }
    }

    @FXML
    private void editBarang() {
        Barang selectedBarang = tblBarang.getSelectionModel().getSelectedItem();
        if (selectedBarang == null) {
            System.out.println("Pilih barang yang ingin diedit!");
            return;
        }

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/EditBarang.fxml"));
            Parent root = loader.load();

            EditBarangController controller = loader.getController();
            controller.setBarang(selectedBarang);
            controller.setOnUpdateCallback(() -> tblBarang.refresh());

            Stage stage = new Stage();
            stage.setTitle("Edit Barang");
            stage.setScene(new Scene(root));
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void hapusBarang() {
        Barang selected = tblBarang.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Peringatan", "Pilih data yang ingin dihapus!");
            return;
        }
        barangList.remove(selected);
    }

    @FXML
    private void kembaliKeMenu() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/Menu.fxml"));
            Scene scene = new Scene(loader.load(), 600, 400);

            // Ambil stage sekarang dan ganti scene-nya
            Stage stage = (Stage) tblBarang.getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle("Menu Utama");
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Error", "Gagal kembali ke menu utama!");
        }
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}