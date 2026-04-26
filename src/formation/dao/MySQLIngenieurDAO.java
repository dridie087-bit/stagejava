package formation.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;

public class MySQLIngenieurDAO implements IngenieurDAO {

    private static final String INSERT =
        "INSERT INTO ingenieur " +
        "(mle, nom, prenom, datNais, ville) " +
        "VALUES (?, ?, ?, ?, ?)";

    private static final String UPDATE =
        "UPDATE ingenieur SET ville = ? WHERE mle = ?";

    private static final String DELETE =
        "DELETE FROM ingenieur WHERE mle = ?";

    private static final String FIND_BY_MLE =
        "SELECT mle, nom, prenom, datNais, ville " +
        "FROM ingenieur WHERE mle = ?";

    private static final String FIND_ALL =
        "SELECT mle, nom, prenom, datNais, ville " +
        "FROM ingenieur";

    // Variables pour le batch
    private PreparedStatement batchInsert;
    private PreparedStatement batchUpdate;
    private PreparedStatement batchDelete;
    private Connection connBatch;

    // -------------------------------------------------------
    // Connexion / Fermeture
    // -------------------------------------------------------
    @Override
    public Connection getConnexion() throws DAOException {
        try {
            return MySQLDAOFactory.createConnection();
        } catch (SQLException e) {
            throw new DAOException(
                "Connexion impossible.", e);
        }
    }

    @Override
    public void closeConnexion(Connection conn)
            throws DAOException {
        try {
            if (conn != null) conn.close();
        } catch (SQLException e) {
            throw new DAOException(
                "Fermeture connexion incorrecte.", e);
        }
    }

    // -------------------------------------------------------
    // CREATE
    // -------------------------------------------------------
    @Override
    public int createIngenieur(Ingenieur ing)
            throws DAOException {
        Connection conn = getConnexion();
        try {
            conn.setAutoCommit(false);
            PreparedStatement pst =
                conn.prepareStatement(INSERT);
            pst.setInt(1, ing.getMle());
            pst.setString(2, ing.getNom());
            pst.setString(3, ing.getPrenom());
            pst.setDate(4, java.sql.Date.valueOf(
                dateToSqlValues(ing.getDatNais())));
            pst.setString(5, ing.getVille());
            pst.executeUpdate();
            conn.commit();
            return ing.getMle();
        } catch (SQLException e) {
            try { conn.rollback(); }
            catch (SQLException e2) {}
            if (e.getErrorCode() == 1062) {
                throw new DAOException(
                    "Ingénieur " + ing.getMle()
                    + " existe déjà.", e);
            }
            throw new DAOException(
                "Erreur création ingénieur.", e);
        } finally {
            closeConnexion(conn);
        }
    }

    // -------------------------------------------------------
    // READ — un seul
    // -------------------------------------------------------
    @Override
    public Ingenieur findIngenieur(int mle)
            throws DAOException {
        Connection conn = getConnexion();
        try {
            PreparedStatement pst =
                conn.prepareStatement(FIND_BY_MLE);
            pst.setInt(1, mle);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                return new Ingenieur(
                    rs.getInt("mle"),
                    rs.getString("nom"),
                    rs.getString("prenom"),
                    rs.getDate("datNais"),
                    rs.getString("ville")
                );
            } else {
                throw new DAOException(
                    "Aucun ingénieur matricule " + mle);
            }
        } catch (SQLException e) {
            throw new DAOException(e);
        } finally {
            closeConnexion(conn);
        }
    }

    // -------------------------------------------------------
    // READ — tous
    // -------------------------------------------------------
    @Override
    public Collection<Ingenieur> findAll()
            throws DAOException {
        Connection conn = getConnexion();
        try {
            PreparedStatement pst =
                conn.prepareStatement(FIND_ALL);
            ResultSet rs = pst.executeQuery();
            return rsToCollection(rs);
        } catch (SQLException e) {
            throw new DAOException(e);
        } finally {
            closeConnexion(conn);
        }
    }

    // -------------------------------------------------------
    // UPDATE
    // -------------------------------------------------------
    @Override
    public boolean updateIngenieur(int mle, String ville)
            throws DAOException {
        Connection conn = getConnexion();
        try {
            conn.setAutoCommit(false);
            PreparedStatement pst =
                conn.prepareStatement(UPDATE);
            pst.setString(1, ville);
            pst.setInt(2, mle);
            int nb = pst.executeUpdate();
            if (nb != 1) {
                conn.rollback();
                throw new DAOException(
                    "Aucun ingénieur matricule " + mle);
            }
            conn.commit();
            return true;
        } catch (SQLException e) {
            try { conn.rollback(); }
            catch (SQLException e2) {}
            throw new DAOException(e);
        } finally {
            closeConnexion(conn);
        }
    }

    // -------------------------------------------------------
    // DELETE
    // -------------------------------------------------------
    @Override
    public boolean deleteIngenieur(int mle)
            throws DAOException {
        Connection conn = getConnexion();
        try {
            conn.setAutoCommit(false);
            PreparedStatement pst =
                conn.prepareStatement(DELETE);
            pst.setInt(1, mle);
            int nb = pst.executeUpdate();
            if (nb != 1) {
                conn.rollback();
                throw new DAOException(
                    "Aucun ingénieur matricule " + mle);
            }
            conn.commit();
            return true;
        } catch (SQLException e) {
            throw new DAOException(e);
        } finally {
            closeConnexion(conn);
        }
    }

    // -------------------------------------------------------
    // BATCH
    // -------------------------------------------------------
    @Override
    public void debutIngenieurBatch()
            throws DAOException {
        try {
            connBatch = getConnexion();
            connBatch.setAutoCommit(false);
            batchInsert =
                connBatch.prepareStatement(INSERT);
            batchUpdate =
                connBatch.prepareStatement(UPDATE);
            batchDelete =
                connBatch.prepareStatement(DELETE);
            System.out.println("Batch démarré.");
        } catch (SQLException e) {
            throw new DAOException(
                "Erreur démarrage batch.", e);
        }
    }

    @Override
    public void createIngenieurBatch(Ingenieur ing)
            throws DAOException {
        try {
            batchInsert.setInt(1, ing.getMle());
            batchInsert.setString(2, ing.getNom());
            batchInsert.setString(3, ing.getPrenom());
            batchInsert.setDate(4,
                java.sql.Date.valueOf(
                    dateToSqlValues(ing.getDatNais())));
            batchInsert.setString(5, ing.getVille());
            batchInsert.addBatch();
            System.out.println(
                "Ajouté au batch : " + ing.getMle());
        } catch (SQLException e) {
            throw new DAOException(
                "Erreur ajout batch insert.", e);
        }
    }

    @Override
    public void updateIngenieurBatch(
            int mle, String ville)
            throws DAOException {
        try {
            batchUpdate.setString(1, ville);
            batchUpdate.setInt(2, mle);
            batchUpdate.addBatch();
            System.out.println(
                "Update batch : " + mle);
        } catch (SQLException e) {
            throw new DAOException(
                "Erreur ajout batch update.", e);
        }
    }

    @Override
    public void deleteIngenieurBatch(int mle)
            throws DAOException {
        try {
            batchDelete.setInt(1, mle);
            batchDelete.addBatch();
            System.out.println(
                "Delete batch : " + mle);
        } catch (SQLException e) {
            throw new DAOException(
                "Erreur ajout batch delete.", e);
        }
    }

    @Override
    public void finIngenieurBatch()
            throws DAOException {
        try {
            int[] resInsert =
                batchInsert.executeBatch();
            int[] resUpdate =
                batchUpdate.executeBatch();
            int[] resDelete =
                batchDelete.executeBatch();
            connBatch.commit();
            System.out.println("Batch terminé !");
            System.out.println(
                "Insertions : " + resInsert.length);
            System.out.println(
                "Updates    : " + resUpdate.length);
            System.out.println(
                "Deletions  : " + resDelete.length);
        } catch (SQLException e) {
            try { connBatch.rollback(); }
            catch (SQLException e2) {}
            throw new DAOException(
                "Erreur exécution batch.", e);
        } finally {
            closeConnexion(connBatch);
        }
    }

    // -------------------------------------------------------
    // Helpers
    // -------------------------------------------------------
    private Collection<Ingenieur> rsToCollection(
            ResultSet rs) throws SQLException {
        List<Ingenieur> liste = new ArrayList<>();
        while (rs.next()) {
            liste.add(new Ingenieur(
                rs.getInt("mle"),
                rs.getString("nom"),
                rs.getString("prenom"),
                rs.getDate("datNais"),
                rs.getString("ville")
            ));
        }
        return liste;
    }

    public static String dateToSqlValues(
            java.util.Date date) {
        DateFormat df = new SimpleDateFormat(
            "yyyy-MM-dd", Locale.US);
        return df.format(date);
    }
}