package TCP.SOCKET;

import java.io.*;
import java.net.*;

public class TCPClient {
    public static void main(String[] args) throws IOException {
        Socket socket = new Socket("localhost", 5000);

        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

        String userInput;
        while ((userInput = input.readLine()) != null) {
            out.println(userInput);
            System.out.println("Server replied: " + in.readLine());
        }

        out.close();
        in.close();
        socket.close();
    }
}
