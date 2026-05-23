package TCP.SOCKET;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.HashMap;
import java.util.Map;

class QuoteService{
	Map<String, String> productInfo = new HashMap<String, String>();
	
	public QuoteService() {
		productInfo.put("a", "100");
		productInfo.put("b", "200");
	}
	
	public String getQuote(String product) {
		return productInfo.get(product);
	}
}

class ServiceThread extends Thread{
	Socket socket;
	QuoteService quoteService = new QuoteService();
	public ServiceThread(Socket socket) {
		this.socket = socket;
	}
	
	public void run() {
		try 
		{
			InputStream in = socket.getInputStream();
			OutputStream out = socket.getOutputStream();
			
			System.out.println("Waiting for product information from the client...");
			byte[] request = new byte[100];
			in.read(request);
			String product = new String(request).trim();
			
			System.out.println("Recived product name : "+product);
			
			String price = quoteService.getQuote(product);
			if(price == null) {
				price = "Invalid product";
			}
			out.write(price.getBytes());
			System.out.println("Response sent...");
			socket.close();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}

public class MultipleServer {
	public static void main(String[] args) throws IOException {
		
		QuoteService quoteService = new QuoteService();
		
		ServerSocket serverSocket = new ServerSocket(9999);
		System.out.println("Started listening to 9999");
		
		while(true) {
			System.out.println("Waiting for client...");
			Socket socket = serverSocket.accept();
			
			//create a new thread to service client.
			System.out.println("Starting a thread which will services the client...");
			new ServiceThread(socket).start();
		}
	}
}
