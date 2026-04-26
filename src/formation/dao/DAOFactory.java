package formation.dao;

public abstract class DAOFactory {

    public enum TypeDAO { MYSQL }

    public abstract IngenieurDAO getIngenieurDAO();

    public static DAOFactory getDAOFactory(TypeDAO type) {
        switch (type) {
            case MYSQL: return new MySQLDAOFactory();
            default: throw new IllegalArgumentException(
                "Type DAO inconnu : " + type);
        }
    }
}