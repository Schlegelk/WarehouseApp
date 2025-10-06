package com.gudang.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage; // 🟢 ini yang wajib ditambahkan

public class LoginController {

    @FXML
    private TextField txtUser;

    @FXML
    private PasswordField txtPass;

    @FXML
    private Label lblStatus;

    @FXML
    private void loginAction() {
        String user = txtUser.getText();
        String pass = txtPass.getText();

        if (user.equals("admin") && pass.equals("123")) {
            try {
                Stage stage = (Stage) txtUser.getScene().getWindow();
                FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/view/Menu.fxml"));
                Scene scene = new Scene(fxmlLoader.load(), 400, 300);
                stage.setScene(scene);
                stage.setTitle("Menu Utama");
            } catch (Exception e) {
                e.printStackTrace();
                lblStatus.setText("Gagal membuka Menu!");
            }
        } else {
            lblStatus.setText("Login gagal!");
            lblStatus.setStyle("-fx-text-fill: red;");
        }
    }
}