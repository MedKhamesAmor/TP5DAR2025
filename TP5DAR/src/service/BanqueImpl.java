package service;

import corbaBanque.*;
import java.util.*;

public class BanqueImpl extends IBanqueRemotePOA {
    private Map<Integer, Compte> comptes = new HashMap<>();
    private int dernierCode = 1;

    @Override
    public void creerCompte(Compte cpte) {
        // Make sure the account has a valid code
        if (cpte.code == 0) {
            cpte.code = dernierCode++;
        }
        comptes.put((int)cpte.code, cpte);
        System.out.println("Compte créé sur serveur: code=" + cpte.code + ", solde=" + cpte.solde);
    }

    @Override
    public void verser(float mt, int code) {
        Compte c = comptes.get(code);
        if (c != null) {
            c.solde += mt;
            System.out.println("Versement sur serveur: " + mt + " sur compte " + code);
        }
    }

    @Override
    public void retirer(float mt, int code) {
        Compte c = comptes.get(code);
        if (c != null && c.solde >= mt) {
            c.solde -= mt;
            System.out.println("Retrait sur serveur: " + mt + " sur compte " + code);
        }
    }

    @Override
    public Compte getCompte(int code) {
        Compte c = comptes.get(code);
        System.out.println("Consultation sur serveur: compte " + code + " = " + (c != null ? c.solde : "null"));
        return c;
    }

    @Override
    public Compte[] getComptes() {
        Compte[] result = comptes.values().toArray(new Compte[0]);
        System.out.println("Liste comptes sur serveur: " + result.length + " comptes");
        return result;
    }

    @Override
    public double conversion(float mt) {
        System.out.println("Conversion sur serveur: " + mt + "€");
        return mt * 3.2;
    }

    @Override
    public void verser(float mt, long code) {

    }

    @Override
    public void retirer(float mt, long code) {

    }

    @Override
    public Compte getCompte(long code) {
        return null;
    }
}