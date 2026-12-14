package dao;
import java.sql.*;
import java.util.Properties;
import java.io.InputStream;
public final class Database {
    public static Connection open() throws SQLException {
        Properties p = new Properties();
        try (InputStream in = Database.class.getResourceAsStream("/database.properties")) {
            p.load(in);
            Class.forName("org.postgresql.Driver");
        } catch (Exception e) { throw new SQLException("Cannot load database configuration", e); }
        return DriverManager.getConnection(p.getProperty("db.url"), p.getProperty("db.user"), p.getProperty("db.password"));
    }
}
