package formation.ihm;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import formation.dao.Compte;

public class GestionCompteIHM extends Application {

    private Compte compte = new Compte(500);
    private Label labelSolde;
    private Label labelErreur;
    private TextField champMontant;
    private ListView<String> listeMouvements;

    @Override
    public void start(Stage primaryStage) {

        // Champ montant
        Label labelMontant = new Label("Montant :");
        champMontant = new TextField();

        // Solde
        labelSolde = new Label(
            "Solde : " + compte.getSolde());

        // Erreur
        labelErreur = new Label("");
        labelErreur.setStyle("-fx-text-fill: red;");
        labelErreur.setVisible(false);

        // Historique
        listeMouvements = new ListView<>();
        listeMouvements.setPrefWidth(250);
        listeMouvements.setPrefHeight(200);

        // Boutons
        Button btnDepot   = new Button("Dépôt");
        Button btnRetrait = new Button("Retrait");
        Button btnQuitter = new Button("Quitter");

        // Action Dépôt
        btnDepot.setOnAction(e -> {
            try {
                double montant = Double.parseDouble(
                    champMontant.getText());
                compte.depotDe(montant);
                labelErreur.setVisible(false);
                labelSolde.setText(
                    "Solde : " + compte.getSolde());
                listeMouvements.getItems().add(
                    "Dépôt : +" + montant
                    + " | Solde : "
                    + compte.getSolde());
                champMontant.clear();
            } catch (NumberFormatException ex) {
                labelErreur.setText(
                    "Montant invalide !");
                labelErreur.setVisible(true);
            }
        });

        // Action Retrait
        btnRetrait.setOnAction(e -> {
            try {
                double montant = Double.parseDouble(
                    champMontant.getText());
                boolean ok = compte.retraitDe(montant);
                if (ok) {
                    labelErreur.setVisible(false);
                    labelSolde.setText(
                        "Solde : " + compte.getSolde());
                    listeMouvements.getItems().add(
                        "Retrait : -" + montant
                        + " | Solde : "
                        + compte.getSolde());
                } else {
                    labelErreur.setText(
                        "Retrait impossible, "
                        + "découvert dépassé !");
                    labelErreur.setVisible(true);
                }
                champMontant.clear();
            } catch (NumberFormatException ex) {
                labelErreur.setText(
                    "Montant invalide !");
                labelErreur.setVisible(true);
            }
        });

        // Action Quitter
        btnQuitter.setOnAction(e -> {
            System.exit(0);
        });

        // Layout boutons
        HBox hboxBoutons = new HBox(10,
            btnRetrait, btnDepot, btnQuitter);

        // Layout gauche
        VBox vboxGauche = new VBox(10,
            labelMontant,
            champMontant,
            labelSolde,
            labelErreur,
            hboxBoutons);
        vboxGauche.setPadding(new Insets(20));

        // Layout principal
        HBox root = new HBox(20,
            vboxGauche, listeMouvements);
        root.setPadding(new Insets(20));

        Scene scene = new Scene(root, 550, 280);
        primaryStage.setTitle("Saisie Mouvements");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}