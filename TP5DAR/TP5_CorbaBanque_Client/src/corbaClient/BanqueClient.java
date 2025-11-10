package corbaClient;

import corbaBanque.*;
import org.omg.CORBA.*;
import org.omg.CosNaming.*;
import org.omg.CosNaming.NamingContextPackage.*;

public class BanqueClient {
    public static void main(String[] args) {
        try {
            // Initialisation ORB
            ORB orb = ORB.init(args, null);

            // Récupération naming service
            org.omg.CORBA.Object objRef = orb.resolve_initial_references("NameService");
            NamingContextExt ncRef = NamingContextExtHelper.narrow(objRef);

            // Récupération référence distante
            String name = "Banque";
            IBanqueRemote banque = IBanqueRemoteHelper.narrow(ncRef.resolve_str(name));

            // Tests des méthodes
            // Création compte
            Compte c1 = new Compte(1, 1000.0f);
            banque.creerCompte(c1);
            System.out.println("Compte créé: code=" + c1.code + ", solde=" + c1.solde);

            // Versement
            banque.verser(500.0f, 1);
            Compte c1Apres = banque.getCompte(1);
            System.out.println("Après versement: " + c1Apres.solde);

            // Conversion
            double conversion = banque.conversion(100.0f);
            System.out.println("100€ = " + conversion + " DT");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}