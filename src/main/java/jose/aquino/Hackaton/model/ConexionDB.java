package jose.aquino.Hackaton.model;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

/**
 * Conexion JDBC a MySQL (AWS RDS).
 * IMPORTANTE: configura credenciales en src/main/resources/db.properties (NO subir a Git).
 */
public class ConexionDB {

    public static Connection getConnection() throws Exception {
        Properties p = new Properties();
        try (InputStream in = ConexionDB.class.getClassLoader().getResourceAsStream("db.properties")) {
            if (in == null) {
                throw new IllegalStateException("No se encontro db.properties en resources. Crea src/main/resources/db.properties");
            }
            p.load(in);
        }
        String url = p.getProperty("db.url");
        String user = p.getProperty("db.user");
        String password = p.getProperty("db.password");
        if (url == null || user == null || password == null) {
            throw new IllegalStateException("db.properties debe contener db.url, db.user y db.password");
        }
        return DriverManager.getConnection(url, user, password);
    }
}
