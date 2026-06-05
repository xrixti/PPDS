import java.io.*;
import java.net.*;

public class server {
    static int clientCount = 0;
    
    public static void main(String[] args) {
        try {
            ServerSocket ss = new ServerSocket(6000);
            System.out.println("Server started, waiting for clients...");

            while (true) {
                Socket s = ss.accept();
                clientCount++;
                System.out.println("Client " + clientCount + " connected successfully!");
                
                ClientHandler handler = new ClientHandler(s, clientCount);
                new Thread(handler).start();
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

class ClientHandler implements Runnable {
    Socket socket;
    DataInputStream din;
    DataOutputStream dout;
    BufferedReader br;
    int clientNumber;

    public ClientHandler(Socket socket, int clientNumber) {
        try {
            this.socket = socket;
            this.clientNumber = clientNumber;
            this.din = new DataInputStream(socket.getInputStream());
            this.dout = new DataOutputStream(socket.getOutputStream());
            this.br = new BufferedReader(new InputStreamReader(System.in));
        } catch (IOException e) {
            System.out.println(e);
        }
    }

    @Override
    public void run() {
        String msg = "", reply = "";
        try {
            while (!msg.equals("exit")) {
                msg = din.readUTF();
                System.out.println("Client " + clientNumber + " says: " + msg);
                reply = br.readLine();
                dout.writeUTF(reply);
                dout.flush();
            }
        } catch (IOException e) {
            System.out.println(e);
        } finally {
            try {
                din.close();
                dout.close();
                socket.close();
            } catch (IOException e) {
                System.out.println(e);
            }
        }
    }
}