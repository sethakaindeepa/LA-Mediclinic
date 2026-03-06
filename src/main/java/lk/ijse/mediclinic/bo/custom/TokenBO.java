package lk.ijse.mediclinic.bo.custom;

import lk.ijse.mediclinic.dto.TokenDTO;

import java.sql.SQLException;
import java.util.List;

public interface TokenBO extends SuperBO{
    public boolean saveToken(TokenDTO tokenDTO)throws SQLException;
    public boolean updateToken(TokenDTO tokenDTO)throws SQLException;
    public boolean deleteToken(String id)throws SQLException;
    public TokenDTO searchToken(String id)throws SQLException;
    public List<TokenDTO> getAllTokens()throws SQLException;
}
