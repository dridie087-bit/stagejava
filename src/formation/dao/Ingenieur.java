package formation.dao;

import java.util.Date;

public class Ingenieur {

    private int    mle;
    private String nom;
    private String prenom;
    private Date   datNais;
    private String ville;

    public Ingenieur(int mle, String nom, String prenom,
                     Date datNais, String ville) {
        this.mle    = mle;
        this.nom    = nom;
        this.prenom = prenom;
        this.datNais = datNais;
        this.ville  = ville;
    }

    public int    getMle()     { return mle;     }
    public String getNom()     { return nom;     }
    public String getPrenom()  { return prenom;  }
    public Date   getDatNais() { return datNais; }
    public String getVille()   { return ville;   }

    public void setMle(int mle)           { this.mle    = mle;    }
    public void setNom(String nom)        { this.nom    = nom;    }
    public void setPrenom(String prenom)  { this.prenom = prenom; }
    public void setDatNais(Date datNais)  { this.datNais = datNais; }
    public void setVille(String ville)    { this.ville  = ville;  }

    @Override
    public String toString() {
        return "Ingenieur ["
            + "mle="    + mle
            + ", nom="   + nom
            + ", prenom=" + prenom
            + ", ville=" + ville
            + ", datNais=" + datNais
            + "]";
    }
}