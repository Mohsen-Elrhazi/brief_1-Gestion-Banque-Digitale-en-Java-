import models.Client;
import models.Gestionnaire;
import models.Personne;
import services.BanqueService;
import services.ClientService;
import services.GestionnaireService;
import services.MenuService;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private static BanqueService bs = new BanqueService();

    public static void main(String[] args) {
        bs.add(new Gestionnaire("admin", "admin", "admin@gmail.com", "123456"));

        makeLoginMenu();
    }

    public static void makeLoginMenu()
    {
        while (true){
            System.out.println("Login");
            Scanner sc = new Scanner(System.in);
            String email, password;
            System.out.println("Entre l'email : ");
            email = sc.nextLine();
            System.out.println("Entre le mot de passe : ");
            password = sc.nextLine();

            Personne p = bs.login(email, password);
            if(p != null){
                if(p instanceof Client){
                    ClientService.makeClientMenu(bs, (Client) p);
                }
                else if(p instanceof Gestionnaire){
                    GestionnaireService.makeGensionnerMenu(bs);
                }
            }
            else{
                System.out.println("Email ou Mot de passe incorrect !");
            }
        }
    }




}

