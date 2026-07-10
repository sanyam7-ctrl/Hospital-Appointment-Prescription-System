package Hospital;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {

    public static Connection getConnection() {

        try {

            String url =
                "jdbc:sqlserver://localhost:63638;"
                + "databaseName=HospitalDB;"
                + "user=hospitaluser;"
                + "password=Hospital@123;"
                + "encrypt=true;"
                + "trustServerCertificate=true;";

            Connection con =
                    DriverManager.getConnection(url);

            return con;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return null;
    }
}