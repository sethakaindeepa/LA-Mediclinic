package lk.ijse.mediclinic.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import lk.ijse.mediclinic.bo.custom.BOFactory;
import lk.ijse.mediclinic.bo.custom.PatientBO;
import lk.ijse.mediclinic.dto.PatientDTO;


public class PatientController {
    @FXML
    private TextField patientID;

    @FXML
    private TextField patientName;

    @FXML
    private TextArea patientAddress;

    @FXML
    private TextField patientNIC;

    @FXML
    private TextField patientEmail;


    @FXML
    private TextField patientContact;

    private final String PATIENT_ID_REGEX = "^[0-9]+$";
    private final String PATIENT_NAME_REGEX = "^[a-zA-Z]{3,}$";
    private final String PATIENT_ADDRESS_REGEX = "^[a-zA-Z0-9]{5,}$";
    private final String PATIENT_NIC_REGEX = "^[A-Z0-9]{12}";
    private final String PATIENT_CONTACT_REGEX = "^[0-9]{10}";
    private final String PATIENT_EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";

    PatientBO patientBO = (PatientBO) BOFactory.getInstance().getBO(BOFactory.BOTypes.PATIENT);

    @FXML
    private void handleSavePatient() {

        String name = patientName.getText().trim();
        String address = patientAddress.getText().trim();
        String nic = patientNIC.getText().trim();
        String contact = patientContact.getText().trim();
        String email = patientEmail.getText().trim();


        if (!name.matches(PATIENT_NAME_REGEX)) {
            new Alert(Alert.AlertType.ERROR, "Invalid patient name").show();
        } else if (!address.matches(PATIENT_ADDRESS_REGEX)) {
            new Alert(Alert.AlertType.ERROR, "Invalid patient address").show();
        } else if (!nic.matches(PATIENT_NIC_REGEX)) {
            new Alert(Alert.AlertType.ERROR, "Invalid patient nic").show();
        } else if (!contact.matches(PATIENT_CONTACT_REGEX)) {
            new Alert(Alert.AlertType.ERROR, "Invalid patient contact").show();
        } else if (!email.matches(PATIENT_EMAIL_REGEX)) {
            new Alert(Alert.AlertType.ERROR, "Invalid patient email").show();
        } else {

            try {


                PatientDTO patientDTO = new PatientDTO(name, address, nic, contact, email);

                boolean result = patientBO.savePatient(patientDTO);

                if (result) {
                    new Alert(Alert.AlertType.INFORMATION, "Patient saved successfully!").show();
                    cleanFields();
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
    private void handleSearchPatient(KeyEvent event) {

        try {

            if (event.getCode() == KeyCode.ENTER) {
                String id = patientID.getText();

                if (!id.matches(PATIENT_ID_REGEX)) {
                    new Alert(Alert.AlertType.ERROR, "Invalid ID").show();
                } else {

                    PatientDTO patientDTO = patientBO.searchPatient(id);

                    if (patientDTO != null) {


                        patientName.setText(patientDTO.getName());
                        patientAddress.setText(patientDTO.getAddress());
                        patientNIC.setText(patientDTO.getNic());
                        patientContact.setText(String.valueOf(patientDTO.getContact()));
                        patientEmail.setText(patientDTO.getEmail());
                    } else {
                        new Alert(Alert.AlertType.ERROR, "Patient not found!").show();
                    }
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
        }
    }

    @FXML
    private void handleUpdatePatient() {
        try {
            String id = patientID.getText().trim();
            String name = patientName.getText().trim();
            String address = patientAddress.getText().trim();
            String nic = patientNIC.getText().trim();
            String contact = patientContact.getText().trim();
            String email = patientEmail.getText().trim();

            if (!id.matches(PATIENT_ID_REGEX)) {
                new Alert(Alert.AlertType.ERROR, "Invalid patient ID").show();
            } else if (!name.matches(PATIENT_NAME_REGEX)) {
                new Alert(Alert.AlertType.ERROR, "Invalid patient name").show();
            } else if (!address.matches(PATIENT_ADDRESS_REGEX)) {
                new Alert(Alert.AlertType.ERROR, "Invalid patient address").show();
            } else if (!nic.matches(PATIENT_NIC_REGEX)) {
                new Alert(Alert.AlertType.ERROR, "Invalid patient nic").show();
            } else if (!contact.matches(PATIENT_CONTACT_REGEX)) {
                new Alert(Alert.AlertType.ERROR, "Invalid patient contact").show();
            } else if (!email.matches(PATIENT_EMAIL_REGEX)) {
                new Alert(Alert.AlertType.ERROR, "Invalid patient email").show();
            } else {



                PatientDTO patientDTO = new PatientDTO(id,name, address, nic, contact, email);

                boolean result = patientBO.updatePatient(patientDTO);

                if (result) {
                    new Alert(Alert.AlertType.INFORMATION, "Patient updated successfully!").show();
                    cleanFields();
                } else {
                    new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
        }
    }

    @FXML
    private void handleDeletePatient() {
        try {

            String id = patientID.getText();

            if (!id.matches(PATIENT_ID_REGEX)) {
                new Alert(Alert.AlertType.ERROR, "Invalid ID").show();
            } else {


                boolean result = patientBO.deletePatient(id);
                if (result) {
                    new Alert(Alert.AlertType.INFORMATION, "Patient deleted successfully!").show();
                    cleanFields();
                } else {
                    new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
        }
    }

    @FXML
    private void handleResetPatient() {
        cleanFields();


    }

    private void cleanFields() {

        patientID.setText("");
        patientName.setText("");
        patientAddress.setText("");
        patientNIC.setText("");
        patientContact.setText("");
        patientEmail.setText("");

    }

    @FXML
    private void handlePrintPatient(ActionEvent event) {
        try{
            patientBO.printPatientReport();
        }catch(Exception e){
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong").show();
        }
    }


}
