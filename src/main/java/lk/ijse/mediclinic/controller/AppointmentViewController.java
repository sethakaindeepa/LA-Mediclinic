package lk.ijse.mediclinic.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import lk.ijse.mediclinic.bo.custom.AppointmentBO;
import lk.ijse.mediclinic.bo.custom.BOFactory;
import lk.ijse.mediclinic.dto.AppointmentDTO;


import java.net.URL;

import java.util.List;
import java.util.ResourceBundle;

public class AppointmentViewController implements Initializable {

    @FXML
    private TableView<AppointmentDTO> tblAppointment;
    @FXML
    private TableColumn<AppointmentDTO,String> colAppId;
    @FXML
    private TableColumn<AppointmentDTO,String> colPatId;
    @FXML
    private TableColumn<AppointmentDTO,String> colDocId;
    @FXML
    private TableColumn<AppointmentDTO,String> colRecId;
    @FXML
    private TableColumn<AppointmentDTO,String> colDate;
    @FXML
    private TableColumn<AppointmentDTO,String> colTime;
    @FXML
    private TableColumn<AppointmentDTO,String> colStatus;
    @FXML
    private TableColumn<AppointmentDTO,String> colIsPaid;

    AppointmentBO appointmentBO = (AppointmentBO) BOFactory.getInstance().getBO(BOFactory.BOTypes.APPOINTMENT);


    @Override
    public void initialize(URL url, ResourceBundle rb){

        System.out.println("AppointmentView is loaded");

        colAppId.setCellValueFactory(new PropertyValueFactory<>("appId"));
        colPatId.setCellValueFactory(new PropertyValueFactory<>("patId"));
        colDocId.setCellValueFactory(new PropertyValueFactory<>("docId"));
        colRecId.setCellValueFactory(new PropertyValueFactory<>("recId"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("date"));
        colTime.setCellValueFactory(new PropertyValueFactory<>("time"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        colIsPaid.setCellValueFactory(new PropertyValueFactory<>("isPaid"));

        loadAppointmentTable();
    }

    private void viewAppointments(){}

    public void loadAppointmentTable(){

        try{
            List<AppointmentDTO> appointmentList = appointmentBO.getAllAppointments();


            ObservableList<AppointmentDTO> obList = FXCollections.observableArrayList(appointmentList);

            for (AppointmentDTO appointmentDTO : appointmentList){
                obList.add(appointmentDTO);
            }

            tblAppointment.setItems(obList);

        }catch(Exception e){
            e.printStackTrace();
        }
    }

}

