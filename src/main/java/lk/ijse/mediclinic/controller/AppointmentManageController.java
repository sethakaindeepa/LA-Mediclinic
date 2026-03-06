package lk.ijse.mediclinic.controller;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import lk.ijse.mediclinic.bo.custom.AppointmentBO;
import lk.ijse.mediclinic.bo.custom.BOFactory;
import lk.ijse.mediclinic.dto.AppointmentDTO;


import java.net.URL;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

import java.util.ResourceBundle;

public class AppointmentManageController implements Initializable {

    @FXML
    private TextField appointmentID;

    @FXML
    private TextField patientID;

    @FXML
    private TextField doctorID;

    @FXML
    private TextField receptionistID;

    @FXML
    private TextField Date;

    @FXML
    private TextField Time;

    @FXML
    private TextField status;

    @FXML
    private TextField isPaid;




    private final String APPOINTMENT_ID_REGEX = "^[0-9]{1,}$";
    private final String PATIENT_ID_REGEX = "^[0-9]{1,}$";
    private final String DOCTOR_ID_REGEX = "^[0-9]{1,}$";
    private final String RECEPTIONIST_ID_REGEX = "^[0-9]{1,}$";
    private final String DATE_REGEX = "^\\d{4}-(0[1-9]|1[0-2])-(0[1-9]|[12]\\d|3[01])$";
    private final String TIME_REGEX =  "^([01]\\d|2[0-3]):([0-5]\\d):([0-5]\\d)$";
    private final String STATUS_REGEX = "^[a-zA-Z]+$";
    private final String IS_PAID_REGEX = "^[a-zA-Z]+$";

    AppointmentBO appointmentBO = (AppointmentBO) BOFactory.getInstance().getBO(BOFactory.BOTypes.APPOINTMENT);

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        System.out.println("Appointment Manage is loaded");
        Date.setEditable(false);
        Time.setEditable(false);
    }
    @FXML
    private void handleSaveAppointment(){

        setCurrentDateTime();

        String patId=patientID.getText().trim();
        String docId=doctorID.getText().trim();
        String recId=receptionistID.getText().trim();
        String date=Date.getText().trim();
        String time=Time.getText().trim();
        String status = this.status.getText().trim();
        String isPaid=this.isPaid.getText().trim();



        if(!patId.matches(PATIENT_ID_REGEX)) {
            new Alert(Alert.AlertType.ERROR, "Invalid Patient ID").show();
        }else if(!docId.matches(DOCTOR_ID_REGEX)) {
            new Alert(Alert.AlertType.ERROR, "Invalid Doctor ID").show();
        }else if(!recId.matches(RECEPTIONIST_ID_REGEX)) {
            new Alert(Alert.AlertType.ERROR, "Invalid Receptionist ID").show();
        }else if(!date.matches(DATE_REGEX)) {
            new Alert(Alert.AlertType.ERROR, "Invalid Date").show();
        }else if(!time.matches(TIME_REGEX)) {
            new Alert(Alert.AlertType.ERROR, "Invalid Time").show();
        }else if(!status.matches(STATUS_REGEX)) {
            new Alert(Alert.AlertType.ERROR, "Invalid Status").show();
        }else if(!isPaid.matches(IS_PAID_REGEX)) {
            new Alert(Alert.AlertType.ERROR, "Invalid payment status").show();
        }

        else {


            try {



                AppointmentDTO appDTO = new AppointmentDTO(patId,docId,recId,date,time,status,isPaid);

                boolean result =appointmentBO.saveAppointment(appDTO);

                if (result) {
                    new Alert(Alert.AlertType.INFORMATION, "Appointment saved successfully!").show();
                    cleanFields();
                    loadAppointmentTable();
                } else {
                    new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
                }

            } catch (Exception e) {
                e.printStackTrace();
                new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
            }
        }
    }



    @FXML
    private void handleSearchAppointment(KeyEvent event) {

        try {
            if (event.getCode() == KeyCode.ENTER) {

                String appid = appointmentID.getText();

                if (!appid.matches(APPOINTMENT_ID_REGEX)) {
                    new Alert(Alert.AlertType.ERROR, "Invalid Appointment ID").show();
                } else {


                    AppointmentDTO appointmentDTO = appointmentBO.searchAppointment(appid);

                    if(appointmentDTO!=null) {



                        appointmentID.setText(appointmentDTO.getAppId());
                        patientID.setText(appointmentDTO.getPatId());
                        doctorID.setText(appointmentDTO.getDocId());
                        receptionistID.setText(appointmentDTO.getRecId());
                        Date.setText(appointmentDTO.getDate());
                        Time.setText(appointmentDTO.getTime());
                        status.setText(appointmentDTO.getStatus());
                        isPaid.setText(appointmentDTO.getIsPaid());

                    }else{
                        new Alert(Alert.AlertType.ERROR, "Appointment not found!").show();
                    }
                }
            }
        }catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
        }
    }

    @FXML
    private void handleUpdateAppointment() {

        setCurrentDateTime();
        try{
            String appid=appointmentID.getText().trim();
            String patId=patientID.getText().trim();
            String docId=doctorID.getText().trim();
            String recId=receptionistID.getText().trim();
            String date=Date.getText().trim();
            String time=Time.getText().trim();
            String status = this.status.getText().trim();
            String isPaid=this.isPaid.getText().trim();

            if(!appid.matches(APPOINTMENT_ID_REGEX)) {
                new Alert(Alert.AlertType.ERROR, "Invalid Appointment ID").show();
            }else if(!patId.matches(PATIENT_ID_REGEX)) {
                new Alert(Alert.AlertType.ERROR, "Invalid Patient ID").show();
            }else if(!docId.matches(DOCTOR_ID_REGEX)) {
                new Alert(Alert.AlertType.ERROR, "Invalid Doctor ID").show();
            }else if(!recId.matches(RECEPTIONIST_ID_REGEX)) {
                new Alert(Alert.AlertType.ERROR, "Invalid Receptionist ID").show();
            }else if(!date.matches(DATE_REGEX)) {
                new Alert(Alert.AlertType.ERROR, "Invalid Date").show();
            }else if(!time.matches(TIME_REGEX)) {
                new Alert(Alert.AlertType.ERROR, "Invalid Time").show();
            }else if(!status.matches(STATUS_REGEX)) {
                new Alert(Alert.AlertType.ERROR, "Invalid Status").show();
            }else if(!isPaid.matches(IS_PAID_REGEX)) {
                new Alert(Alert.AlertType.ERROR, "Invalid payment status").show();
            }

            else {

                AppointmentDTO appointmentDTO = new AppointmentDTO(appid,patId,docId,recId,date,time,status,isPaid);

                boolean result =appointmentBO.updateAppointment(appointmentDTO);

                if (result) {
                    new Alert(Alert.AlertType.INFORMATION, "Appointment updated successfully!").show();
                    cleanFields();
                    loadAppointmentTable();
                } else {
                    new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
                }

            }

        }catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
        }
    }

    @FXML
    private void handleDeleteAppointment() {
        try{
            String appid=appointmentID.getText();

            if(!appid.matches(APPOINTMENT_ID_REGEX)) {
                new Alert(Alert.AlertType.ERROR, "Invalid Appointment ID").show();
            }else{


                boolean result =appointmentBO.deleteAppointment(appid);

                if (result) {
                    new Alert(Alert.AlertType.INFORMATION, "Appointment deleted successfully").show();
                    cleanFields();
                    loadAppointmentTable();
                }else{
                    new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
                }
            }

        }catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
        }
    }
    @FXML
    private void handleResetAppointment(){
        cleanFields();

    }
    private void cleanFields(){
        appointmentID.setText("");
        patientID.setText("");
        doctorID.setText("");
        receptionistID.setText("");
        Date.setText("");
        Time.setText("");
        status.setText("");
        isPaid.setText("");
    }

    private void loadAppointmentTable() {
    }

    private void setCurrentDateTime() {
        LocalDate currentDate = LocalDate.now();
        LocalTime currentTime = LocalTime.now();

        DateTimeFormatter timeFormat = DateTimeFormatter.ofPattern("HH:mm:ss");

        Date.setText(currentDate.toString());               // e.g., 2025-12-13
        Time.setText(currentTime.format(timeFormat));      // e.g., 11:50:32
    }
}
