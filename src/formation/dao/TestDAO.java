package formation.dao;

import java.util.Collection;
import java.util.GregorianCalendar;

public class TestDAO {

    public static void main(String[] args) {
        try {
            int mle = 5;

            System.out.println(
                "Étape 0 - Récupération de la factory");
            DAOFactory factory = DAOFactory.getDAOFactory(
                DAOFactory.TypeDAO.MYSQL);

            System.out.println(
                "Étape 1 - Création du DAO");
            IngenieurDAO ingDAO = factory.getIngenieurDAO();

            System.out.println(
                "Étape 2 - Liste complète AVANT");
            Collection<Ingenieur> liste = ingDAO.findAll();
            liste.forEach(i ->
                System.out.println("  " + i));

            System.out.println(
                "Étape 3 - Création de l'ingénieur " + mle);
            // *** correction ici ***
            java.util.Date datNais =
                new GregorianCalendar(1999, 0, 12).getTime();
            Ingenieur nouveau = new Ingenieur(
                mle, "NILSSON", "BIRGIT",
                datNais, "STOCKHOLM");
            ingDAO.createIngenieur(nouveau);
            afficher("Créé :", nouveau);

            System.out.println(
                "Étape 4 - Recherche");
            Ingenieur trouve = ingDAO.findIngenieur(mle);
            afficher("Trouvé :", trouve);

            System.out.println(
                "Étape 5 - Mise à jour ville → PARIS");
            ingDAO.updateIngenieur(mle, "PARIS");
            Ingenieur apresMAJ = ingDAO.findIngenieur(mle);
            afficher("Après MAJ :", apresMAJ);

            System.out.println(
                "Étape 6 - Suppression");
            boolean ok = ingDAO.deleteIngenieur(mle);
            System.out.println(ok
                ? "Suppression OK !"
                : "Suppression échouée !");

            System.out.println(
                "Étape 7 - Liste complète APRÈS");
            ingDAO.findAll().forEach(i ->
                System.out.println("  " + i));

        } catch (DAOException e) {
            System.out.println(
                "Erreur DAO : " + e.getMessage());
        } catch (Exception e) {
            System.out.println(
                "Erreur : " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void afficher(
            String msg, Ingenieur i) {
        System.out.println(msg);
        System.out.printf(
            "  mle=%-5d | nom=%-15s | " +
            "prenom=%-15s | ville=%-15s | datNais=%s%n",
            i.getMle(), i.getNom(), i.getPrenom(),
            i.getVille(), i.getDatNais()
        );
    }
}