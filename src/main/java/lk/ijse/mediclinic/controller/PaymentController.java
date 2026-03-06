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
import lk.ijse.mediclinic.bo.custom.PaymentBO;
import lk.ijse.mediclinic.dto.AppointmentPaymentDTO;
import lk.ijse.mediclinic.dto.AppointmentTM;
import lk.ijse.mediclinic.dto.PaymentDTO;



import javafx.event.ActionEvent;
import java.net.URL;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.ResourceBundle;

public class PaymentController implements Initializable {

    @FXML
    private ComboBox<String> cmbPatientId;

    @FXML
    private TableView<AppointmentTM> tblAppointments;

    @FXML
    private TableColumn<AppointmentTM, String> colAppId;

    @FXML
    private TableColumn<AppointmentTM, String> colPatientId;

    @FXML
    private TableColumn<AppointmentTM, String> colIsPaid;

    @FXML
    private TextField appointmentId;

    @FXML
    private TextField paymentId;

    @FXML
    private TextField amount;

    @FXML
    private TextField paymentDate;


    PaymentBO paymentBO = (PaymentBO) BOFactory.getInstance().getBO(BOFactory.BOTypes.PAYMENT);
    AppointmentBO appointmentBO = (AppointmentBO) BOFactory.getInstance().getBO(BOFactory.BOTypes.APPOINTMENT);

    private final String PAYMENT_ID_REGEX = "^[0-9]+$";
    private final SimpleDateFormat dateFormat =
            new SimpleDateFormat("dd/MM/yyyy");

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        colAppId.setCellValueFactory(new PropertyValueFactory<>("appointmentId"));
        colPatientId.setCellValueFactory(new PropertyValueFactory<>("patientId"));
        colIsPaid.setCellValueFactory(new PropertyValueFactory<>("isPaid"));

        System.out.println("Payment is loaded");
        loadPatientIds();
        patientSelectListener();
    }

    private void loadPatientIds(){
        try{
            List<String> patientIds = appointmentBO.getAllPatientIds();
            cmbPatientId.setItems(FXCollections.observableArrayList(patientIds));
        }catch(SQLException e){
            e.printStackTrace();
        }
    }

    private void patientSelectListener(){
        cmbPatientId.getSelectionModel().selectedItemProperty()
                .addListener((obs, oldVal, newVal) -> {
                    if (newVal != null) {
                        loadAppointmentsByPatient(newVal);
                    }
                });
    }

    private void loadAppointmentsByPatient(String patientId){
        ObservableList<AppointmentTM> list = FXCollections.observableArrayList();

        try{
            List<AppointmentPaymentDTO> appointmentPaymentDTOList = appointmentBO.getAppointmentsByPatientId(patientId);

            for(AppointmentPaymentDTO dto:appointmentPaymentDTOList){
                list.add(new AppointmentTM(
                        dto.getAppointmentId(),
                        dto.getPatientId(),
                        dto.getIsPaid()
                ));
            }
            tblAppointments.setItems(list);
        }catch(SQLException e){
            e.printStackTrace();
        }
    }

    @FXML
    public void handleAddPayment(){
        try{
            String appId = appointmentId.getText().trim();
            String amount = this.amount.getText().trim();

            boolean success = paymentBO.makePayment(appId,amount);

            if(success){
                new Alert(Alert.AlertType.INFORMATION,"Payment Successful").show();
                cleanFields();
            }else{
                new Alert(Alert.AlertType.ERROR,"Payment Failed").show();
            }
        }catch(SQLException e){
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR,"Payment Failed").show();
        }


    }

    private void cleanFields() {
        appointmentId.setText("");
        paymentId.setText("");
        amount.setText("");
        paymentDate.setText("");
    }

    @FXML
    private void handleDeletePayment(){
        try{
            String id = paymentId.getText();

            if (!id.matches(PAYMENT_ID_REGEX)) {
                new Alert(Alert.AlertType.ERROR, "Invalid payment id!").show();
            } else {


                boolean result = paymentBO.deletePayment(id);

                if (result) {
                    new Alert(Alert.AlertType.INFORMATION, "Payment deleted successfully").show();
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
    private void handleResetPayment(){
        cleanFields();
    }


    @FXML
    private void handleSearchPayment(KeyEvent event){
        try {
            if (event.getCode() == KeyCode.ENTER) {

                String id = paymentId.getText();

                if (!id.matches(PAYMENT_ID_REGEX)) {
                    new Alert(Alert.AlertType.ERROR, "Invalid payment id!").show();
                } else {

                    PaymentDTO paymentDTO = paymentBO.searchPayment(id);

                    if(paymentDTO!=null){


                        paymentId.setText(paymentDTO.getPayment_id());
                        amount.setText(paymentDTO.getAmount());
                        paymentDate.setText(dateFormat.format(paymentDTO.getPayment_date()));
                        appointmentId.setText(paymentDTO.getAppointment_id());

                    }else{
                        new Alert(Alert.AlertType.ERROR, "Payment not found!").show();
                    }


                }
            }
        }catch (Exception e){
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
        }
    }

    @FXML
    private void handlePrintPayment(ActionEvent event) {
        try{
            paymentBO.printPaymentReport();
        }catch(Exception e){
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong").show();
        }
    }
}
