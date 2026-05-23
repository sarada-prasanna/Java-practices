package TCP.SOCKET;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.Scanner;

public class Client1 {
	public static void main(String[] args) throws UnknownHostException, IOException {
		System.out.println("Connected to the server...");
		Socket socket = new Socket("127.0.0.1",9999);
		System.out.println("Connected to the server...");
		
		System.out.println("Enter product name...");
		Scanner scanner = new Scanner(System.in);
		String product = scanner.nextLine();
		
		InputStream in = socket.getInputStream();
		OutputStream out = socket.getOutputStream();
		System.out.println("Sending product information...");
		out.write(product.getBytes());
		byte[] response = new byte[100];
		in.read(response);
		
		String strResponse = new String(response).trim();
		System.out.println("Obtained response is "+strResponse);
		socket.close();

	}
}
