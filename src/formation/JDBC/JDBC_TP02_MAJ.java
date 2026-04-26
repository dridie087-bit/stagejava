package formation.JDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class JDBC_TP02_MAJ {

    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    private static final String URL    =
        "jdbc:mysql://localhost:3307/basesql?useSSL=false&serverTimezone=UTC";

    public static void main(String[] args) {

        String texteCONS = "SELECT mle, nom, prenom, ville FROM ingenieur";
        String texteMAJ  = "UPDATE ingenieur SET ville = 'MONTGERON' WHERE mle = 753";

        Connection connex      = null;
        Statement  requeteCONS = null;
        Statement  requeteMAJ  = null;
        ResultSet  resultat    = null;

        try {
            Class.forName(DRIVER);
            connex = DriverManager.getConnection(URL, "root", "");
            connex.setAutoCommit(false); // désactiver l'auto-commit

            requeteCONS = connex.createStatement();

            // Affichage AVANT mise à jour
            System.out.println("=== Avant mise à jour ===");
            resultat = requeteCONS.executeQuery(texteCONS);
            afficherResultat(resultat);

            // Exécution de la mise à jour
            requeteMAJ = connex.createStatement();
            int nbLignes = requeteMAJ.executeUpdate(texteMAJ);
            System.out.println("Lignes modifiées : " + nbLignes);

            // Affichage APRÈS mise à jour
            System.out.println("=== Après mise à jour ===");
            resultat = requeteCONS.executeQuery(texteCONS);
            afficherResultat(resultat);

            // Rollback pour ne pas modifier la base
            connex.rollback();
            System.out.println("Rollback effectué.");

        } catch (ClassNotFoundException e) {
            System.out.println("Driver introuvable : " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("Erreur SQL : " + e.getMessage());
            System.out.println("State : "      + e.getSQLState());
            System.out.println("Code : "       + e.getErrorCode());
        } finally {
            try { if (resultat    != null) resultat.close();    } catch (SQLException e) {}
            try { if (requeteCONS != null) requeteCONS.close(); } catch (SQLException e) {}
            try { if (requeteMAJ  != null) requeteMAJ.close();  } catch (SQLException e) {}
            try { if (connex      != null) connex.close();      } catch (SQLException e) {}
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