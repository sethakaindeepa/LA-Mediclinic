package lk.ijse.mediclinic.bo.custom;

import lk.ijse.mediclinic.dto.UserDTO;

public interface UserBO extends SuperBO {
    UserDTO validateLogin(String username, String password) throws Exception;
}
