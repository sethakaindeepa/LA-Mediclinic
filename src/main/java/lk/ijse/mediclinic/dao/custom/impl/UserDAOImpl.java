package lk.ijse.mediclinic.dao.custom.impl;

import lk.ijse.mediclinic.dao.CrudUtil;
import lk.ijse.mediclinic.dao.custom.UserDAO;
import lk.ijse.mediclinic.entity.User;

import java.sql.ResultSet;

public class UserDAOImpl implements UserDAO {
    @Override
    public  User validateLogin(String username, String password) throws Exception{

        ResultSet rs = CrudUtil.execute(
                "SELECT * FROM user WHERE username=? AND password=?",
                username,
                password
        );

        if(rs.next()){
            return new User(
                    rs.getInt("user_id"),
                    rs.getString("name"),
                    rs.getString("username"),
                    rs.getString("password"),
                    rs.getString("role")
            );
        }
        return null;
    }
}
