package services;

import models.Personne;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class BanqueService {

    private ArrayList<Personne> listePeronnes = new ArrayList<>();

    public void add(Personne p)
    {
        listePeronnes.add(p);
    }

    public Personne findByEmail(String email){
        for (Personne p : listePeronnes){
            if(Objects.equals(p.getEmail(), email)) return p;
        }
        return null;
    }

    public Personne login(String email, String password){
        Personne p = findByEmail(email);
        if(Objects.equals(p.getMotDePasse(), password)) return p;
        return null;
    }
}
