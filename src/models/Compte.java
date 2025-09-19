package models;

import enums.TypeCompte;

import java.util.HashSet;

public class Compte {
    //numeroCompte, solde, typeCompte (Courant, Épargne), historiqueTransactions (HashSet<Transaction>)
    private String numeroCompte;

    public double getSolde() {
        return solde;
    }

    private double solde;
    private TypeCompte typeCompte;
    private HashSet<Transaction> historiqueTransactions;


    public Compte(String numeroCompte, double solde, TypeCompte typeCompte) {
        this.numeroCompte = numeroCompte;
        this.solde = solde;
        this.typeCompte = typeCompte;
        this.historiqueTransactions = new HashSet<>();
    }

    public void addTransaction(Transaction transaction)
    {
        historiqueTransactions.add(transaction);
    }

    public void depot(double montant){
        solde += montant;
    }
}
