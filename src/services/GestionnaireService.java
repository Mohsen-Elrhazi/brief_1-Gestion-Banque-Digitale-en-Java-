package services;

import enums.TypeCompte;
import models.Client;
import models.Compte;
import models.Personne;

import java.util.Random;
import java.util.Scanner;

public class GestionnaireService {
    public static void makeGensionnerMenu(BanqueService bs)
    {
        MenuService ms = new MenuService("MENU GESTIONNAIRE");
        ms.add("Créer client", ()-> creerClient(bs));
        ms.add("Modifier client", ()-> modifierClient(bs));
        //ms.add("Supprimer client", ()-> supprimerClient(bs));
        ms.add("Créer Compte", ()-> creerCompte(bs));
//        ms.add("Supprimer Compte", ()-> supprimerCompte(bs));

        while(!ms.closed){
            ms.generate();
        }
    }

    public static void creerClient(BanqueService bs)
    {
        System.out.println("Créer un client");
        Scanner sc = new Scanner(System.in);
        Client client = new Client();

        System.out.println("Entre le nom : ");
        client.setNom(sc.nextLine());

        System.out.println("Entre le prenom : ");
        client.setPrenom(sc.nextLine());

        System.out.println("Entre l'email : ");
        client.setEmail(sc.nextLine());

        System.out.println("Entre le mot de passe : ");
        client.setMotDePasse(sc.nextLine());

        bs.add(client);
    }

    public static void modifierClient(BanqueService bs)
    {
        System.out.println("Modifier un client");
        Scanner sc = new Scanner(System.in);

        System.out.println("Entrer l'email : ");
        String email = sc.nextLine();

        Client c = (Client)bs.findByEmail(email);

        if(c != null) {

            System.out.println("Entrer le nom : ");
            c.setNom(sc.nextLine());

            System.out.println("Entrer le prenom : ");
            c.setPrenom(sc.nextLine());

            System.out.println("Entrer l'email : ");
            c.setEmail(sc.nextLine());

            System.out.println("Entrer le mot de passe : ");
            c.setMotDePasse(sc.nextLine());

        }
    }


    public static void creerCompte(BanqueService bs)
    {
        System.out.println("Créer un compte pour un client");
        Scanner sc = new Scanner(System.in);

        System.out.println("Entre l'email : ");
        String email = sc.nextLine();

        Client c = (Client)bs.findByEmail(email);

        if(c != null){
            System.out.println("Votre client est : Mr."+c.getNom());

            TypeCompte correctType = null;
            String type;

            do {
                System.out.println("Entre le type de votre compte (Courant, Épargne): ");
                type = sc.nextLine();
                if(type=="Courant") correctType = TypeCompte.COURANT;
                else if(type=="Épargne") correctType = TypeCompte.EPARGNE;
                else System.out.println("Error !!!!");
            }while (type != "Courant" && type != "Épargne");


            System.out.println("Entre le solde par defaut: ");
            double solde = sc.nextDouble();

            String numeroCompte = (new Random()).longs().toString();

            c.addCompte(numeroCompte, new Compte(numeroCompte, solde, correctType));
        }
    }

    // cloturer compte
    public static void cloturerCompte(BanqueService bs){
        System.out.println("entrer email de compte a cloturer");
        Scanner sc=new Scanner(System.in);
        String email= sc.nextLine();
        Client c = (Client)bs.findByEmail(email);
        if(c!=null){

        }

    }
}
