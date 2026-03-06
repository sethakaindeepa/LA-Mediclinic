package lk.ijse.mediclinic.bo.custom.impl;

import lk.ijse.mediclinic.bo.custom.PatientBO;
import lk.ijse.mediclinic.dao.DAOFactory;
import lk.ijse.mediclinic.dao.custom.PatientDAO;
import lk.ijse.mediclinic.db.DBConnection;
import lk.ijse.mediclinic.dto.PatientDTO;
import lk.ijse.mediclinic.entity.Patient;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.view.JasperViewer;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

public class PatientBOImpl implements PatientBO {
    PatientDAO patientDAO = (PatientDAO) DAOFactory.getInstance().getDAO(DAOFactory.DAOTypes.PATIENT);

    @Override
    public boolean savePatient(PatientDTO patientDTO)throws SQLException{
        return patientDAO.save(new Patient(
                patientDTO.getName(),
                patientDTO.getAddress(),
                patientDTO.getNic(),
                patientDTO.getContact(),
                patientDTO.getEmail()
        ));
    }

    @Override
    public boolean updatePatient(PatientDTO patientDTO)throws SQLException{
        return patientDAO.update(new Patient(
                patientDTO.getId(),
                patientDTO.getName(),
                patientDTO.getAddress(),
                patientDTO.getNic(),
                patientDTO.getContact(),
                patientDTO.getEmail()

        ));
    }

    @Override
    public boolean deletePatient(String id)throws SQLException{
        return patientDAO.delete(id);
    }

    @Override
    public PatientDTO searchPatient(String id)throws SQLException{
        Patient patient = patientDAO.search(id);
        return new PatientDTO(
                patient.getId(),
                patient.getName(),
                patient.getAddress(),
                patient.getNic(),
                patient.getContact(),
                patient.getEmail()
        );
    }

    public void printPatientReport()throws SQLException, JRException {


        Connection conn = DBConnection.getInstance().getConnection();


        InputStream inputStream = getClass().getResourceAsStream("/reports/patient_report.jrxml");
        if (inputStream == null) {
            throw new JRException("Report file not found in resources!");
        }


        JasperReport jasperReport = JasperCompileManager.compileReport(inputStream);


        Map<String, Object> params = new HashMap<>();


        JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, params, conn);


        JasperViewer.viewReport(jasperPrint, false);

    }

}
