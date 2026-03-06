package lk.ijse.mediclinic.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import lk.ijse.mediclinic.bo.custom.BOFactory;
import lk.ijse.mediclinic.bo.custom.RoomBO;
import lk.ijse.mediclinic.dto.RoomDTO;


import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class RoomController implements Initializable {

    @FXML
    private TextField roomId;

    @FXML
    private TextField roomNumber;

    @FXML
    private TextField doctorId;

    @FXML
    private TableView<RoomDTO> tblRoom;

    @FXML
    private TableColumn<RoomDTO,String> colRoom_id;

    @FXML
    private TableColumn<RoomDTO,String> colRoom_number;

    @FXML
    private TableColumn<RoomDTO,String> colDoctor_id;



    private final String ROOM_ID_REGEX = "^[0-9]+$";
    private final String ROOM_NUMBER_REGEX = "^[0-9]+$";
    private final String DOCTOR_ID_REGEX = "^[0-9]+$";

    RoomBO roomBO = (RoomBO) BOFactory.getInstance().getBO(BOFactory.BOTypes.ROOM);

    @Override
    public void initialize(URL url, ResourceBundle rb){
        System.out.println("Room is loaded");

        colRoom_id.setCellValueFactory(new PropertyValueFactory<>("room_id"));
        colRoom_number.setCellValueFactory(new PropertyValueFactory<>("room_number"));
        colDoctor_id.setCellValueFactory(new PropertyValueFactory<>("doctor_id"));

        loadRoomTable();
    }

    @FXML
    private void handleSaveRoom(){

        String number = roomNumber.getText().trim();
        String doc_id = doctorId.getText().trim();


        if(!number.matches(ROOM_NUMBER_REGEX)){
            new Alert(Alert.AlertType.ERROR,"Invalid room number!").show();
        }else if(!doc_id.matches(DOCTOR_ID_REGEX)) {
            new Alert(Alert.AlertType.ERROR, "Invalid doctor id!").show();
        }else{
            try {


                RoomDTO roomDTO = new RoomDTO(number,doc_id);

                boolean result = roomBO.saveRoom(roomDTO);

                if (result) {
                    new Alert(Alert.AlertType.INFORMATION, "Room saved successfully").show();
                    cleanFields();
                    loadRoomTable();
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
    private void handleSearchRoom(KeyEvent event){
        try {
            if (event.getCode() == KeyCode.ENTER) {

                String id = roomId.getText();

                if (!id.matches(ROOM_ID_REGEX)) {
                    new Alert(Alert.AlertType.ERROR, "Invalid room id!").show();
                } else {

                    RoomDTO roomDTO = roomBO.searchRoom(id);

                    if(roomDTO!=null){


                        roomId.setText(roomDTO.getRoom_id());
                        roomNumber.setText(roomDTO.getRoom_number());
                        doctorId.setText(roomDTO.getDoctor_id());

                    }else{
                        new Alert(Alert.AlertType.ERROR, "Room not found!").show();
                    }


                }
            }
        }catch (Exception e){
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
        }
    }

    @FXML
    private void handleUpdateRoom(){
        try {
            String id = roomId.getText().trim();
            String number = roomNumber.getText().trim();
            String doc_id = doctorId.getText().trim();

            if(!id.matches(ROOM_ID_REGEX)){
                new Alert(Alert.AlertType.ERROR, "Invalid room id!").show();
            }else if(!number.matches(ROOM_NUMBER_REGEX)){
                new Alert(Alert.AlertType.ERROR,"Invalid room number!").show();
            }else if(!doc_id.matches(DOCTOR_ID_REGEX)) {
                new Alert(Alert.AlertType.ERROR, "Invalid doctor id!").show();
            }else{

                RoomDTO roomDTO = new RoomDTO(id,number,doc_id);
                boolean result = roomBO.updateRoom(roomDTO);

                if (result) {
                    new Alert(Alert.AlertType.INFORMATION, "Room updated successfully").show();
                    cleanFields();
                    loadRoomTable();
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
    private void handleDeleteRoom(){
        try{
            String id = roomId.getText();

            if (!id.matches(ROOM_ID_REGEX)) {
                new Alert(Alert.AlertType.ERROR, "Invalid room id!").show();
            } else {


                boolean result = roomBO.deleteRoom(id);

                if (result) {
                    new Alert(Alert.AlertType.INFORMATION, "Room deleted successfully").show();
                    cleanFields();
                    loadRoomTable();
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
    private void handleResetRoom(){
        cleanFields();
    }
    private void cleanFields(){
        roomId.setText("");
        roomNumber.setText("");
        doctorId.setText("");

    }

    private void loadRoomTable(){
        try{
            List<RoomDTO> roomList = roomBO.getAllRooms();

            ObservableList<RoomDTO> obList = FXCollections.observableList(roomList);

            tblRoom.setItems(obList);
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
