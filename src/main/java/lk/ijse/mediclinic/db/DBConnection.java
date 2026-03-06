package lk.ijse.mediclinic.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/medicalclinic";
    private static final String DB_USERNAME = "root";
    private static final String DB_PASSWORD = "1234";

    private static DBConnection dbc;
    private final Connection connection;

    private DBConnection() throws SQLException {
        connection = DriverManager.getConnection(DB_URL,DB_USERNAME,DB_PASSWORD);
    }

    public static DBConnection getInstance() throws SQLException{
        return (dbc==null) ? dbc = new DBConnection() : dbc;
    }
    public Connection getConnection(){
        return connection;
    }
}
