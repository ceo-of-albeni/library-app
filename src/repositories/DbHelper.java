package repositories;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbHelper {

    public static Connection connect() {
        String url = "jdbc:sqlite:C:\\Users\\Surface\\Desktop\\dbsql\\library-app_db.db";
        try {
            Connection conn = DriverManager.getConnection(url);
            return conn;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
