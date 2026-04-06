package com.academy.hotel.hotelbookingfx.controller;

import com.academy.hotel.hotelbookingfx.model.Client;
import com.academy.hotel.hotelbookingfx.repository.ClientRepository;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.control.*;

public class ClientsController implements Initializable {

    ClientRepository clientRepository;
    private ObservableList<Client> clientList;

    @FXML
    private TableView<Client> clientsTable;

    @FXML
    private TextField searchField;

    @FXML
    private Button find;




    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        clientRepository = new ClientRepository();
        clientList = FXCollections.observableArrayList();
        loadClientsData();
        setupTableColumns();
    }

   @FXML
    private void handleAddClient() {
        showClientDialog(null);
    }


     void showClientDialog(Client client) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/academy/hotel/hotelbookingfx/client-dialog.fxml"));
            DialogPane dialogPane = loader.load();
            ClientDialogController clientDialogController = loader.getController();
            Dialog<ButtonType> dialog = new Dialog<>();
            dialog.setDialogPane(dialogPane);
            dialog.setTitle(client == null ? "Регистрация гостя" : "Редактирование данных пользователя");

            Optional<ButtonType> btn = dialog.showAndWait();
            if (btn.isPresent() && btn.get() == ButtonType.OK) {    // если ОК то
                Client newClient = clientDialogController.getClientData();  // данные введеные отправляются методу getRoomData() на проверку и создания комнаты
                if (newClient == null) {
                    System.out.println("Клиент не сохранен");
                } else {
                    clientRepository.save(newClient);
                    System.out.println("Клиент сохранен");
                    loadClientsData();
                }
            }
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    private void loadClientsData() {
        List<Client> clients = clientRepository.findAll();
        clientList.clear();
         clientList.addAll(clients);
        clientsTable.setItems(clientList);

    }

    /**
     * настройка колонок в таблице
     */
    private void setupTableColumns() {
        TableColumn<Client, Integer> idColumn = (TableColumn<Client, Integer>) clientsTable.getColumns().get(0);
        TableColumn<Client, String> nameColumn = (TableColumn<Client, String>) clientsTable.getColumns().get(1);
        TableColumn<Client, String> passportColumn = (TableColumn<Client, String>) clientsTable.getColumns().get(2);
        TableColumn<Client, String> phoneColumn = (TableColumn<Client, String>) clientsTable.getColumns().get(3);
        TableColumn<Client, String> emailColumn = (TableColumn<Client, String>) clientsTable.getColumns().get(4);

        idColumn.setCellValueFactory(cellData ->new SimpleIntegerProperty(cellData.getValue().getId()).asObject());
        nameColumn.setCellValueFactory(cellData ->new SimpleStringProperty(cellData.getValue().getFullName()));
        passportColumn.setCellValueFactory(cellData-> new SimpleStringProperty(cellData.getValue().getPassport()));
        phoneColumn.setCellValueFactory(cellData ->new SimpleStringProperty(cellData.getValue().getPhone()));
        emailColumn.setCellValueFactory(cellData-> new SimpleStringProperty(cellData.getValue().getEmail()));

    }

    /**
     * метод производит поиск клиентов по фамилии и выводит в таблицу
     * @throws IOException
     */
    public void handleFindByName() throws IOException {
        clientList.clear();
        String name =searchField.getText();
        List<Client> clients =  clientRepository.findByName(name);
        clientList.addAll(clients);
        clientsTable.setItems(clientList);
    }
}