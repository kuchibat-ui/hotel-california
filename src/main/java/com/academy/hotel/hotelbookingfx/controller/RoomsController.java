package com.academy.hotel.hotelbookingfx.controller;

import com.academy.hotel.hotelbookingfx.model.Room;
import com.academy.hotel.hotelbookingfx.repository.RoomRepository;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;


import java.net.URL;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;

public class RoomsController implements Initializable {
    @FXML
    private TableView<Room> roomsTable;
    @FXML
    private TextField searchField;

    private RoomRepository roomRepository;
    private ObservableList<Room> roomList;



    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }

    private void setupTableColumns() {
        TableColumn<Room, Integer> idColumn = (TableColumn<Room, Integer>) roomsTable.getColumns().get(0);
        TableColumn<Room, String> numberColumn = (TableColumn<Room, String>) roomsTable.getColumns().get(1);
        TableColumn<Room, String> typeColumn = (TableColumn<Room, String>) roomsTable.getColumns().get(2);
        TableColumn<Room, Integer> priceColumn = (TableColumn<Room, Integer>) roomsTable.getColumns().get(3);
        TableColumn<Room, String> statusColumn = (TableColumn<Room, String>) roomsTable.getColumns().get(4);

        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        numberColumn.setCellValueFactory(new PropertyValueFactory<>("roomNumber"));
        typeColumn.setCellValueFactory(new PropertyValueFactory<>("type"));
        priceColumn.setCellValueFactory(new PropertyValueFactory<>("pricePerNight"));
        statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));

    }

    private void loadRoomsData() {
        List<Room> rooms = roomRepository.findAll();
        roomList.clear();
        roomList.addAll(rooms);
        roomsTable.setItems(roomList);
    }

    @FXML
    private void handleAddRoom() {
        showRoomDialog(null);

    }

    void showRoomDialog(Room room) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/academy/hotel/hotelbookingfx/room-dialog.fxml"));
            DialogPane dialogPane = loader.load();
            RoomDialogController  roomDialogController = loader.getController();

            Dialog<ButtonType> dialog = new Dialog<>();
            dialog.setDialogPane(dialogPane);
            dialog.setTitle(room == null ? "Добавление комнаты" : "Редактирование комнаты");

            Optional<ButtonType> result = dialog.showAndWait();

        } catch (Exception e) {
            e.printStackTrace();
        }


    }

}

