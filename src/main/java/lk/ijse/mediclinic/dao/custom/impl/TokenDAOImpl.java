package lk.ijse.mediclinic.dao.custom.impl;

import lk.ijse.mediclinic.dao.CrudUtil;
import lk.ijse.mediclinic.dao.custom.TokenDAO;
import lk.ijse.mediclinic.entity.Token;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TokenDAOImpl implements TokenDAO {

    @Override
    public boolean save(Token entity) throws SQLException {
        return CrudUtil.execute(
                "INSERT INTO token (token_number,appointment_id) VALUES (?,?)",
                entity.getToken_number(),
                entity.getAppointment_id()
        );
    }

    @Override
    public boolean update(Token entity) throws SQLException {
        return CrudUtil.execute(
                "UPDATE token SET token_number=?,appointment_id=? WHERE token_id=?",
                entity.getToken_number(),
                entity.getAppointment_id(),
                entity.getToken_id()
        );
    }

    @Override
    public boolean delete(String id) throws SQLException{
        return CrudUtil.execute(
                "DELETE FROM token WHERE token_id=?",
                id
        );
    }

    @Override
    public Token search(String id) throws SQLException{


        ResultSet rs = CrudUtil.execute(
                "SELECT * FROM token WHERE token_id=?",
                id
        );

        if(rs.next()){
            return new Token(
                    rs.getString("token_id"),
                    rs.getString("token_number"),
                    rs.getString("appointment_id")
            );
        }
        return null;
    }

    @Override
    public List<Token> getAll() throws SQLException{

        ResultSet rs = CrudUtil.execute(
                "SELECT * FROM token ORDER BY token_id DESC"
        );

        List<Token> tokenlist = new ArrayList<>();

        while(rs.next()){

            Token token = new Token(
                    rs.getString("token_id"),
                    rs.getString("token_number"),
                    rs.getString("appointment_id")
            );
            tokenlist.add(token);
        }
        return tokenlist;
    }
}
