import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    public static void main(String[] args) {
        try {
            ServerSocket ss = new ServerSocket(5005);
            System.out.println("Server started, waiting for client...");
            Socket s = ss.accept();
            System.out.println("Client connected!");
            s.close();
            ss.close();
        }
        catch(Exception e) {
            System.out.println(e);
        }
    }
}