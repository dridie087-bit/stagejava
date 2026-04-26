package formation.JDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class JDBC_TP01_SELECT {

    public static void main(String[] args) {

        String nomDriverMySQL = "com.mysql.cj.jdbc.Driver"; // driver moderne
        String nomURL = "jdbc:mysql://localhost:3307/basesql"
                      + "?useSSL=false&serverTimezone=UTC";
        String requeteSQL = "SELECT mle, nom, datnais, notel FROM ingenieur";

        Connection connex   = null;
        Statement  requete  = null;
        ResultSet  resultat = null;

        try {
            // 1. Chargement du driver
            Class.forName(nomDriverMySQL);

            // 2. Connexion (user=root, pas de mot de passe)
            connex = DriverManager.getConnection(nomURL, "root", "");
            System.out.println("Connexion OK !");

            // 3. Création de l'objet Statement
            requete = connex.createStatement();

            // 4. Exécution de la requête
            resultat = requete.executeQuery(requeteSQL);

            // 5. Parcours du ResultSet
            System.out.println("=== Liste des ingénieurs ===");
            while (resultat.next()) {
                System.out.println(
                    "Matricule : " + resultat.getInt("mle")
                  + " | Nom : "    + resultat.getString("nom")
                  + " | Tél : "    + resultat.getString("notel")
                  + " | Naissance : " + resultat.getDate("datnais")
                );
            }

        } catch (ClassNotFoundException e) {
            System.out.println("Driver introuvable : " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("Erreur SQL : " + e.getMessage());
            System.out.println("State : "      + e.getSQLState());
            System.out.println("Code : "       + e.getErrorCode());
        } finally {
            // 6. Fermeture propre
            try { if (resultat != null) resultat.close(); } catch (SQLException e) {}
            try { if (requete  != null) requete.close();  } catch (SQLException e) {}
            try { if (connex   != null) connex.close();   } catch (SQLException e) {}
        }
    }
}