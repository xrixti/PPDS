import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.Headers;
import java.io.*;
import java.net.InetSocketAddress;

public class SimpleHttpServer {
    public static void main(String[] args) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
        server.createContext("/hello", new TextHandler());
        server.createContext("/pdf", new FileHandler());
        server.createContext("/html", new WebHandler());
        server.start();
        System.out.println("Server is now running on port 8080");
        System.out.println("Available routes:");
        System.out.println("   http://localhost:8080/hello");
        System.out.println("   http://localhost:8080/pdf");
        System.out.println("   http://localhost:8080/html");
    }

    static class TextHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String msg = "Hello! Your request was received successfully.";
            exchange.getResponseHeaders().set("Content-Type", "text/plain");
            exchange.sendResponseHeaders(200, msg.length());
            OutputStream os = exchange.getResponseBody();
            os.write(msg.getBytes());
            os.close();
        }
    }

    static class FileHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            Headers h = exchange.getResponseHeaders();
            h.add("Content-Type", "application/pdf");
            File file = new File("C:/Users/ASUS/PPDS/Report_222311061.pdf");

            if(!file.exists()) {
                String err = "File not found!";
                exchange.sendResponseHeaders(404, err.length());
                OutputStream os = exchange.getResponseBody();
                os.write(err.getBytes());
                os.close();
                return;
            }

            byte[] data = new byte[(int) file.length()];
            FileInputStream fis = new FileInputStream(file);
            BufferedInputStream bis = new BufferedInputStream(fis);
            bis.read(data, 0, data.length);
            bis.close();
            exchange.sendResponseHeaders(200, 0);
            OutputStream os = exchange.getResponseBody();
            os.write(data, 0, data.length);
            os.close();
        }
    }

    static class WebHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String page = """
                <html>
                <head><title>My HTTP Server</title></head>
                <body style="font-family: Arial; text-align:center; margin-top:50px;">
                <h1>Hello from Java HTTP Server!</h1>
                <p>This HTML page is served directly from Java.</p>
                <a href="/pdf">Click here to view file</a>
                </body>
                </html>
                """;
            exchange.getResponseHeaders().set("Content-Type", "text/html");
            exchange.sendResponseHeaders(200, page.getBytes().length);
            OutputStream os = exchange.getResponseBody();
            os.write(page.getBytes());
            os.close();
        }
    }
}