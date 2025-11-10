package corbaServer;

import corbaBanque.*;
import service.BanqueImpl;
import org.omg.CORBA.*;
import org.omg.CosNaming.*;
import org.omg.CosNaming.NamingContextPackage.*;
import org.omg.PortableServer.*;

public class BanqueServer {
    public static void main(String[] args) {
        try {
            // Initialisation ORB
            ORB orb = ORB.init(args, null);

            // Récupération RootPOA
            POA rootpoa = POAHelper.narrow(orb.resolve_initial_references("RootPOA"));
            rootpoa.the_POAManager().activate();

            // Création servant
            BanqueImpl banqueImpl = new BanqueImpl();
            org.omg.CORBA.Object ref = rootpoa.servant_to_reference(banqueImpl);
            IBanqueRemote href = IBanqueRemoteHelper.narrow(ref);

            // Récupération naming service
            org.omg.CORBA.Object objRef = orb.resolve_initial_references("NameService");
            NamingContextExt ncRef = NamingContextExtHelper.narrow(objRef);

            // Enregistrement
            String name = "Banque";
            NameComponent[] path = ncRef.to_name(name);
            ncRef.rebind(path, href);

            System.out.println("Serveur Banque prêt...");
            orb.run();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}