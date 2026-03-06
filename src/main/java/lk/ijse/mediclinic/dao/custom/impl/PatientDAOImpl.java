package lk.ijse.mediclinic.dao.custom.impl;

import lk.ijse.mediclinic.dao.CrudUtil;
import lk.ijse.mediclinic.dao.custom.PatientDAO;
import lk.ijse.mediclinic.entity.Patient;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class PatientDAOImpl implements PatientDAO {

    @Override
    public boolean save(Patient entity) throws SQLException{
        return CrudUtil.execute(
                "INSERT INTO patient (name,address,NIC,contact_number,Email) VALUES(?,?,?,?,?)",
                entity.getName(),
                entity.getAddress(),
                entity.getNic(),
                entity.getContact(),
                entity.getEmail()
        );
    }

    @Override
    public boolean update(Patient entity) throws SQLException{
        return CrudUtil.execute(
                "UPDATE patient SET name = ?,address = ?,NIC = ?,contact_number = ?,Email = ? WHERE patient_id = ?",
                entity.getName(),
                entity.getAddress(),
                entity.getNic(),
                entity.getContact(),
                entity.getEmail(),
                entity.getId()
        );
    }

    @Override
    public boolean delete(String id) throws SQLException{
        return CrudUtil.execute(
                "DELETE FROM patient WHERE patient_id = ?",
                id
        );
    }

    @Override
    public Patient search(String id) throws SQLException{

        ResultSet rs = CrudUtil.execute(
                "SELECT * FROM patient WHERE patient_id = ?",
                id
        );

        if(rs.next()){
           return new Patient(
                   rs.getString("patient_id"),
                   rs.getString("name"),
                   rs.getString("address"),
                   rs.getString("NIC"),
                   rs.getString("contact_number"),
                   rs.getString("Email")
           );
        }
        return null;
    }

    @Override
    public List<Patient> getAll() throws SQLException {
        return List.of();
    }
}
