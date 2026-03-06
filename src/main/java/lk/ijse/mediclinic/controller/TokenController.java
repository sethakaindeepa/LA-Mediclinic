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
import lk.ijse.mediclinic.bo.custom.BOFactory;
import lk.ijse.mediclinic.bo.custom.TokenBO;
import lk.ijse.mediclinic.dto.TokenDTO;


import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class TokenController implements Initializable {

    @FXML
    private TextField token_id;

    @FXML
    private TextField token_number;

    @FXML
    private TextField appointment_id;

    @FXML
    private TableView<TokenDTO> tblToken;

    @FXML
    private TableColumn<TokenDTO,String> colToken_id;

    @FXML
    private TableColumn<TokenDTO,String> colToken_number;

    @FXML
    private TableColumn<TokenDTO,String> colAppointment_id;


    private final String TOKEN_ID_REGEX = "^[0-9]+$";
    private final String TOKEN_NUMBER_REGEX = "^[0-9]+$";
    private final String APPOINTMENT_ID_REGEX = "^[0-9]+$";

    TokenBO tokenBO = (TokenBO) BOFactory.getInstance().getBO(BOFactory.BOTypes.TOKEN);

    @Override
    public void initialize(URL url, ResourceBundle rb){

        System.out.println("Token is loaded");
        colToken_id.setCellValueFactory(new PropertyValueFactory<>("token_id"));
        colToken_number.setCellValueFactory(new PropertyValueFactory<>("token_number"));
        colAppointment_id.setCellValueFactory(new PropertyValueFactory<>("appointment_id"));

        loadTokenTable();
    }

    @FXML
    private void handleSaveToken() {
        String number = token_number.getText().trim();
        String app_id = appointment_id.getText().trim();


        if(!number.matches(TOKEN_NUMBER_REGEX)){
            new Alert(Alert.AlertType.ERROR,"Invalid token number!").show();
        }else if(!app_id.matches(APPOINTMENT_ID_REGEX)) {
            new Alert(Alert.AlertType.ERROR, "Invalid appointment id!").show();
        }else{
            try {


                TokenDTO tokenDTO = new TokenDTO(number,app_id);

                boolean result = tokenBO.saveToken(tokenDTO);

                if (result) {
                    new Alert(Alert.AlertType.INFORMATION, "Token saved successfully").show();
                    cleanFields();
                    loadTokenTable();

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
    private void handleSearchToken(KeyEvent event){
        try {
            if (event.getCode() == KeyCode.ENTER) {

                String id = token_id.getText();

                if (!id.matches(TOKEN_ID_REGEX)) {
                    new Alert(Alert.AlertType.ERROR, "Invalid token id!").show();
                } else {

                    TokenDTO tokenDTO = tokenBO.searchToken(id);

                    if(tokenDTO!=null){


                        token_id.setText(tokenDTO.getToken_id());
                        token_number.setText(tokenDTO.getToken_number());
                        appointment_id.setText(tokenDTO.getAppointment_id());

                    }else{
                        new Alert(Alert.AlertType.ERROR, "Token not found!").show();
                    }


                }
            }
        }catch (Exception e){
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
        }
    }

    @FXML
    private void handleUpdateToken(){
        try {
            String id = token_id.getText().trim();
            String number = token_number.getText().trim();
            String app_id = appointment_id.getText().trim();

            if(!id.matches(TOKEN_ID_REGEX)){
                new Alert(Alert.AlertType.ERROR, "Invalid TOKEN id!").show();
            }else if(!number.matches(TOKEN_NUMBER_REGEX)){
                new Alert(Alert.AlertType.ERROR,"Invalid token number!").show();
            }else if(!app_id.matches(APPOINTMENT_ID_REGEX)) {
                new Alert(Alert.AlertType.ERROR, "Invalid appointment id!").show();
            }else{

                TokenDTO tokenDTO = new TokenDTO(id,number,app_id);
                boolean result = tokenBO.updateToken(tokenDTO);

                if (result) {
                    new Alert(Alert.AlertType.INFORMATION, "Token updated successfully").show();
                    cleanFields();
                    loadTokenTable();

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
    private void handleDeleteToken(){
        try{
            String id = token_id.getText();

            if (!id.matches(TOKEN_ID_REGEX)) {
                new Alert(Alert.AlertType.ERROR, "Invalid token id!").show();
            } else {


                boolean result = tokenBO.deleteToken(id);

                if (result) {
                    new Alert(Alert.AlertType.INFORMATION, "Token deleted successfully").show();
                    cleanFields();
                    loadTokenTable();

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
    private void handleResetToken(){

        cleanFields();
    }
    private void cleanFields(){
        token_id.setText("");
        token_number.setText("");
        appointment_id.setText("");

    }

    private void loadTokenTable(){
        try{
            List<TokenDTO> tokenList = tokenBO.getAllTokens();

            ObservableList<TokenDTO> obList = FXCollections.observableList(tokenList);

            tblToken.setItems(obList);
        }catch(Exception e){
            e.printStackTrace();
        }
    }

}
