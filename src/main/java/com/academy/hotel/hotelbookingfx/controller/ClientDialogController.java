package com.academy.hotel.hotelbookingfx.controller;

import java.net.URL;
import java.util.ResourceBundle;

import com.academy.hotel.hotelbookingfx.model.Client;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class ClientDialogController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private TextField clientNameField;

    @FXML
    private TextField mailField;

    @FXML
    private TextField passField;

    @FXML
    private TextField phoneField;

    @FXML
    void initialize() {
    }

    public Client getClientData() {
        String clientName = clientNameField.getText().trim();
        String mail = mailField.getText().trim();
        String passport = passField.getText();
        String phone = phoneField.getText();
        if (clientName.isEmpty()) {
            System.out.println("ошибка валидации имени");
            return null;
        }
        if (mail.isEmpty()) {
            System.out.println("ошибка валидации e-mail");
            return null;
        }
        if (passport.isEmpty()) {
            System.out.println("ошибка валидации номера паспорта");
            return null;
        }
        if (phone.isEmpty()) {
            System.out.println("ошибка валидации номера телефона");
            return null;
        }

        return new Client(clientName,phone,passport,mail);
    }

}
