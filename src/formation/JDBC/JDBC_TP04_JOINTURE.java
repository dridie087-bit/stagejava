package formation.JDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class JDBC_TP04_JOINTURE {

    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    private static final String URL =
        "jdbc:mysql://localhost:3307/basesql?useSSL=false&serverTimezone=UTC";

    public static void main(String[] args) {

        Connection        connex   = null;
        Statement         stIng    = null;
        PreparedStatement psProjet = null;
        ResultSet         rsIng    = null;
        ResultSet         rsProjet = null;

        try {
            Class.forName(DRIVER);
            connex = DriverManager.getConnection(URL, "root", "");
            System.out.println("Connexion OK !");

            // Requête 1 : tous les ingénieurs triés par matricule
            stIng = connex.createStatement();
            rsIng = stIng.executeQuery(
                "SELECT mle, ville FROM ingenieur ORDER BY mle"
            );

            // Requête préparée 2 : projets d'un ingénieur
            psProjet = connex.prepareStatement(
                "SELECT codproj, fonction FROM affect " +
                "WHERE mle = ? ORDER BY codproj"
            );

            while (rsIng.next()) {
                int    mle   = rsIng.getInt("mle");
                String ville = rsIng.getString("ville");

                System.out.println("Le matricule : " + mle + " habite " + ville);

                // Chercher les projets de cet ingénieur
                psProjet.setInt(1, mle);
                rsProjet = psProjet.executeQuery();

                boolean surUnProjet = false;
                while (rsProjet.next()) {
                    surUnProjet = true;
                    System.out.println(
                        "  travaille sur le projet " + rsProjet.getInt("codproj")
                      + " en tant que "              + rsProjet.getString("fonction")
                    );
                }

                if (!surUnProjet) {
                    System.out.println("  --> il n'est sur aucun projet !");
                }

                rsProjet.close();
            }

        } catch (ClassNotFoundException e) {
            System.out.println("Driver introuvable : " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("Erreur SQL : " + e.getMessage());
            System.out.println("State : "      + e.getSQLState());
            System.out.println("Code  : "      + e.getErrorCode());
        } finally {
            try { if (rsProjet != null) rsProjet.close();  } catch (SQLException e) {}
            try { if (rsIng    != null) rsIng.close();     } catch (SQLException e) {}
            try { if (psProjet != null) psProjet.close();  } catch (SQLException e) {}
            try { if (stIng    != null) stIng.close();     } catch (SQLException e) {}
            try { if (connex   != null) connex.close();    } catch (SQLException e) {}
            System.out.println("Connexion fermée.");
        }
    }
}