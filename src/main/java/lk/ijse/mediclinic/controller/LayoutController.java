package lk.ijse.mediclinic.controller;

import lk.ijse.mediclinic.App;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import lk.ijse.mediclinic.dto.UserDTO;

import java.net.URL;
import java.util.ResourceBundle;

public class LayoutController implements Initializable {
    @FXML
    private AnchorPane mainContent;

    @FXML
    private BorderPane mainPane;

    @FXML
    private ImageView doctorImg;

    @FXML
    private Button homepage;

    @FXML
    private Button scheduled;

    @FXML
    private Button availability;

    @FXML
    private Button register;

    @FXML
    private Button appointments;

    @FXML
    private Button rooms;

    @FXML
    private Button tokens;

    @FXML
    private Button payment;

    @FXML
    private Button notifications;

    private UserDTO loggedUser;



    @Override
    public void initialize(URL url, ResourceBundle rb) {


        System.out.println("Layout is loaded");


    }

    public void setLoggedUser(UserDTO user) throws Exception {
        this.loggedUser=user;
        System.out.println("Logged user: "+user.getRole());

        applyRoleAccess(user.getRole());
    }

    private void applyRoleAccess(String role) throws Exception {





        switch (role.toLowerCase()) {
            case "admin":
                enableAll();
                loadPage("Dashboard");

                break;
            case "receptionist":
                enableAll();
                availability.setDisable(true);
                notifications.setDisable(true);
                loadPage("Dashboard");

                break;
            case "doctor":
                disableAll();
                homepage.setDisable(false);
                scheduled.setDisable(false);
                loadPage("Dashboard");
                break;
            default:
                System.out.println("Unknown role: "+role);

        }

    }

    private void enableAll() {
        homepage.setDisable(false);
        scheduled.setDisable(false);
        availability.setDisable(false);
        register.setDisable(false);
        appointments.setDisable(false);
        rooms.setDisable(false);
        tokens.setDisable(false);
        payment.setDisable(false);
        notifications.setDisable(false);
    }

    private void disableAll() {
        homepage.setDisable(true);
        scheduled.setDisable(true);
        availability.setDisable(true);
        register.setDisable(true);
        appointments.setDisable(true);
        rooms.setDisable(true);
        tokens.setDisable(true);
        payment.setDisable(true);
        notifications.setDisable(true);
    }




    @FXML
    private void openDashboard(ActionEvent event) throws Exception {
        loadPage("Dashboard");
    }

    @FXML
    private  void viewAppointments(ActionEvent event) throws Exception {
        loadPage("AppointmentView");
    }

    @FXML
    private void checkAvailability(ActionEvent event) throws Exception {
        loadPage("Availability");
    }

    @FXML
    private void registerOnhand(ActionEvent event) throws Exception {
        loadPage("Patient");
    }

    @FXML
    private void manageAppointments(ActionEvent event) throws Exception {
        loadPage("AppointmentManage");
    }

    @FXML
    private void manageRooms(ActionEvent event) throws Exception {
        loadPage("Room");
    }

    @FXML
    private void manageTokens(ActionEvent event) throws Exception {
        loadPage("Token");
    }

    @FXML
    private void managePayment(ActionEvent event) throws Exception {
        loadPage("Payment");
    }

    @FXML
    private void manageNotifications(ActionEvent event) throws Exception{
        loadPage("Notification");
    }

    @FXML
    private void loadPage(String fxmlName) throws Exception {

        Parent page = App.loadFXML(fxmlName);
        mainContent.getChildren().setAll(page);

    }

}
