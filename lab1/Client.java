import java.net.Socket;

public class Client {
    public static void main(String[] args) {
        try {
            Socket s = new Socket("localhost", 5005);
            System.out.println("Connected to server!");
            s.close();
        }
        catch(Exception e) {
            System.out.println(e);
        }
    }
}