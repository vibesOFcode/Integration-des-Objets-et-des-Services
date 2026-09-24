package HelloApp;
import org.omg.CORBA.*;
public class Hello_impl extends HelloPOA {
    
    private ORB orb;

    public void setORB(ORB orb_val) {
        orb = orb_val;
    }

    @Override
    public String sayHello() {
        return "Hello world !!";
    }

    
    public void shutdown() {
        orb.shutdown(false);
    }
}