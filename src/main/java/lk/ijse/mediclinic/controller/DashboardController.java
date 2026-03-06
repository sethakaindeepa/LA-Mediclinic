package lk.ijse.mediclinic.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

import java.net.URL;
import java.util.ResourceBundle;

public class DashboardController {


    @FXML
    private TextField doctors;

    @FXML
    private TextField doctor1;

    @FXML
    private TextField doctor2;

    @FXML
    private TextField doctor3;

    @FXML
    private TextField doctor4;

    @FXML
    private TextField doctor5;




    public void initialize(URL url, ResourceBundle rb) {
        System.out.println("Dashboard is loaded");
    }
    @FXML
    private static void openDashboard(ActionEvent actionEvent) {
        System.out.println("Dashboard opened successfully");
    }

}
