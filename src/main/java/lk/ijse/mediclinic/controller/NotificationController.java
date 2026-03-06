package lk.ijse.mediclinic.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import lk.ijse.mediclinic.bo.custom.AppointmentBO;
import lk.ijse.mediclinic.bo.custom.BOFactory;
import lk.ijse.mediclinic.bo.custom.NotificationBO;
import lk.ijse.mediclinic.dto.AppointmentNotificationDTO;
import lk.ijse.mediclinic.dto.NotificationDTO;
import lk.ijse.mediclinic.dto.NotificationTM;



import java.net.URL;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.ResourceBundle;

public class NotificationController implements Initializable {

    @FXML
    private TextField notificationId;

    @FXML
    private ComboBox<String> cmbPatientId;

    @FXML
    private ComboBox<String> cmbMessage;

    @FXML
    private TableView<NotificationTM> tblStatus;

    @FXML
    private TableColumn<NotificationTM, String> colAppId;

    @FXML
    private TableColumn<NotificationTM, String> colPatientId;

    @FXML
    private TableColumn<NotificationTM, String> colStatus;

    private final String NOTIFICATION_ID_REGEX = "^[0-9]+$";

    AppointmentBO appointmentBO = (AppointmentBO) BOFactory.getInstance().getBO(BOFactory.BOTypes.APPOINTMENT);
    NotificationBO notificationBO = (NotificationBO) BOFactory.getInstance().getBO(BOFactory.BOTypes.NOTIFICATION);

    @Override
    public void initialize(URL url, ResourceBundle rb){

        colAppId.setCellValueFactory(new PropertyValueFactory<>("appointmentId"));
        colPatientId.setCellValueFactory(new PropertyValueFactory<>("patientId"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));

        System.out.println("Notification is loaded");

        loadPatientIds();
        patientSelectListener();
        loadMessages();
    }

    private void loadPatientIds(){
        try{
            cmbPatientId.setItems(FXCollections.observableArrayList(appointmentBO.getAllPatientIds()));
        }catch (SQLException e){
            e.printStackTrace();
        }
    }

    private void patientSelectListener(){
        cmbPatientId.getSelectionModel().selectedItemProperty()
                .addListener((obs, oldVal, newVal) -> {
                    if (newVal != null) {
                        loadStatusByPatient(newVal);
                    }
                });
    }

    private void loadStatusByPatient(String patientId){
        ObservableList<NotificationTM> list = FXCollections.observableArrayList();

        try{
            List<AppointmentNotificationDTO> appointmentNotificationDTOList = appointmentBO.getStatusByPatientId(patientId);

            for(AppointmentNotificationDTO dto: appointmentNotificationDTOList){

                list.add(new NotificationTM(
                        dto.getAppointmentId(),
                        dto.getPatientId(),
                        dto.getStatus()
                ));
            }
            tblStatus.setItems(list);
        }catch(SQLException e){
            e.printStackTrace();
        }
    }

    private void loadMessages(){
        cmbMessage.setItems(FXCollections.observableArrayList(
                "Appointment cancelled,due to doctor's unavailability.",
                "Please come to the appointment on time."
        ));
    }

    @FXML
    private void handleSendNotification(){
        String patientId = cmbPatientId.getValue();
        String message = cmbMessage.getValue();

        if(patientId == null || message == null){
            new Alert(Alert.AlertType.ERROR,"Something went wrong").show();
        }else{
            try{
                NotificationDTO notificationDTO = new NotificationDTO(patientId,message);

                boolean result = notificationBO.saveNotification(notificationDTO);
                if(result) {
                    String contact = notificationBO.getPatientContact(patientId);
                    new Alert(Alert.AlertType.INFORMATION, "Message sent to " + contact).show();
                    cleanFields();
                }else{
                    new Alert(Alert.AlertType.ERROR,"Message not sent").show();
                }
            }catch(SQLException e){
                e.printStackTrace();
                new Alert(Alert.AlertType.ERROR,"Message not sent!").show();
            }
        }
    }

    @FXML
    private void handleDeleteNotification(){
        try{
            String id = notificationId.getText();

            if (!id.matches(NOTIFICATION_ID_REGEX)) {
                new Alert(Alert.AlertType.ERROR, "Invalid notification id!").show();
            } else {


                boolean result = notificationBO.deleteNotification(id);

                if (result) {
                    new Alert(Alert.AlertType.INFORMATION, "Notification deleted successfully").show();
                    cleanFields();

                } else {
                    new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();

                }

            }
        }catch(Exception e){
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
        }
    }

    @FXML
    private void handleSearchNotification(KeyEvent event){
        try {
            if (event.getCode() == KeyCode.ENTER) {

                String id = notificationId.getText();

                if (!id.matches(NOTIFICATION_ID_REGEX)) {
                    new Alert(Alert.AlertType.ERROR, "Invalid notification id!").show();
                } else {

                    NotificationDTO notificationDTO = notificationBO.searchNotification(id);

                    if (notificationDTO != null) {


                        notificationId.setText(notificationDTO.getNotificationId());
                        cmbPatientId.setValue(notificationDTO.getPatientId());
                        cmbMessage.setValue(notificationDTO.getMessage());

                    } else {
                        new Alert(Alert.AlertType.ERROR, "Notification not found!").show();
                    }


                }
            }
        }catch (Exception e){
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();

        }
    }

    @FXML
    private void handleResetNotification(){
        cleanFields();
    }
    private void cleanFields(){
        notificationId.setText("");
        cmbPatientId.setValue("");
        cmbMessage.setValue("");

    }


}
