package formation.dao;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Compte implements Serializable {

    private static final long serialVersionUID = 1L;

    private int    numero;
    private double solde;
    private double decouvert;
    private List<String> historique;

    // Constructeur sans argument
    public Compte() {
        this.solde      = 0.0;
        this.decouvert  = 0.0;
        this.historique = new ArrayList<>();
    }

    // Constructeur avec découvert
    public Compte(double decouvert) {
        this();
        this.decouvert = decouvert;
    }

    // Dépôt
    public void depotDe(double montant) {
        solde += montant;
        historique.add(
            "Dépôt   : +" + montant
            + " € | Solde : " + solde + " €");
    }

    // Retrait
    public boolean retraitDe(double montant) {
        if (solde - montant < -decouvert) {
            return false;
        }
        solde -= montant;
        historique.add(
            "Retrait : -" + montant
            + " € | Solde : " + solde + " €");
        return true;
    }

    // Getters
    public int    getNumero()     { return numero;     }
    public double getSolde()      { return solde;      }
    public double getDecouvert()  { return decouvert;  }
    public List<String> getHistorique() { 
        return historique; 
    }

    // Setters
    public void setNumero(int numero) { 
        this.numero = numero; 
    }
    public void setDecouvert(double decouvert) { 
        this.decouvert = decouvert; 
    }

    @Override
    public String toString() {
        return "Compte ["
            + "numero="    + numero
            + ", solde="   + solde
            + ", decouvert=" + decouvert
            + "]";
    }
}