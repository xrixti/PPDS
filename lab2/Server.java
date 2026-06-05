import java.net.ServerSocket;
import java.net.Socket;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Server {
    public static void main(String[] args) {
        try {
            ServerSocket ss = new ServerSocket(5005);
            System.out.println("Server started...");
            Socket s = ss.accept();
            System.out.println("Client connected!");

            BufferedReader in = new BufferedReader(
                new InputStreamReader(s.getInputStream()));
            
            String msg = in.readLine();
            System.out.println("Message received from client: " + msg);

            s.close();
            ss.close();
        }
        catch(Exception e) {
            System.out.println(e);
        }
    }
}