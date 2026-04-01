module com.academy.hotel.hotelbookingfx {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.academy.hotel.hotelbookingfx to javafx.fxml;
    opens com.academy.hotel.hotelbookingfx.controller to javafx.fxml;

    exports com.academy.hotel.hotelbookingfx;
}