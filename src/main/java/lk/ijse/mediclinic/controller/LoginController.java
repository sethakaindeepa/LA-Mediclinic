package lk.ijse.mediclinic.controller;

import javafx.fxml.FXML;

import javafx.event.ActionEvent;

import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import lk.ijse.mediclinic.App;

import lk.ijse.mediclinic.bo.custom.BOFactory;
import lk.ijse.mediclinic.bo.custom.UserBO;


import lk.ijse.mediclinic.dto.UserDTO;



public class LoginController {

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

     UserBO userBO = (UserBO) BOFactory.getInstance().getBO(BOFactory.BOTypes.USER);

    @FXML
    private void loginOnHand(ActionEvent event) throws Exception {
        String uname = usernameField.getText().trim();
        String pass = passwordField.getText().trim();

        System.out.println(uname + " - " + pass);
        if (uname.isEmpty() || pass.isEmpty()) {
            new Alert(Alert.AlertType.INFORMATION, "Please enter username and password").show();
        }
        else {

            try{
                UserDTO user = userBO.validateLogin(uname, pass);

                if (user != null) {
                    new Alert(Alert.AlertType.INFORMATION, "Login Successful").show();

                    App.setRootWithUser("Layout",user);
                }else{
                    new Alert(Alert.AlertType.ERROR, "Invalid username or password").show();
                }

            }catch(Exception e){
                e.printStackTrace();
                new Alert(Alert.AlertType.ERROR, "Something went wrong").show();
            }
        }



    }
}
