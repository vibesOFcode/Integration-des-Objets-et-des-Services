package HelloApp;
import org.omg.CORBA.*;
import org.omg.CosNaming.*;
import org.omg.PortableServer.*;
import org.omg.PortableServer.POA;

public class Server {

    public static void main(String[] args) {

        try {
            
            ORB orb = ORB.init(args, null);

            
            POA rootpoa = POAHelper.narrow(
                    orb.resolve_initial_references("RootPOA")
            );

            
            rootpoa.the_POAManager().activate();

           
            Hello_impl helloImpl = new Hello_impl();

            
            helloImpl.setORB(orb);

            
            org.omg.CORBA.Object ref =
                    rootpoa.servant_to_reference(helloImpl);

            Hello href = HelloHelper.narrow(ref);

            
            org.omg.CORBA.Object objRef =
                    orb.resolve_initial_references("NameService");

            NamingContextExt ncRef =
                    NamingContextExtHelper.narrow(objRef);

            
            String name = "Hello";
            NameComponent[] path = ncRef.to_name(name);
            ncRef.rebind(path, href);

            System.out.println("Serveur Hello prêt...");
            System.out.println("En attente des clients...");

            orb.run();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}