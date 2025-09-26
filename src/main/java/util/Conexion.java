package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    private final static String URL = "jdbc:postgresql://localhost:5432/registrosdb";
    private final static String USERNAME = "postgres";
    private final static String PASSWORD = "12345678";

    public static Connection get()throws SQLException {
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }
}


