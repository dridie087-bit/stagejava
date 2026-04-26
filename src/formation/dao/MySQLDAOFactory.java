package formation.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;
import java.io.FileInputStream;
import java.io.IOException;

public class MySQLDAOFactory extends DAOFactory {

    private static String DRIVER;
    private static String URL;
    private static String USER;
    private static String PASS;

    static {
        try {
            FileInputStream fis = new FileInputStream(
                "database.properties");
            Properties props = new Properties();
            props.load(fis);
            DRIVER = props.getProperty("jdbc.driver");
            URL    = props.getProperty("jdbc.url");
            USER   = props.getProperty("jdbc.user");
            PASS   = props.getProperty("jdbc.password");
            Class.forName(DRIVER);
            System.out.println("Properties chargées !");
            System.out.println("Driver : " + DRIVER);
            System.out.println("URL    : " + URL);
            System.out.println("User   : " + USER);
        } catch (IOException e) {
            throw new RuntimeException(
                "Fichier database.properties introuvable !", e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(
                "Driver MySQL introuvable !", e);
        }
    }

    public static Connection createConnection()
            throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    @Override
    public IngenieurDAO getIngenieurDAO() {
        return new MySQLIngenieurDAO();
    }
}