package lk.ijse.mediclinic.bo.custom.impl;

import lk.ijse.mediclinic.bo.custom.UserBO;
import lk.ijse.mediclinic.dao.DAOFactory;
import lk.ijse.mediclinic.dao.custom.UserDAO;
import lk.ijse.mediclinic.dto.UserDTO;
import lk.ijse.mediclinic.entity.User;

public class UserBOImpl implements UserBO {
    UserDAO userDAO = (UserDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.USER);

    @Override
    public UserDTO validateLogin(String username,String password) throws Exception{

        User entity = userDAO.validateLogin(username,password);

        if(entity!= null){
            return new UserDTO(
                    entity.getId(),
                    entity.getName(),
                    entity.getUsername(),
                    entity.getPassword(),
                    entity.getRole()
            );
        }
        return null;
    }
}
