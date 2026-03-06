package lk.ijse.mediclinic.bo.custom.impl;

import lk.ijse.mediclinic.bo.custom.TokenBO;
import lk.ijse.mediclinic.dao.DAOFactory;
import lk.ijse.mediclinic.dao.custom.TokenDAO;
import lk.ijse.mediclinic.dto.TokenDTO;
import lk.ijse.mediclinic.entity.Token;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TokenBOImpl implements TokenBO {

    TokenDAO tokenDAO = (TokenDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.TOKEN);

    @Override
    public boolean saveToken(TokenDTO tokenDTO)throws SQLException{
        return tokenDAO.save(new Token(
                tokenDTO.getToken_number(),
                tokenDTO.getAppointment_id()
        ));
    }

    @Override
    public boolean updateToken(TokenDTO tokenDTO)throws SQLException{
        return tokenDAO.update(new Token(
                tokenDTO.getToken_id(),
                tokenDTO.getToken_number(),
                tokenDTO.getAppointment_id()

        ));
    }

    @Override
    public boolean deleteToken(String id)throws SQLException{
        return tokenDAO.delete(id);
    }

    @Override
    public TokenDTO searchToken(String id)throws SQLException{
        Token token = tokenDAO.search(id);
        return new TokenDTO(
                token.getToken_id(),
                token.getToken_number(),
                token.getAppointment_id()

        );
    }

    @Override
    public List<TokenDTO> getAllTokens()throws SQLException{
        List<Token> tokens = tokenDAO.getAll();
        List<TokenDTO> tokenDTO = new ArrayList<>();
        for(Token token:tokens){
            tokenDTO.add(new TokenDTO(
                    token.getToken_id(),
                    token.getToken_number(),
                    token.getAppointment_id()

            ));
        }
        return tokenDTO;
    }
}
