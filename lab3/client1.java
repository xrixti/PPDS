import java.io.*;
import java.net.*;

public class client1 {
    public static void main(String[] args) {
        try {
            Socket s = new Socket("localhost", 6000);
            System.out.println("Client 1 connected to server!");

            DataInputStream din = new DataInputStream(s.getInputStream());
            DataOutputStream dout = new DataOutputStream(s.getOutputStream());
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

            String msg = "", reply = "";

            while (!msg.equals("exit")) {
                msg = br.readLine();
                dout.writeUTF(msg);
                dout.flush();
                reply = din.readUTF();
                System.out.println("Server says: " + reply);
            }

            dout.close();
            s.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}