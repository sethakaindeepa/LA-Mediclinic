package lk.ijse.mediclinic.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import lk.ijse.mediclinic.bo.custom.AvailabilityBO;
import lk.ijse.mediclinic.bo.custom.BOFactory;
import lk.ijse.mediclinic.dto.AvailabilityDTO;


import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class AvailabilityController implements Initializable {

    @FXML
    private TextField doctor_id;

    @FXML
    private TextField doctor_name;

    @FXML
    private TextField speciality;

    @FXML
    private TextField status;

    @FXML
    private TableView<AvailabilityDTO> tblDoctor;

    @FXML
    private TableColumn<AvailabilityDTO,String> colDoc_id;

    @FXML
    private TableColumn<AvailabilityDTO,String> colDoc_name;

    @FXML
    private TableColumn<AvailabilityDTO,String> colDoc_spec;

    @FXML
    private TableColumn<AvailabilityDTO,String> colDoc_stat;

    private final String DOCTOR_ID_REGEX = "^[0-9]+$";
    private final String DOCTOR_NAME_REGEX = "^[A-Za-z .]{3,50}$";
    private final String DOCTOR_SPECIALITY_REGEX = "^[A-Za-z]{3,}$";    // FIXED
    private final String DOCTOR_STATUS_REGEX = "^[A-Za-z_]{3,}$";

    AvailabilityBO availabilityBO = (AvailabilityBO) BOFactory.getInstance().getBO(BOFactory.BOTypes.AVAILABILITY);

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        System.out.println("Availability Loaded");

        colDoc_id.setCellValueFactory(new PropertyValueFactory<>("doctor_id"));
        colDoc_name.setCellValueFactory(new PropertyValueFactory<>("name"));
        colDoc_spec.setCellValueFactory(new PropertyValueFactory<>("speciality"));
        colDoc_stat.setCellValueFactory(new PropertyValueFactory<>("availability_status"));

        loadDoctorTable();
    }

    @FXML
    private void handleSaveDoctors(){

        String doctor_name = this.doctor_name.getText().trim();
        String speciality = this.speciality.getText().trim();
        String status = this.status.getText().trim();

        if(!doctor_name.matches(DOCTOR_NAME_REGEX)){
            new Alert(Alert.AlertType.ERROR,"Invalid doctor name!").show();
        }else if(!speciality.matches(DOCTOR_SPECIALITY_REGEX)){
            new Alert(Alert.AlertType.ERROR,"Invalid speciality!").show();
        }else if(!status.matches(DOCTOR_STATUS_REGEX)){
            new Alert(Alert.AlertType.ERROR,"Invalid status!").show();
        }else{
            try {



                AvailabilityDTO availabilityDTO = new AvailabilityDTO(doctor_name,speciality,status);

                boolean result = availabilityBO.saveDoctor(availabilityDTO);

                if (result) {
                    new Alert(Alert.AlertType.INFORMATION, "Doctor saved successfully!").show();
                    cleanFields();
                    loadDoctorTable();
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
    private void handleSearchDoctors(KeyEvent event){
        try {

            if (event.getCode() == KeyCode.ENTER) {
                String id = doctor_id.getText();

                if (!id.matches(DOCTOR_ID_REGEX)) {
                    new Alert(Alert.AlertType.ERROR, "Invalid ID").show();
                } else {



                    AvailabilityDTO availabilityDTO = availabilityBO.searchDoctor(id);

                    if (availabilityDTO != null) {


                        doctor_name.setText(availabilityDTO.getName());
                        speciality.setText(availabilityDTO.getSpeciality());
                        status.setText(availabilityDTO.getAvailability_status());

                    } else {
                        new Alert(Alert.AlertType.ERROR, "Doctor not found!").show();
                    }
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
        }
    }

    @FXML
    private void handleUpdateDoctors(){

        try{
            String doctor_id = this.doctor_id.getText().trim();
            String doctor_name=this.doctor_name.getText().trim();
            String speciality=this.speciality.getText().trim();
            String status=this.status.getText().trim();

            if(!doctor_id.matches(DOCTOR_ID_REGEX)) {
                new Alert(Alert.AlertType.ERROR,"Invalid doctor id").show();

            }else if(!doctor_name.matches(DOCTOR_NAME_REGEX)){
                new Alert(Alert.AlertType.ERROR,"Invalid doctor name").show();
            }else if(!speciality.matches(DOCTOR_SPECIALITY_REGEX)){
                new Alert(Alert.AlertType.ERROR,"Invalid speciality").show();
            }else if(!status.matches(DOCTOR_STATUS_REGEX)){
                new Alert(Alert.AlertType.ERROR,"Invalid status").show();
            }else {


                AvailabilityDTO availabilityDTO = new AvailabilityDTO(doctor_id,doctor_name,speciality,status);

                boolean result = availabilityBO.updateDoctor(availabilityDTO);
                if (result) {
                    new Alert(Alert.AlertType.INFORMATION, "Doctor updated successfully").show();
                    cleanFields();
                    loadDoctorTable();
                } else {
                    new Alert(Alert.AlertType.ERROR, "Something went wrong").show();
                }


            }

        }catch (Exception e){
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong").show();
        }
    }

    @FXML
    private void handleDeleteDoctors(){
        try{
            String doc_id = doctor_id.getText();

            if(!doc_id.matches(DOCTOR_ID_REGEX)) {
                new Alert(Alert.AlertType.ERROR,"Invalid doctor id").show();
            }else{


                boolean result = availabilityBO.deleteDoctor(doc_id);

                if (result) {
                    new Alert(Alert.AlertType.INFORMATION, "Doctor deleted successfully").show();
                    cleanFields();

                    loadDoctorTable();
                }else{
                    new Alert(Alert.AlertType.ERROR, "Something went wrong").show();
                }
            }
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    @FXML
    private void handleResetDoctors() {
        cleanFields();
    }

    private void cleanFields(){
        doctor_id.setText("");
        doctor_name.setText("");
        speciality.setText("");
        status.setText("");
    }

    private void loadDoctorTable(){
        try{
            List<AvailabilityDTO> doctorList = availabilityBO.getAllDoctors();


            ObservableList<AvailabilityDTO> obList = FXCollections.observableList(doctorList);


            tblDoctor.setItems(obList);

        }catch(Exception e){
            e.printStackTrace();
        }
    }

}

