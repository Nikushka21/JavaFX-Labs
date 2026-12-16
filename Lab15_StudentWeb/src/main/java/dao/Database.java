package dao;
import java.sql.*;
import java.util.Properties;
import java.io.InputStream;
public final class Database {
    public static Connection open() throws SQLException {
        Properties p = new Properties();
        try (InputStream in = Database.class.getResourceAsStream("/database.properties")) {
            if (in == null) throw new SQLException("Missing database.properties", "08001");
            p.load(in);
            Class.forName("org.postgresql.Driver");
        } catch (SQLException e) { throw e; }
        catch (Exception e) { throw new SQLException("Cannot load database configuration", "08001", e); }
        String password = p.getProperty("db.password");
        if (password == null || password.isEmpty() || "YOUR_PASSWORD".equals(password))
            throw new SQLException("Set the PostgreSQL password in database.properties", "28P01");
        return DriverManager.getConnection(p.getProperty("db.url"), p.getProperty("db.user"), password);
    }
}
