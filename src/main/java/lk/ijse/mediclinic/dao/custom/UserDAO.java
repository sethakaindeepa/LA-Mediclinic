package lk.ijse.mediclinic.dao.custom;

import lk.ijse.mediclinic.dao.SuperDAO;
import lk.ijse.mediclinic.entity.User;

public interface UserDAO extends SuperDAO {
    User validateLogin(String username, String password) throws Exception;
}
