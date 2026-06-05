import java.rmi.*;
import java.rmi.server.UnicastRemoteObject;
import java.rmi.registry.*;

public class RMIServer extends UnicastRemoteObject implements RemoteInterface {

    public RMIServer() throws RemoteException {}

    @Override
    public String getMessage() throws RemoteException {
        return "Client connected to RMI Server!";
    }

    public static void main(String[] args) {
        try {
            RMIServer rmiserver = new RMIServer();

            Registry registry = LocateRegistry.createRegistry(6000);

            registry.bind("MessageService", rmiserver);

            System.out.println("RMI Server is running...");
        }
        catch(Exception e) {
            System.out.println(e);
        }
    }
}