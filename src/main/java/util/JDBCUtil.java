package util;

import java.sql.Connection;
import java.sql.DriverManager;


public class JDBCUtil {
    private static final String URL = "jdbc:sqlserver://THACHHIEN:1433;databaseName=QLSinhVien;encrypt=false";
    private static final String USER = "sa";
    private static final String PASS = "sa";

    public static Connection getConnection() {
        Connection conn = null;
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            conn = DriverManager.getConnection(URL, USER, PASS);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return conn;
    }
}
