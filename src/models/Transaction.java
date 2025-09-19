package models;

import enums.TypeTransaction;

import java.util.Date;

public class Transaction {
    //idTransaction, type (Dépôt, Retrait, Virement), montant, date, compteSource, compteDestination
    private int idTransaction;
    private TypeTransaction type;
    private double montant;
    private Date date;
    private Compte compteSource;
    private Compte compteDestination;

    public Transaction(int idTransaction, TypeTransaction type, double montant, Date date, Compte compteSource, Compte compteDestination) {
        this.idTransaction = idTransaction;
        this.type = type;
        this.montant = montant;
        this.date = date;
        this.compteSource = compteSource;
        this.compteDestination = compteDestination;
    }
}
