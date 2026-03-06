package lk.ijse.mediclinic.bo.custom;

import lk.ijse.mediclinic.dto.PatientDTO;
import net.sf.jasperreports.engine.JRException;

import java.sql.SQLException;

public interface PatientBO extends SuperBO {
    public boolean savePatient(PatientDTO patientDTO)throws SQLException;
    public boolean updatePatient(PatientDTO patientDTO)throws SQLException;
    public boolean deletePatient(String id)throws SQLException;
    public PatientDTO searchPatient(String id)throws SQLException;
    public void printPatientReport()throws SQLException, JRException;
}
