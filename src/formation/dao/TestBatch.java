package formation.dao;

import java.util.GregorianCalendar;

public class TestBatch {

    public static void main(String[] args) {
        try {
            DAOFactory maFactory =
                DAOFactory.getDAOFactory(
                    DAOFactory.TypeDAO.MYSQL);
            IngenieurDAO ingDAO =
                maFactory.getIngenieurDAO();

            // Nettoyage avant le test
            System.out.println("=== Nettoyage ===");
            try { ingDAO.deleteIngenieur(20); }
            catch (DAOException e) {}
            try { ingDAO.deleteIngenieur(21); }
            catch (DAOException e) {}
            try { ingDAO.deleteIngenieur(22); }
            catch (DAOException e) {}

            // Debut batch
            System.out.println("=== Début Batch ===");
            ingDAO.debutIngenieurBatch();

            // Insertions
            ingDAO.createIngenieurBatch(new Ingenieur(
                20, "TEST1", "Prenom1",
                new GregorianCalendar(
                    1990, 0, 1).getTime(),
                "PARIS"));
            ingDAO.createIngenieurBatch(new Ingenieur(
                21, "TEST2", "Prenom2",
                new GregorianCalendar(
                    1991, 0, 2).getTime(),
                "LYON"));
            ingDAO.createIngenieurBatch(new Ingenieur(
                22, "TEST3", "Prenom3",
                new GregorianCalendar(
                    1992, 0, 3).getTime(),
                "MARSEILLE"));

            // Updates
            ingDAO.updateIngenieurBatch(20, "BORDEAUX");
            ingDAO.updateIngenieurBatch(21, "NANTES");

            // Deletes
            ingDAO.deleteIngenieurBatch(22);

            // Execution du batch
            ingDAO.finIngenieurBatch();

            // Verification
            System.out.println(
                "=== Liste après batch ===");
            ingDAO.findAll().forEach(
                i -> System.out.println("  " + i));

        } catch (DAOException e) {
            System.out.println(
                "Erreur DAO : " + e.getMessage());
            e.printStackTrace();
        }
    }
}