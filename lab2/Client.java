import java.net.Socket;
import java.io.PrintWriter;

public class Client {
    public static void main(String[] args) {
        try {
            Socket s = new Socket("localhost", 5005);
            System.out.println("Connected to server successfully!");

            PrintWriter out = new PrintWriter(s.getOutputStream(), true);
            out.println("client  here!");
            System.out.println("Message sent to server!");

            s.close();
        }
        catch(Exception e) {
            System.out.println(e);
        }
    }
}