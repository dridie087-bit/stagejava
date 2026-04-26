package formation.dao;

import java.sql.Connection;
import java.util.Collection;

public interface IngenieurDAO {

    // CRUD classique
    public int createIngenieur(Ingenieur ingenieur)
        throws DAOException;

    public boolean deleteIngenieur(int mle)
        throws DAOException;

    public Ingenieur findIngenieur(int mle)
        throws DAOException;

    public boolean updateIngenieur(int mle, String ville)
        throws DAOException;

    public Collection<Ingenieur> findAll()
        throws DAOException;

    // Connexion
    public Connection getConnexion()
        throws DAOException;

    public void closeConnexion(Connection conn)
        throws DAOException;

    // Batch
    public void debutIngenieurBatch()
        throws DAOException;

    public void createIngenieurBatch(Ingenieur ing)
        throws DAOException;

    public void updateIngenieurBatch(int mle, String ville)
        throws DAOException;

    public void deleteIngenieurBatch(int mle)
        throws DAOException;

    public void finIngenieurBatch()
        throws DAOException;
}