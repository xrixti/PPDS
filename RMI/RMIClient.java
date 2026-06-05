import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class RMIClient {

    public static void main(String[] args) {

        try {
            Registry registry = LocateRegistry.getRegistry("localhost", 6000);

            RemoteInterface helloservice =
                    (RemoteInterface) registry.lookup("MessageService");

            String result = helloservice.getMessage();

            System.out.println("Received from Server: " + result);
        }
        catch(Exception e) {
            System.out.println(e);
        }
    }
}