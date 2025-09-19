package models;

import java.util.HashMap;

public class Client extends Personne{
    private static int increment = 0;
    private int idClient;
    private HashMap<String, Compte> comptes;

    public Client(){
        this("","","","");
    }

    public Client(String nom, String prenom, String email, String motDePasse) {
        super(nom, prenom, email, motDePasse);
        this.idClient = increment;
        increment++;
        this.comptes = new HashMap<>();
    }

    public Compte getCompte(String numCompte)
    {
        return comptes.get(numCompte);
    }

    public void addCompte(String numCompte, Compte compte){
        comptes.put(numCompte,compte);
    }

    public double getSolde()
    {
        int solde = 0;

        for (var entry : comptes.entrySet()) {
            Compte compte = entry.getValue();

            solde += compte.getSolde();
        }

        return solde;
    }
}
