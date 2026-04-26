package formation.JDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class JDBC_TP03_MAJ_PREPARED_STATEMENT {

    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    private static final String URL = 
        "jdbc:mysql://localhost:3307/basesql?useSSL=false&serverTimezone=UTC";

    public static void main(String[] args) {

        String texteCONS = "SELECT mle, nom, prenom, ville FROM ingenieur";
        String texteMAJ  = "UPDATE ingenieur SET ville = ? WHERE ville = ?";

        Connection        connex      = null;
        Statement         requeteCONS = null;
        PreparedStatement requeteMAJ  = null;
        ResultSet         resultat    = null;

        try {
            Class.forName(DRIVER);
            connex = DriverManager.getConnection(URL, "root", "");
            connex.setAutoCommit(false);
            System.out.println("Connexion OK !");

            requeteCONS = connex.createStatement();

            // Affichage AVANT
            System.out.println("===== AVANT =====");
            resultat = requeteCONS.executeQuery(texteCONS);
            afficherResultat(resultat);
            System.out.println("-----------------");

            // Préparation de la requête
            requeteMAJ = connex.prepareStatement(texteMAJ);

            // 1 : COLOMBES → NANTES
            requeteMAJ.setString(1, "NANTES");
            requeteMAJ.setString(2, "COLOMBES");
            int nb = requeteMAJ.executeUpdate();
            System.out.println("COLOMBES→NANTES : " + nb + " ligne(s)");

            // 2 : TOULOUSE → PAU
            requeteMAJ.setString(1, "PAU");
            requeteMAJ.setString(2, "TOULOUSE");
            nb = requeteMAJ.executeUpdate();
            System.out.println("TOULOUSE→PAU : " + nb + " ligne(s)");

            // 3 : FLEURY MEROGIS CEDEX → MONTGERON
            requeteMAJ.setString(1, "MONTGERON");
            requeteMAJ.setString(2, "FLEURY MEROGIS CEDEX");
            nb = requeteMAJ.executeUpdate();
            System.out.println("FLEURY→MONTGERON : " + nb + " ligne(s)");

            System.out.println("-----------------");

            // Affichage APRÈS
            System.out.println("===== APRÈS =====");
            resultat = requeteCONS.executeQuery(texteCONS);
            afficherResultat(resultat);

            // Rollback pour ne pas modifier la base
            connex.rollback();
            System.out.println("Rollback OK - base inchangée.");

        } catch (ClassNotFoundException e) {
            System.out.println("Driver introuvable : " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("Erreur SQL : " + e.getMessage());
            System.out.println("State : " + e.getSQLState());
            System.out.println("Code  : " + e.getErrorCode());
        } finally {
            try { if (resultat    != null) resultat.close();    } catch (SQLException e) {}
            try { if (requeteCONS != null) requeteCONS.close(); } catch (SQLException e) {}
            try { if (requeteMAJ  != null) requeteMAJ.close();  } catch (SQLException e) {}
            try { if (connex      != null) connex.close();      } catch (SQLException e) {}
            System.out.println("Connexion fermée.");
        }
    }

    private static void afficherResultat(ResultSet rs) throws SQLException {
        while (rs.next()) {
            System.out.println(
                "Matricule : " + rs.getInt("mle")
              + " | Nom : "    + rs.getString("nom")
              + " | Prénom : " + rs.getString("prenom")
              + " | Ville : "  + rs.getString("ville")
            );
        }
    }
}