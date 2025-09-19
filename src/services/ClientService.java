package services;

import models.Client;
import models.Compte;

import java.util.Scanner;

public class ClientService {
    public static void makeClientMenu(BanqueService bs, Client client)
    {
        MenuService ms = new MenuService("MENU CLIENT");
        ms.add("Consulter solde", ()-> consulterSolde(client));
        ms.add("Effectuer depot", ()-> effectuerDepot(client));
        ms.add("Effectuer depot", ()-> System.out.println("Menu Client"));
        ms.add("Effectuer depot", ()-> System.out.println("Menu Client"));
        ms.add("Effectuer depot", ()-> System.out.println("Menu Client"));

        while(!ms.closed){
            ms.generate();
        }
    }

    public static void consulterSolde(Client c)
    {
        System.out.println("Votre Solde est : "+c.getSolde());
    }


    public static void effectuerDepot(Client c)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Entre le num de compte : ");
        String numCompte = sc.nextLine();

        Compte compte = c.getCompte(numCompte);

        System.out.println("Entre le montant : ");
        double montant = sc.nextDouble();

        compte.depot(montant);

        // t = new Transaction(.....)
        // compte.addTransaction(t);
    }
}
