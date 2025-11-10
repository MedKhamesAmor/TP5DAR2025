package corbaClient;

import corbaBanque.*;
import org.omg.CORBA.*;
import org.omg.CosNaming.*;

public class BanqueClient {
    public static void main(String[] args) {
        try {
            ORB orb = ORB.init(args, null);
            org.omg.CORBA.Object objRef = orb.resolve_initial_references("NameService");
            NamingContextExt ncRef = NamingContextExtHelper.narrow(objRef);
            String name = "Banque";
            IBanqueRemote banque = IBanqueRemoteHelper.narrow(ncRef.resolve_str(name));

            // Test 1: Create account - use int for code
            Compte c1 = new Compte(1, 1000.0f);
            banque.creerCompte(c1);
            System.out.println("Compte créé: code=" + c1.code + ", solde=" + c1.solde);

            // Test other methods with int codes
            banque.verser(500.0f, 1);
            Compte c1Apres = banque.getCompte(1);
            System.out.println("Après versement: " + c1Apres.solde);

            double conversion = banque.conversion(100.0f);
            System.out.println("100€ = " + conversion + " DT");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}