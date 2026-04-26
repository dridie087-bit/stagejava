package formation.dao;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class TestCompte {

    private static final String FICHIER = 
        "FichierComptes";

    public static void main(String[] args) {

        System.out.println("=== ETAPE 1 - Création ===");

        // Créer un compte avec découvert 500€
        Compte compte = new Compte(500.0);
        compte.setNumero(1);

        // Effectuer des opérations
        compte.depotDe(1000);
        compte.depotDe(500);
        compte.retraitDe(300);
        compte.retraitDe(200);

        System.out.println("Compte créé : " + compte);
        System.out.println("Solde : " + compte.getSolde());
        System.out.println("Historique :");
        compte.getHistorique().forEach(
            m -> System.out.println("  " + m));

        System.out.println("\n=== ETAPE 2 - Sauvegarde ===");
        sauvegarde(compte);

        System.out.println("\n=== ETAPE 3 - Restauration ===");
        Compte compteRestaure = restaure();

        if (compteRestaure != null) {
            System.out.println(
                "Compte restauré : " + compteRestaure);
            System.out.println(
                "Solde restauré : " 
                + compteRestaure.getSolde());
            System.out.println("Historique restauré :");
            compteRestaure.getHistorique().forEach(
                m -> System.out.println("  " + m));

            System.out.println(
                "\n=== ETAPE 4 - Nouvelles opérations ===");
            compteRestaure.depotDe(100);
            compteRestaure.retraitDe(50);
            System.out.println(
                "Nouveau solde : " 
                + compteRestaure.getSolde());
            System.out.println(
                "Historique complet :");
            compteRestaure.getHistorique().forEach(
                m -> System.out.println("  " + m));
        }
    }

    // Méthode sauvegarde
    public static void sauvegarde(Compte compte) {
        try {
            FileOutputStream fos = 
                new FileOutputStream(FICHIER);
            ObjectOutputStream oos = 
                new ObjectOutputStream(fos);
            oos.writeObject(compte);
            oos.close();
            fos.close();
            System.out.println(
                "Compte sauvegardé dans : " 
                + FICHIER + " ✅");
        } catch (IOException e) {
            System.out.println(
                "Erreur sauvegarde : " 
                + e.getMessage());
        }
    }

    // Méthode restaure
    public static Compte restaure() {
        Compte compte = null;
        try {
            FileInputStream fis = 
                new FileInputStream(FICHIER);
            ObjectInputStream ois = 
                new ObjectInputStream(fis);
            compte = (Compte) ois.readObject();
            ois.close();
            fis.close();
            System.out.println(
                "Compte restauré depuis : " 
                + FICHIER + " ✅");
        } catch (IOException e) {
            System.out.println(
                "Erreur restauration : " 
                + e.getMessage());
        } catch (ClassNotFoundException e) {
            System.out.println(
                "Classe introuvable : " 
                + e.getMessage());
        }
        return compte;
    }
}