package services;

import java.util.*;//wildcard
import java.util.function.Function;

public class MenuService {
    private String title;
    public boolean closed = false;
    private HashMap<String, Runnable> items = new HashMap<>();

    public MenuService(String title) {
        this.title = title;
    }

    public void add(String message, Runnable callback)
    {
        items.put(message, callback);
    }

    public void generate()
    {
        // Affichage
        System.out.println("Menu: "+title);
        int i = 1;
        for (var entry : items.entrySet()) {
            String text = entry.getKey();

            System.out.println(i+". "+text);
            i++;
        }
        System.out.println("0. Quitter");

        // scann
        System.out.println("Entrer votre choix : ");
        Scanner sc = new Scanner(System.in);
        int choix = sc.nextInt();

        // callback
        if(choix==0) {
            closed = true;
            return;
        }

        i = 1;
        for (var entry : items.entrySet()) {
            Runnable callback = entry.getValue();
            if(i==choix){
                callback.run();
                break;
            }
            i++;
        }
    }
}

