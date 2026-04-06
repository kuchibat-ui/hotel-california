package com.academy.hotel.hotelbookingfx.controller;

import com.academy.hotel.hotelbookingfx.model.Room;
import com.academy.hotel.hotelbookingfx.repository.ClientRepository;
import com.academy.hotel.hotelbookingfx.repository.RoomRepository;
import com.sun.jdi.ByteType;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableArray;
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
    public void initialize(URL url, ResourceBundle resourceBundle) {//при открытии вкладки происходит
        roomRepository = new RoomRepository();
        roomList = FXCollections.observableArrayList();
        loadRoomsData();
        setupTableColumns();                                          // колонок в ней
                                                     // формирование таблицы и

    }


    /**
     * настройка колонок в таблице
     */
    private void setupTableColumns() {
        TableColumn<Room, Integer> idColumn = (TableColumn<Room, Integer>) roomsTable.getColumns().get(0);
        TableColumn<Room, String> numberColumn = (TableColumn<Room, String>) roomsTable.getColumns().get(1);
        TableColumn<Room, String> typeColumn = (TableColumn<Room, String>) roomsTable.getColumns().get(2);
        TableColumn<Room, Integer> priceColumn = (TableColumn<Room, Integer>) roomsTable.getColumns().get(3);
        TableColumn<Room, String> statusColumn = (TableColumn<Room, String>) roomsTable.getColumns().get(4);

        idColumn.setCellValueFactory(cellData ->new SimpleIntegerProperty(cellData.getValue().getId()).asObject());
        numberColumn.setCellValueFactory(cellData ->new SimpleStringProperty(cellData.getValue().getRoomNumber()));
        typeColumn.setCellValueFactory(cellData-> new SimpleStringProperty(cellData.getValue().getType()));
        priceColumn.setCellValueFactory(cellData ->new SimpleIntegerProperty((int) cellData.getValue().getPricePerNight()).asObject());
        statusColumn.setCellValueFactory(cellData-> new SimpleStringProperty(cellData.getValue().getStatus()));



//        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
//        numberColumn.setCellValueFactory(new PropertyValueFactory<>("roomNumber"));
//        typeColumn.setCellValueFactory(new PropertyValueFactory<>("type"));
//        priceColumn.setCellValueFactory(new PropertyValueFactory<>("pricePerNight"));
//        statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));

    }

    /**
     * метод формирует таблицу
     * загрузка данных
     */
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
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/academy/hotel/hotelbookingfx/room-dialog.fxml"));   //подгружает окно fxml
            DialogPane dialogPane = loader.load();                                             //загружает содержимое окна fxml
            RoomDialogController dialogController = loader.getController();                   //получает контроллер для управления полями внутри ввода

            Dialog<ButtonType> dialog = new Dialog<>();       //создается диалоговое окно, которое возвращает результат типа Button (OK/CANSEL)
            dialog.setDialogPane(dialogPane);                 //устанавливает содержимое окна dialogPane с полями ввода
            dialog.setTitle(room == null ? "Добавление комнаты" : "Редактирование комнаты"); //устанавливает заголовок окна с условием (ДА/НЕТ)

            Optional<ButtonType> result = dialog.showAndWait();  //Ожидание результата от пользователя( какую кнопку нажмет)
            if (result.isPresent() && result.get() == ButtonType.OK) {    // если ОК то
                Room newRoom = dialogController.getRoomData();  // данные введеные отправляются методу getRoomData() на проверку и создания комнаты
                if (newRoom == null) {
                    System.out.println("комната не сохранена");
                } else {
                    roomRepository.save(newRoom);
                    System.out.println("комната сохранена");
                    loadRoomsData();
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }


    }

}

