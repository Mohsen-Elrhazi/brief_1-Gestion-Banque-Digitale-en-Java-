package models;

public class Gestionnaire extends Personne {
    private static int increment = 0;
    private int idGestionnaire;


    public Gestionnaire()
    {
        this("", "","","");
    }

    public Gestionnaire(String nom, String prenom, String email, String motDePasse) {
        super(nom, prenom, email, motDePasse);
        this.idGestionnaire = increment;
        increment++;
    }
}
