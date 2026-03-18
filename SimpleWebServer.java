import java.io.*;
import java.net.*;

public class SimpleWebServer {

    public static void main(String[] args) {
        int port = 8000;

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("🚀 Nexora Technology Server running at http://localhost:" + port);

            while (true) {
                Socket clientSocket = serverSocket.accept();

                BufferedReader in = new BufferedReader(
                        new InputStreamReader(clientSocket.getInputStream()));
                OutputStream out = clientSocket.getOutputStream();

                // Read request (not used, but needed)
                String line;
                while (!(line = in.readLine()).isEmpty()) {
                    System.out.println(line);
                }

                // HTML Response
                String html = "<!DOCTYPE html>" +
                        "<html><head><title>Nexora Technology</title>" +
                        "<style>" +
                        "body{font-family:Arial;background:#eef;text-align:center;padding:50px;}" +
                        "h1{color:#333;}" +
                        ".box{background:white;padding:20px;border-radius:10px;box-shadow:0 0 10px #aaa;}" +
                        "</style></head>" +
                        "<body>" +
                        "<div class='box'>" +
                        "<h1>Welcome to Nexora Technology</h1>" +
                        "<p>This page is served using pure Java (no frameworks).</p>" +
                        "<p>Running directly from Command Prompt 🚀</p>" +
                        "</div>" +
                        "</body></html>";

                // HTTP Response
                String response = "HTTP/1.1 200 OK\r\n" +
                        "Content-Type: text/html\r\n" +
                        "Content-Length: " + html.length() + "\r\n" +
                        "\r\n" +
                        html;

                out.write(response.getBytes());
                out.flush();

                clientSocket.close();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}