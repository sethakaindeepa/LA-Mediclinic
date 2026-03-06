module lk.ijse.mediclinic {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.base;
    requires java.sql;
    requires javafx.graphics;
    requires java.desktop;
    requires javafx.base;
    requires java.management;
    requires net.sf.jasperreports.core;



    opens lk.ijse.mediclinic.db to javafx.fxml;
    opens lk.ijse.mediclinic to javafx.graphics, javafx.fxml;
    opens lk.ijse.mediclinic.controller to javafx.fxml;
    opens lk.ijse.mediclinic.dto to java.base;
    opens view to javafx.fxml;

    exports lk.ijse.mediclinic.controller;
    exports lk.ijse.mediclinic.db;
    exports lk.ijse.mediclinic;
    exports lk.ijse.mediclinic.dto;
}
