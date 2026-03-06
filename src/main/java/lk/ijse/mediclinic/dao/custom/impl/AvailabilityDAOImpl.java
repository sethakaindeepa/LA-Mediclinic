package lk.ijse.mediclinic.dao.custom.impl;

import lk.ijse.mediclinic.dao.custom.AvailabilityDAO;
import lk.ijse.mediclinic.dao.CrudUtil;
import lk.ijse.mediclinic.entity.Availability;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AvailabilityDAOImpl implements AvailabilityDAO {

    @Override
    public boolean save(Availability entity) throws SQLException {
        return CrudUtil.execute(
                "INSERT INTO doctor(name,speciality,availability_status) VALUES (?,?,?)",
                entity.getName(),
                entity.getSpeciality(),
                entity.getAvailability_status()
        );
    }

    @Override
    public boolean update(Availability entity) throws SQLException {
        return CrudUtil.execute(
                "UPDATE doctor SET name=?,speciality=?,availability_status=? WHERE doctor_id=?",
                entity.getName(),
                entity.getSpeciality(),
                entity.getAvailability_status(),
                entity.getDoctor_id()
        );
    }

    @Override
    public boolean delete(String doc_id) throws SQLException {
        return CrudUtil.execute(
                "DELETE FROM doctor WHERE doctor_id=?",
                doc_id
        );
    }

    @Override
    public Availability search(String id) throws SQLException {

        ResultSet rs = CrudUtil.execute(
                "SELECT * FROM doctor WHERE doctor_id= ?",
                id
        );

        if (rs.next()) {
            return new Availability(
                    rs.getString("doctor_id"),
                    rs.getString("name"),
                    rs.getString("speciality"),
                    rs.getString("availability_status")
            );
        }
        return null;
    }

    @Override
    public List<Availability> getAll() throws SQLException {

        ResultSet rs = CrudUtil.execute(
                "SELECT * FROM doctor ORDER BY doctor_id DESC"
        );

        List<Availability> doctorList = new ArrayList<>();


        while (rs.next()) {

            Availability availability = new Availability(
                    rs.getString("doctor_id"),
                    rs.getString("name"),
                    rs.getString("speciality"),
                    rs.getString("availability_status")
            );

            doctorList.add(availability);
        }
        return doctorList;
    }
}
